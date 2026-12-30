package com.example.engine

import java.util.Locale
import kotlin.math.abs

/**
 * Forgiving input normalizer + conversational intent awareness.
 * Fixes common typos, broken sentences, and chat shorthand BEFORE routing, so
 * inputs like "wrte essy abt cow in simpl words", "captial of inida",
 * "shorcut of pste", "defination of soud", or "wht is javascrpt" all work cleanly.
 */
object SmartInputNormalizer {

    private val phraseReplacements: List<Pair<Regex, String>> = listOf(
        Regex("""\bshort\s+cut(s)?\b""") to "shortcut$1",
        Regex("""\bkey\s+board\b""") to "keyboard",
        Regex("""\bmy\s+everest\b""") to "mount everest",
        Regex("""\bmt\.?\s+everest\b""") to "mount everest",
        Regex("""\bmamtma\s+gandi\b""") to "mahatma gandhi",
        Regex("""\bmahatama\s+gandhi\b""") to "mahatma gandhi",
        Regex("""\bjava\s+script\b""") to "javascript",
        Regex("""\beasy\s+words?\b""") to "simple words",
        Regex("""\bsimpl(?:e|y)\s+wrd(s)?\b""") to "simple words",
        Regex("""\bb/w\b""") to "between",
    )

    private val wordMap: Map<String, String> = mapOf(
        // Essay typos
        "essy" to "essay", "eassy" to "essay", "eassay" to "essay", "esey" to "essay",
        "esssay" to "essay", "esays" to "essay", "essays" to "essay", "asssy" to "essay",
        "esay" to "essay", "ecay" to "essay", "essayy" to "essay",
        "composision" to "composition", "compositon" to "composition", "peragraph" to "paragraph",
        // Simple mode typos
        "simpl" to "simple", "simpel" to "simple", "siple" to "simple", "eazy" to "easy",
        "wrds" to "words", "wrd" to "word", "wrds." to "words", "wods" to "words",
        // Writing verbs
        "wrte" to "write", "wriet" to "write", "writ" to "write", "wirte" to "write", "rite" to "write", "wryte" to "write",
        // Shortcuts & keys
        "shorcut" to "shortcut", "shortct" to "shortcut", "sortcut" to "shortcut",
        "shotcut" to "shortcut", "shrtcut" to "shortcut", "shortkut" to "shortcut",
        "shorcuts" to "shortcuts", "shortcts" to "shortcuts", "sortcuts" to "shortcuts",
        "crtl" to "ctrl", "cntrl" to "ctrl", "ctlr" to "ctrl",
        "pste" to "paste", "past" to "paste", "paest" to "paste", "pest" to "paste",
        "cpy" to "copy", "coyp" to "copy", "copi" to "copy",
        "sava" to "save", "sav" to "save", "unod" to "undo",
        // Countries / capitals / currencies / national symbols / religions / developer
        "captial" to "capital", "capitel" to "capital", "capitol" to "capital",
        "cpital" to "capital", "capial" to "capital", "captal" to "capital",
        "currancy" to "currency", "curency" to "currency", "curreny" to "currency",
        "natinal" to "national", "natonal" to "national", "nationl" to "national",
        "anthm" to "anthem", "antem" to "anthem", "antham" to "anthem",
        "anmal" to "animal", "animel" to "animal", "flwer" to "flower", "flowr" to "flower",
        "religon" to "religion", "religous" to "religious", "religionss" to "religions",
        "hindusm" to "hinduism", "buddism" to "buddhism", "christanity" to "christianity",
        "devloper" to "developer", "developr" to "developer", "develper" to "developer",
        "gchat" to "g-chat",
        "inida" to "india", "indai" to "india", "nepl" to "nepal", "npeal" to "nepal",
        "japn" to "japan", "jpan" to "japan", "chin" to "china", "chian" to "china",
        "amerca" to "america", "britan" to "britain", "frace" to "france",
        // Definitions / Grammar / Science
        "defination" to "definition", "definiton" to "definition", "definetion" to "definition",
        "defintion" to "definition", "definision" to "definition", "def" to "definition",
        "grammer" to "grammar", "gramar" to "grammar", "grmr" to "grammar", "gramer" to "grammar",
        "soud" to "sound", "soung" to "sound", "heatt" to "heat", "haet" to "heat",
        "elctricity" to "electricity", "electrisity" to "electricity", "enrgy" to "energy",
        "gravit" to "gravity", "gravty" to "gravity", "engish" to "english", "englsih" to "english",
        "tenes" to "tense", "tenc" to "tense", "vovels" to "vowels",
        // Coding typos
        "javascrpt" to "javascript", "javscript" to "javascript", "javascrip" to "javascript",
        "jvscript" to "javascript", "htlm" to "html", "hmtl" to "html",
        "pyton" to "python", "phyton" to "python", "pythn" to "python",
        "progrming" to "programming", "programing" to "programming", "codng" to "coding",
        // Chat shorthand & fillers
        "wht" to "what", "wat" to "what", "whts" to "whats", "whot" to "what",
        "abt" to "about", "abot" to "about", "abaut" to "about",
        "btw" to "between", "betwen" to "between", "btwn" to "between",
        "frm" to "from", "knw" to "know", "tel" to "tell", "tll" to "tell",
        "plz" to "please", "pls" to "please", "pleas" to "please",
        "u" to "you", "ur" to "your", "r" to "are",
        "gandi" to "gandhi", "einstien" to "einstein", "traingle" to "triangle",
        "allzebra" to "algebra", "dist" to "distance", "distence" to "distance",
        "components" to "composite", "component" to "composite", "composit" to "composite",
    )

