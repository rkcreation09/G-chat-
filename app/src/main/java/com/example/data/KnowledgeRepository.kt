package com.example.data

import android.content.Context
import android.net.Uri
import com.example.data.local.GChatDatabase
import com.example.data.local.KnowledgeDao
import com.example.data.local.KnowledgeEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.util.Locale

data class ImportReport(
    val imported: Int,
    val skipped: Int,
)

class KnowledgeRepository(
    private val context: Context,
    private val dao: KnowledgeDao,
    private val prefs: ThemePrefs,
) {
    val totalCount: Flow<Int> = dao.observeTotalCount()
    val userCount: Flow<Int> = dao.observeUserCount()
    val categories: Flow<List<String>> = dao.observeCategories()

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        val existing = dao.getTotalCount()
        val storedVersion = prefs.loadSeedVersion()
        if (existing == 0 || storedVersion < SeedKnowledge.CURRENT_SEED_VERSION) {
            SeedKnowledge.toEntities().chunked(250).forEach { chunk ->
                dao.insertAllIgnore(chunk)
            }
            prefs.saveSeedVersion(SeedKnowledge.CURRENT_SEED_VERSION)
        }
    }

    fun observeEntries(query: String, category: String): Flow<List<KnowledgeEntity>> {
        val trimmed = query.trim()
        if (trimmed.isNotEmpty()) {
            val fts = buildFtsQuery(trimmed)
            return if (fts != null) {
                dao.observeSearchFts(fts, limit = 150)
            } else {
                dao.observeSearchLike(normalize(trimmed), limit = 150)
            }.flowOn(Dispatchers.IO)
        }
        return when (category) {
            "All" -> dao.observeRecent(limit = 250)
            "Learned" -> dao.observeUserAdded(limit = 250)
            else -> dao.observeByCategory(category, limit = 250)
        }.flowOn(Dispatchers.IO)
    }

    private enum class QueryIntent {
        LOCATION, PERSON, TIME, MEASURE, REASON_SOLUTION, DEFINITION, GENERAL
    }

    private fun detectIntent(lowerRaw: String): QueryIntent {
        return when {
            Regex("""\b(where|location|located|situated|kaha|which country|which city|border)\b""").containsMatchIn(lowerRaw) -> QueryIntent.LOCATION
            Regex("""\b(who|first climber|climbed|invented|discovered|founder|author|poet|developer|made you|built you|ko ho)\b""").containsMatchIn(lowerRaw) -> QueryIntent.PERSON
            Regex("""\b(when|which year|what year|date|kahile|century|timeline|era)\b""").containsMatchIn(lowerRaw) -> QueryIntent.TIME
            Regex("""\b(weight|mass|how heavy|distance|how far|height|how tall|diameter|length|speed)\b""").containsMatchIn(lowerRaw) -> QueryIntent.MEASURE
            Regex("""\b(why|solution|solutions|problem|problems|cause|causes|fix|prevent|how to|how does|benefit)\b""").containsMatchIn(lowerRaw) -> QueryIntent.REASON_SOLUTION
            Regex("""\b(what is|what are|define|meaning|full form|types of|difference between|ke ho)\b""").containsMatchIn(lowerRaw) -> QueryIntent.DEFINITION
            else -> QueryIntent.GENERAL
        }
    }

    private fun correctCommonTypos(raw: String): String {
        return raw.lowercase(Locale.US)
            .replace("my everest", "mount everest")
            .replace("mt everest", "mount everest")
            .replace("mt. everest", "mount everest")
            .replace("m everest", "mount everest")
            .replace("crtl", "ctrl")
            .replace("traingle", "triangle")
            .replace("allzebra", "algebra")
            .replace("einstien", "einstein")
            .replace("budha", "buddha")
            .replace("kathmando", "kathmandu")
            .replace("distance btw", "distance between")
            .replace("dist between", "distance between")
    }

    suspend fun findBestMatch(rawQuery: String): KnowledgeEntity? = withContext(Dispatchers.IO) {
        val cleanedRaw = correctCommonTypos(rawQuery)
        val normalized = normalize(cleanedRaw)
        if (normalized.isBlank()) return@withContext null

        val intent = detectIntent(cleanedRaw)
        // Strip question-intent framing words to isolate the core subject ("where is mount everest" -> "mount everest")
        val subjectNorm = normalize(
            cleanedRaw.replace(
                Regex("""^(where is|where are|where was|where's|who is|who was|who invented|who discovered|when was|when did|what is|what are|what was|tell me about|about|info on|explain|describe|find|show me)\s+"""),
                "",
            ),
        )

        // 1. Exact match on full normalized query or extracted subject
        dao.findExact(normalized)?.let { return@withContext it }
        if (subjectNorm.isNotBlank() && subjectNorm != normalized && intent != QueryIntent.PERSON) {
            dao.findExact(subjectNorm)?.let { exact ->
                if (intent != QueryIntent.LOCATION || exact.category in setOf("Landmarks", "Countries", "Nepal", "Distances")) {
                    return@withContext exact
                }
            }
        }

        // 2. Gather candidates via FTS4 prefix query (fast for 100k+ entries)
        val ftsQuery = buildFtsQuery(cleanedRaw)
        val candidates = mutableListOf<KnowledgeEntity>()
        if (ftsQuery != null) {
            candidates.addAll(runCatching { dao.searchFts(ftsQuery, limit = 60) }.getOrDefault(emptyList()))
        }

        // 3. Always augment with LIKE for Devanagari/non-ASCII or exact subject lookup
        if (candidates.isEmpty() || containsNonAscii(normalized)) {
            candidates.addAll(dao.searchLike(normalized, limit = 30))
        }
        if (subjectNorm.length >= 3) {
            candidates.addAll(dao.searchLike(subjectNorm, limit = 25))
        }
        if (candidates.isEmpty()) {
            val tokens = tokenize(subjectNorm).filter { it.length >= 3 }.take(3)
            for (token in tokens) {
                candidates.addAll(dao.searchLike(token, limit = 20))
            }
        }
        if (candidates.isEmpty()) return@withContext null

        // 4. Intent-aware relevance ranking (title weighted 3x stronger than body/keywords!)
        val queryTokens = tokenize(normalized).filter { it !in STOP_WORDS }.ifEmpty { tokenize(normalized) }.toSet()
        var bestEntry: KnowledgeEntity? = null
        var bestScore = 0.0

        val unique = candidates.distinctBy { it.id }
        for (entry in unique) {
            val qNorm = entry.normalizedQuestion
            val kwTokens = tokenize(normalize(entry.keywords)).toSet()
            val titleTokens = tokenize(qNorm).toSet()
            val answerNorm = normalize(entry.answer)
            val answerTokens = tokenize(answerNorm).toSet()

            var score = 0.0

            // Exact or direct subject match on TITLE (strongest signal!)
            when {
                qNorm == subjectNorm && subjectNorm.length >= 3 -> score += 2.6
                qNorm == normalized -> score += 2.6
                subjectNorm.length >= 3 && qNorm.contains(subjectNorm) -> score += 1.55
                qNorm.length >= 3 && normalized.contains(qNorm) -> score += 1.65 + (qNorm.length.toDouble() / normalized.length.coerceAtLeast(1)) * 0.4
            }

            // Token matches weighted by field: Title (1.0) > Keywords (0.45) > Answer (0.2)
            var titleMatches = 0
            var kwMatches = 0
            var ansMatches = 0
            for (tok in queryTokens) {
                when {
                    tok in titleTokens -> titleMatches++
                    tok in kwTokens -> kwMatches++
                    titleTokens.any { it.startsWith(tok) || (tok.length >= 4 && it.length >= 4 && tok.startsWith(it)) } -> score += 0.4
                    tok in answerTokens -> ansMatches++
                }
            }
            if (queryTokens.isNotEmpty()) {
                val n = queryTokens.size.toDouble()
                score += (titleMatches / n) * 1.35 + (kwMatches / n) * 0.45 + (ansMatches / n) * 0.2
                if (titleTokens.isNotEmpty() && titleMatches > 0) {
                    score += (titleMatches.toDouble() / titleTokens.size) * 0.45
                }
            }

            // Intent alignment bonuses & penalties!
            when (intent) {
                QueryIntent.LOCATION -> {
                    if (entry.category in setOf("Landmarks", "Countries", "Nepal")) score += 0.75
                    if (Regex("""\b(located|border|district|capital|river|mountain|country|city|in the)\b""").containsMatchIn(answerNorm)) score += 0.35
                    if (entry.category in setOf("People", "History People") && !cleanedRaw.contains("born") && !cleanedRaw.contains("lived")) {
                        score -= 0.95
                    }
                }
                QueryIntent.PERSON -> {
                    if (entry.category in setOf("People", "History People", "About")) score += 0.7
                    if (entry.category in setOf("Weights", "Distances")) score -= 0.65
                }
                QueryIntent.TIME -> {
                    if (entry.category in setOf("Nepal History", "World History", "Nepal", "GK")) score += 0.45
                    if (Regex("""\b(1\d{3}|20\d{2})\b""").containsMatchIn(entry.answer)) score += 0.35
                }
                QueryIntent.MEASURE -> {
                    if (entry.category in setOf("Weights", "Distances")) score += 0.8
                    if (entry.category in setOf("People", "History People")) score -= 0.6
                }
                QueryIntent.REASON_SOLUTION -> {
                    if (entry.category in setOf("SciTech", "Health", "Tech", "Grammar")) score += 0.65
                    if (answerNorm.contains("solution") || answerNorm.contains("problem")) score += 0.4
                }
                QueryIntent.DEFINITION -> {
                    if (titleMatches > 0) score += 0.35
                }
                QueryIntent.GENERAL -> Unit
            }

            if (entry.isUserAdded) {
                score += 0.08
            }

            if (score > bestScore) {
                bestScore = score
                bestEntry = entry
            }
        }

        // Minimum confidence gate to avoid noisy false matches
        if (bestScore >= 0.62) bestEntry else null
    }

    suspend fun upsertKnowledge(
        id: Long = 0,
        question: String,
        answer: String,
        category: String = "Learned",
        keywords: String = "",
        isUserAdded: Boolean = true,
    ): Long = withContext(Dispatchers.IO) {
        val q = question.trim()
        val a = answer.trim()
        val entity = KnowledgeEntity(
            id = id,
            question = q,
            normalizedQuestion = normalize(q),
            answer = a,
            category = category.trim().ifBlank { "Learned" },
            keywords = keywords.trim(),
            isUserAdded = isUserAdded,
            updatedAt = System.currentTimeMillis(),
        )
        dao.upsert(entity)
    }

    suspend fun deleteKnowledge(id: Long) = withContext(Dispatchers.IO) {
        dao.deleteById(id)
    }

    suspend fun getDatabaseSizeBytes(): Long = withContext(Dispatchers.IO) {
        val dbFile = context.getDatabasePath(GChatDatabase.DB_NAME)
        val walFile = context.getDatabasePath("${GChatDatabase.DB_NAME}-wal")
        val shmFile = context.getDatabasePath("${GChatDatabase.DB_NAME}-shm")
        var total = 0L
        if (dbFile.exists()) total += dbFile.length()
        if (walFile.exists()) total += walFile.length()
        if (shmFile.exists()) total += shmFile.length()
        total
    }

    /**
     * Streams .json, .csv, or .txt knowledge packs directly into SQLite in batches of 500
     * so users can import massive offline packs (even 50,000+ entries) safely with low RAM.
     */
    suspend fun importFromUri(uri: Uri): ImportReport = withContext(Dispatchers.IO) {
        val rawName = uri.lastPathSegment?.lowercase(Locale.US) ?: ""
        val mime = context.contentResolver.getType(uri)?.lowercase(Locale.US) ?: ""

        var imported = 0
        var skipped = 0
        val batch = mutableListOf<KnowledgeEntity>()
        val now = System.currentTimeMillis()

        suspend fun flushBatch() {
            if (batch.isNotEmpty()) {
                dao.upsertAll(batch)
                imported += batch.size
                batch.clear()
            }
        }

        val input = context.contentResolver.openInputStream(uri)
            ?: throw IllegalStateException("Cannot open selected document")

        input.use { stream ->
            BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { reader ->
                val isJson = rawName.endsWith(".json") || mime.contains("json")
                if (isJson) {
                    val content = reader.readText().trim()
                    val parsed = parseJsonEntries(content, now)
                    skipped += parsed.second
                    for (item in parsed.first) {
                        batch.add(item)
                        if (batch.size >= 500) flushBatch()
                    }
                    flushBatch()
                } else {
                    val firstPeek = mutableListOf<String>()
                    var line: String?
                    var lineCount = 0
                    while (reader.readLine().also { line = it } != null) {
                        val cur = line!!.trim()
                        if (cur.isEmpty()) continue
                        if (lineCount == 0 && (cur.startsWith("[") || cur.startsWith("{"))) {
                            // JSON content even if extension wasn't .json
                            val rest = buildString {
                                append(cur).append('\n')
                                append(reader.readText())
                            }
                            val parsed = parseJsonEntries(rest, now)
                            skipped += parsed.second
                            for (item in parsed.first) {
                                batch.add(item)
                                if (batch.size >= 500) flushBatch()
                            }
                            flushBatch()
                            return@use
                        }
                        firstPeek.add(cur)
                        val entity = parseDelimitedLine(cur, isHeader = lineCount == 0, now = now)
                        if (entity != null) {
                            batch.add(entity)
                            if (batch.size >= 500) flushBatch()
                        } else if (lineCount > 0) {
                            skipped++
                        }
                        lineCount++
                    }
                    flushBatch()
                }
            }
        }
        ImportReport(imported = imported, skipped = skipped)
    }

    suspend fun exportToUri(uri: Uri): Int = withContext(Dispatchers.IO) {
        val entries = dao.getAllForExport()
        val array = JSONArray()
        for (e in entries) {
            array.put(
                JSONObject().apply {
                    put("question", e.question)
                    put("answer", e.answer)
                    put("category", e.category)
                    put("keywords", e.keywords)
                    put("custom", e.isUserAdded)
                },
            )
        }
        val output = context.contentResolver.openOutputStream(uri)
            ?: throw IllegalStateException("Cannot write to selected document")
        output.use { stream ->
            OutputStreamWriter(stream, Charsets.UTF_8).use { writer ->
                writer.write(array.toString(2))
            }
        }
        entries.size
    }

    suspend fun exportSamplePackToUri(uri: Uri): Int = withContext(Dispatchers.IO) {
        val sample = JSONArray().apply {
            put(
                JSONObject().apply {
                    put("question", "capital of bhutan")
                    put("answer", "The capital of Bhutan is Thimphu.")
                    put("category", "Geography")
                    put("keywords", "thimphu bhutan asia")
                },
            )
            put(
                JSONObject().apply {
                    put("question", "what is kotlin")
                    put("answer", "Kotlin is a modern, concise, null-safe programming language used heavily for Android development.")
                    put("category", "Tech")
                    put("keywords", "android coding language")
                },
            )
            put(
                JSONObject().apply {
                    put("question", "formula for density")
                    put("answer", "Density = Mass / Volume (ρ = m / V), typically measured in kg/m³ or g/cm³.")
                    put("category", "Science")
                    put("keywords", "physics mass volume")
                },
            )
        }
        val output = context.contentResolver.openOutputStream(uri)
            ?: throw IllegalStateException("Cannot write sample pack")
        output.use { stream ->
            OutputStreamWriter(stream, Charsets.UTF_8).use { writer ->
                writer.write(sample.toString(2))
            }
        }
        sample.length()
    }

    private fun parseJsonEntries(content: String, now: Long): Pair<List<KnowledgeEntity>, Int> {
        val out = mutableListOf<KnowledgeEntity>()
        var skipped = 0
        when {
            content.startsWith("[") -> {
                val arr = JSONArray(content)
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i)
                    if (obj == null) {
                        skipped++
                        continue
                    }
                    val q = obj.optString("question").ifBlank { obj.optString("q") }.trim()
                    val a = obj.optString("answer").ifBlank { obj.optString("a") }.trim()
                    if (q.isEmpty() || a.isEmpty()) {
                        skipped++
                        continue
                    }
                    val cat = obj.optString("category").ifBlank { "Imported" }.trim()
                    val kw = obj.optString("keywords").ifBlank { obj.optString("tags") }.trim()
                    out.add(
                        KnowledgeEntity(
                            question = q,
                            normalizedQuestion = normalize(q),
                            answer = a,
                            category = cat,
                            keywords = kw,
                            isUserAdded = true,
                            updatedAt = now,
                        ),
                    )
                }
            }
            content.startsWith("{") -> {
                val obj = JSONObject(content)
                val keys = obj.keys()
                while (keys.hasNext()) {
                    val k = keys.next().trim()
                    val v = obj.optString(k).trim()
                    if (k.isNotEmpty() && v.isNotEmpty()) {
                        out.add(
                            KnowledgeEntity(
                                question = k,
                                normalizedQuestion = normalize(k),
                                answer = v,
                                category = "Imported",
                                keywords = "",
                                isUserAdded = true,
                                updatedAt = now,
                            ),
                        )
                    } else {
                        skipped++
                    }
                }
            }
        }
        return out to skipped
    }

    private fun parseDelimitedLine(line: String, isHeader: Boolean, now: Long): KnowledgeEntity? {
        if (line.startsWith("#") || line.startsWith("//")) return null
        val parts = when {
            "|" in line -> line.split("|")
            "\t" in line -> line.split("\t")
            "," in line -> splitCsvLine(line)
            else -> return null
        }.map { it.trim().trim('"') }

        if (parts.size < 2) return null
        val q = parts[0]
        val a = parts[1]
        if (isHeader && q.lowercase(Locale.US) in setOf("question", "q", "prompt", "key")) return null
        if (q.isBlank() || a.isBlank()) return null

        val cat = parts.getOrNull(2)?.ifBlank { "Imported" } ?: "Imported"
        val kw = parts.getOrNull(3).orEmpty()
        return KnowledgeEntity(
            question = q,
            normalizedQuestion = normalize(q),
            answer = a,
            category = cat,
            keywords = kw,
            isUserAdded = true,
            updatedAt = now,
        )
    }

    private fun splitCsvLine(line: String): List<String> {
        val result = mutableListOf<String>()
        val sb = StringBuilder()
        var inQuotes = false
        var i = 0
        while (i < line.length) {
            val ch = line[i]
            when {
                ch == '"' && i + 1 < line.length && line[i + 1] == '"' && inQuotes -> {
                    sb.append('"')
                    i++
                }
                ch == '"' -> inQuotes = !inQuotes
                ch == ',' && !inQuotes -> {
                    result.add(sb.toString())
                    sb.clear()
                }
                else -> sb.append(ch)
            }
            i++
        }
        result.add(sb.toString())
        return result
    }

    private fun buildFtsQuery(raw: String): String? {
        val tokens = raw.lowercase(Locale.US)
            .split(Regex("[^a-zA-Z0-9]+"))
            .filter { it.length >= 2 && it !in STOP_WORDS }
            .distinct()
            .take(6)
        if (tokens.isEmpty()) return null
        return tokens.joinToString(" OR ") { "$it*" }
    }

    private fun containsNonAscii(text: String): Boolean = text.any { it.code > 127 }

    companion object {
        private val STOP_WORDS = setOf(
            "the", "is", "are", "was", "were", "what", "who", "when", "where",
            "why", "how", "can", "you", "tell", "me", "about", "of", "in", "on",
            "to", "for", "a", "an", "and", "or", "do", "does", "did", "with", "my",
        )

        fun normalize(text: String): String {
            return text.lowercase(Locale.US)
                .replace(Regex("[?？!।.,:;\"'()\\[\\]{}]"), " ")
                .replace(Regex("\\s+"), " ")
                .trim()
        }

        fun tokenize(normalized: String): List<String> {
            return normalized.split(" ").filter { it.length >= 2 }
        }

        fun formatBytes(bytes: Long): String {
            return when {
                bytes < 1024 -> "$bytes B"
                bytes < 1024 * 1024 -> String.format(Locale.US, "%.1f KB", bytes / 1024.0)
                else -> String.format(Locale.US, "%.2f MB", bytes / (1024.0 * 1024.0))
            }
        }
    }
}
