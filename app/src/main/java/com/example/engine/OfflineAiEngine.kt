package com.example.engine

import com.example.data.AlphabetAndLanguagesPack
import com.example.data.CountrySymbolsData
import com.example.data.DefinitionsGrammarAndCodingPack
import com.example.data.GlobalFiguresPack
import com.example.data.KnowledgeRepository
import com.example.data.NepalDetailedPack
import com.example.data.WorldCountriesData
import com.example.data.WorldHistoryAndSciencePack
import com.example.data.WorldKnowledgePacks
import com.example.data.WorldReligionsPack
import java.util.Locale
import kotlin.random.Random

data class BotReply(
    val title: String = "",
    val body: String,
    val detailBox: String = "",
    val badge: String = "G-Chat",
    val unmatchedQuery: String = "",
)

class OfflineAiEngine(
    private val knowledgeRepository: KnowledgeRepository,
) {
    private val scienceFacts = listOf(
        "Light from the Sun takes about 8 minutes 20 seconds to reach Earth.",
        "Water expands slightly when it freezes, which is why ice floats.",
        "Mitochondria generate most of a eukaryotic cell's ATP.",
        "Sound travels roughly 4× faster in water than in dry air at room temperature.",
        "Neutron stars can pack more than the Sun's mass into a sphere ~20 km wide.",
        "DNA base pairing follows Chargaff's rules: A pairs with T, and C pairs with G.",
        "A day on Venus is longer than a year on Venus.",
        "Honey stored in sealed jars can remain edible for thousands of years.",
        "Your brain uses roughly 20% of your body's energy despite being ~2% of its mass.",
    )

    suspend fun respond(rawInput: String): BotReply {
        val input = rawInput.trim()
        val normalized = SmartInputNormalizer.normalize(input)
        val q = normalized.lowercase(Locale.US)

        // 0. Inline teaching shortcut: "learn: question = answer" or "teach: Q | A"
        tryInlineTeach(input)?.let { return it }

        // 0a. Smart conversational & knowledge-check awareness
        SmartInputNormalizer.smartConversationReply(input, normalized)?.let { return it }

        // 0b. Offline long-form & simple-words essay generator (up to 40,000 words, typo-tolerant!)
        EssayEngine.tryWrite(normalized)?.let { return it }

        // 0c. Out-of-the-box logic solver (if a=b then b=?, transitivity, sequences, clock, compass, riddles)
        LogicPuzzleEngine.trySolve(normalized)?.let { return it }

        // 0d. Complete Number Theory engine (primes, composites, factors, Roman, tables, analyzer)
        NumberTheoryEngine.trySolve(normalized)?.let { return it }

        // 0e. Alphabets (English/Devanagari/Greek/NATO/Morse) & World/Nepal Languages
        AlphabetAndLanguagesPack.lookupDirect(if (q.contains("morse")) input else normalized)?.let { return it }

        // 0f. Exact focused country symbols (anthem, animal, bird, flower for all 195 nations!)
        CountrySymbolsData.lookupDirect(normalized)?.let { return it }

        // 0f2. Exact focused country queries ("capital of india" -> ONLY New Delhi!)
        if (Regex("""\b(capital|currency|countries in|all countries|how many countries|world countries)\b""").containsMatchIn(q)) {
            WorldCountriesData.lookup(normalized)?.let { return it }
        }

        // 0f3. World & Nepal religions, main sacred books, teachings, and moral stories
        WorldReligionsPack.lookupDirect(normalized)?.let { return it }

        // 0f4. Rich spoken-ready Nepal encyclopedia ("tell me about nepal", provinces, flag, festivals, food, UNESCO)
        NepalDetailedPack.lookupDirect(normalized)?.let { return it }

        // 0g. Physics/Science Definitions (sound, heat, light...), Detailed English Grammar & Coding (HTML/JS/CSS/Python/Kotlin/SQL)
        DefinitionsGrammarAndCodingPack.lookupDirect(normalized)?.let { return it }

        // 0h. Full-detail global historical & spiritual figures (Sai Baba, Mahatma Gandhi, Einstein, etc.)
        GlobalFiguresPack.lookupDirect(normalized)?.let { return it }

        // 1. Direct encyclopedia fast paths (exact Ctrl/Alt/Win + action shortcuts, landmarks, people, weights, 2D/3D shapes)
        WorldKnowledgePacks.lookupDirect(normalized)?.let { return it }

        // 1b. Smart intent & universe distances (all pairs + deep space), sci-tech problems/solutions, Nepal & World history
        WorldHistoryAndSciencePack.lookupDirect(normalized)?.let { return it }

        // 2. Formula solver & lookup (2D/3D geometry, finance, physics, series, coordinates)
        FormulaEngine.trySolve(input)?.let { return it }

        // 3. Algebra, identities, linear/quadratic/simultaneous equations, factoring, calculus
        AlgebraEngine.trySolve(input)?.let { return it }

        // 4. Smart calculator (with Unicode ×/÷/−/²/³ fix), PEMDAS steps, stats, units & number theory
        SmartMathEngine.trySolve(input)?.let { return it }

        // 5. Bilingual EN/NP Date, Time & Bikram Sambat calendar
        if (DateTimeEngine.isDateTimeQuery(q)) {
            return DateTimeEngine.reply(q)
        }

        // 6. Random science fact
        if (Regex("""\b(science|fact|trivia|space|biology)\b""").containsMatchIn(q) &&
            q.split(Regex("\\s+")).size <= 4 &&
            !q.contains("what is")
        ) {
            return BotReply(
                title = "Science Fact",
                body = scienceFacts[Random.nextInt(scienceFacts.size)],
                badge = "Science",
            )
        }

        // 7. All 195 Sovereign Countries lookup (capital, region, currency, key fact)
        WorldCountriesData.lookup(normalized)?.let { return it }

        // 8. Scalable SQLite FTS4 + fuzzy ranking across ALL seeded + user-taught + imported knowledge
        knowledgeRepository.findBestMatch(normalized)?.let { entry ->
            return BotReply(
                title = entry.question.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.US) else it.toString() },
                body = entry.answer,
                badge = if (entry.isUserAdded) "Learned" else entry.category,
            )
        }

        // 9. Helpful fallback with 1-tap Teach action
        return BotReply(
            title = "No exact offline match yet",
            body = "Teach G-Chat this answer offline! Try 'national anthem of nepal', 'national animal of india', 'all religions', 'holy book of islam', 'essay on g-chat developer in 20 words', 'what is sound', 'capital of india', or 'shortcut of paste'.",
            detailBox = "Quick teach syntax:\nlearn: $input = your answer here",
            badge = "Offline",
            unmatchedQuery = input,
        )
    }

    private suspend fun tryInlineTeach(input: String): BotReply? {
        val m = Regex("""^(?:learn|teach)\s*:\s*(.+?)\s*(?:=|\|)\s*(.+)$""", RegexOption.IGNORE_CASE)
            .find(input) ?: return null
        val question = m.groupValues[1].trim()
        val answer = m.groupValues[2].trim()
        if (question.isEmpty() || answer.isEmpty()) return null

        knowledgeRepository.upsertKnowledge(
            question = question,
            answer = answer,
            category = "Learned",
            isUserAdded = true,
        )
        return BotReply(
            title = "Saved to Knowledge Vault",
            body = "I learned \"$question\" and indexed it in SQLite FTS4. Ask me anytime offline!",
            detailBox = "Q: $question\nA: $answer",
            badge = "Learned",
        )
    }

    companion object {
        val welcomeGreetings = listOf(
            "Heyy!",
            "Namaste",
            "G-Chat Offline",
            "Ask Anything",
            "Hey legend!",
            "JAY NEPAL",
        )

        val quickChips = listOf(
            "tell me about nepal",
            "national anthem of nepal",
            "provinces of nepal",
            "all religions",
            "essay on g-chat developer",
            "what is sound",
            "capital of india",
            "shortcut of paste",
            "english grammar",
            "javascript",
            "if a=b then b=?",
            "prime numbers 1 to 100",
        )
    }
}