    // Key command words safe for 1-2 edit fuzzy matching (only when len >= 5)
    private val fuzzyTargets = listOf(
        "essay", "shortcut", "capital", "currency", "definition", "grammar",
        "javascript", "python", "electricity", "distance", "country", "alphabet",
        "language", "composite", "paragraph", "simple",
    )

    /**
     * Produces a cleaned, typo-corrected sentence while preserving numbers, math operators,
     * punctuation needed by equations, and original meaning.
     */
    fun normalize(raw: String): String {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) return ""

        // Keep pure math expressions / Morse / code tags untouched
        if (Regex("""^[0-9+\-*/^().,\s×÷−²³%!=<>]+$""").matches(trimmed)) {
            return trimmed
        }

        var s = trimmed.lowercase(Locale.US)
            .replace(Regex("""\s+"""), " ")

        for ((rx, rep) in phraseReplacements) {
            s = rx.replace(s, rep)
        }

        // Token-by-token typo repair (preserve punctuation attached at edges)
        val out = s.split(" ").map { token ->
            // Skip tokens that look like math equations ("2x+3=7", "a=b", "ctrl+c")
            if (token.contains('+') || token.contains('=') || token.any { it.isDigit() }) {
                return@map token
                    .replace("crtl", "ctrl")
                    .replace("cntrl", "ctrl")
            }
            val lead = token.takeWhile { !it.isLetterOrDigit() }
            val trail = token.takeLastWhile { !it.isLetterOrDigit() }
            val core = token.removePrefix(lead).removeSuffix(trail)
            if (core.isEmpty()) return@map token

            // Guard: don't replace standalone "r" when preceded by "v=" or "p=" style formula contexts
            val mapped = when {
                core == "r" && (s.contains("circle") || s.contains("radius") || s.contains("area") || s.contains("volume") || s.contains("ohm")) -> core
                core == "u" && (s.contains("velocity") || s.contains("physics") || s.contains("kinematic")) -> core
                core == "components" && (s.contains("computer") || s.contains("hardware") || s.contains("pc") || s.contains("cell")) -> core
                core == "component" && (s.contains("computer") || s.contains("hardware") || s.contains("pc") || s.contains("cell")) -> core
                else -> wordMap[core] ?: fuzzyRepair(core)
            }
            lead + mapped + trail
        }

        return out.joinToString(" ")
            .replace(Regex("""\b(?:please|kindly)\s+"""), "")
            .trim()
    }

    private fun fuzzyRepair(word: String): String {
        if (word.length < 5 || word.length > 14) return word
        if (word in fuzzyTargets) return word
        var best: String? = null
        var bestDist = Int.MAX_VALUE
        for (target in fuzzyTargets) {
            if (abs(word.length - target.length) > 2) continue
            val d = levenshtein(word, target)
            val threshold = if (target.length >= 8) 2 else 1
            if (d in 1..threshold && d < bestDist) {
                best = target
                bestDist = d
            }
        }
        return best ?: word
    }

    private fun levenshtein(a: String, b: String): Int {
        if (a == b) return 0
        if (a.isEmpty()) return b.length
        if (b.isEmpty()) return a.length
        val prev = IntArray(b.length + 1) { it }
        val cur = IntArray(b.length + 1)
        for (i in 1..a.length) {
            cur[0] = i
            for (j in 1..b.length) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                cur[j] = minOf(
                    cur[j - 1] + 1,
                    prev[j] + 1,
                    prev[j - 1] + cost,
                )
            }
            for (j in 0..b.length) prev[j] = cur[j]
        }
        return prev[b.length]
    }

    /**
     * Handles smart conversational awareness, testing/challenge prompts, and playful
     * out-of-the-box responses so G-Chat feels perceptive and clever offline.
     */
    fun smartConversationReply(raw: String, normalized: String): BotReply? {
        val q = normalized.trimEnd('?', '!', '.')

        return when {
            Regex("""\b(are you smart|how smart are you|are you intelligent|are you genius|test your knowledge|check your brain|check your knowledge|i am testing you|testing you|prove you are smart|can you think)\b""").containsMatchIn(q) ->
                BotReply(
                    title = "Challenge Accepted! 🧠",
                    body = "Try me offline — no internet needed! Throw a riddle, a typo-filled sentence, math algebra, coding syntax, or an out-of-the-box trick question my way.",
                    detailBox = "Quick IQ test ideas:\n• \"if a=b and b=c then c=?\"\n• \"wrte essy on rain in simpl words 200 words\"\n• \"what is the capital of india\"\n• \"shortcut of paste\"\n• \"is 97 prime\"\n• \"distance between sun and earth\"",
                    badge = "Smart Chat",
                )
            Regex("""\b(are you real ai|are you human|are you a robot|are you offline|are you online|do you have internet|do you need wifi)\b""").containsMatchIn(q) ->
                BotReply(
                    title = "100% Offline Smart Engine",
                    body = "I'm G-Chat — not a human and not connected to Wi-Fi! Everything runs right on your phone in milliseconds using custom math, logic, grammar, coding, essay, and SQLite FTS4 knowledge engines.",
                    detailBox = "Zero internet required • Zero ads • Private on-device memory • Unlimited teachable vault.",
                    badge = "Smart Chat",
                )
            Regex("""\b(you are dumb|you are stupid|you are wrong|bad answer|not smart|useless|fool)\b""").containsMatchIn(q) ->
                BotReply(
                    title = "Fair call — let me do better!",
                    body = "I missed the mark there. Tell me exactly what you wanted — or teach me the right answer permanently so I never miss it again!",
                    detailBox = "Tip: Type 'learn: your question = exact answer' to upgrade my offline brain instantly.",
                    badge = "Feedback",
                )
            Regex("""\b(who is smarter|me or you|am i smart|can you beat me)\b""").containsMatchIn(q) ->
                BotReply(
                    title = "You Win the Best Part!",
                    body = "I'm faster at primes, shortcuts, and 40,000-word essays — but you have real curiosity, imagination, and wisdom. Together we're a pretty unbeatable team!",
                    badge = "Smart Chat",
                )
            Regex("""\b(what can you do|your features|help me|what do you know|how to use)\b""").containsMatchIn(q) ->
                BotReply(
                    title = "Everything G-Chat Can Do Offline",
                    body = "Ask naturally — even with typos! I understand your exact intention and give focused answers.",
                    detailBox = "• Exact facts: 'capital of india', 'shortcut of paste'\n• Definitions: 'what is sound', 'what is heat', 'what is gravity'\n• English grammar: 'tenses', 'active passive voice', 'articles'\n• Coding: 'html', 'css', 'javascript', 'python', 'kotlin', 'sql'\n• Essays (up to 40k words!): 'essay on cow in simple words 300 words'\n• Math, Algebra & Numbers: '6×6', '2(x+3)=14', 'prime numbers 1 to 100'\n• Logic & Riddles: 'if a=b then b=?', '2, 4, 8, 16, ?'\n• Space, Countries, History, Global Figures, Alphabets & Languages",
                    badge = "Guide",
                )
            else -> null
        }
    }
}
