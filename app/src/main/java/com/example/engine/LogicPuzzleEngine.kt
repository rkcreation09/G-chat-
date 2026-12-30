package com.example.engine

import com.example.data.SeedKnowledge.SeedItem
import java.util.Locale
import kotlin.math.abs

/**
 * Offline logical reasoning & out-of-the-box puzzle engine.
 * Solves dynamically:
 * - Equality symmetry: "if a=b then b=?" -> b = a (works for any letters/words/numbers!)
 * - Transitivity chains: "if a=b and b=c then a=?" -> a = c; "A is taller than B and B is taller than C"
 * - Substitution conditionals: "if a=5 and b=a+3 then b=?"
 * - Syllogisms: "if all dogs are animals and max is a dog"
 * - Number & letter sequence prediction: "2, 4, 6, 8, ?", "1, 1, 2, 3, 5, ?", "A, C, E, ?"
 * - Clock hand angle: "angle between clock hands at 3:30"
 * - Compass turn puzzles: "facing north turn right then right"
 * - Classic lateral-thinking riddles & trick questions
 */
object LogicPuzzleEngine {

    private data class Riddle(
        val triggers: List<String>,
        val question: String,
        val answer: String,
        val explanation: String,
    )

    private val riddles: List<Riddle> = listOf(
        Riddle(listOf("iron or 1 kg cotton", "1kg iron", "pound of feathers", "kg of feathers", "kg cotton", "heavier iron"), "Which is heavier: 1 kg of iron or 1 kg of cotton?", "They weigh the EXACT same: 1 kg!", "Density differs (cotton takes much more volume than iron), which tricks the brain — but mass is identical (1 kg = 1 kg)."),
        Riddle(listOf("overtake the person in 2nd", "pass the person in second", "overtake 2nd place", "pass 2nd place"), "If you overtake the person in 2nd place in a race, what place are you in?", "You are in 2nd place!", "Many people blurt '1st place', but overtaking the 2nd runner puts you in their spot (2nd) — the 1st runner is still ahead."),
        Riddle(listOf("overtake the last", "pass the last person"), "If you overtake the last person in a race, what place are you in?", "Impossible — you can't overtake the last person!", "If you are behind someone, they aren't in last place — you are."),
        Riddle(listOf("17 sheep", "all but 9 die", "all but 9"), "A farmer has 17 sheep and all but 9 die. How many are left?", "9 sheep are left.", "The phrase 'all but 9' means 9 survived!"),
        Riddle(listOf("how many months have 28 days", "months with 28 days"), "How many months have 28 days?", "All 12 months!", "February has only 28 (or 29 in leap years), while every other month ALSO contains a 28th day."),
        Riddle(listOf("electric train", "which way does the smoke"), "An electric train moves north at 100 km/h. Which way does the smoke blow?", "There is NO smoke!", "Electric trains run on electricity, not coal or diesel — so they don't produce smoke."),
        Riddle(listOf("rooster lays an egg", "cock lays an egg"), "If a rooster lays an egg on a slanted roof, which side does it roll?", "Roosters don't lay eggs!", "Only hens lay eggs."),
        Riddle(listOf("keys that open no locks", "keys but no locks"), "What has keys that open no locks?", "A keyboard (or a piano).", "Lateral thinking: 'keys' can mean buttons/musical keys rather than door keys."),
        Riddle(listOf("wetter as it dries", "wetter the more it dries"), "What gets wetter as it dries?", "A towel.", "As a towel dries your body, it absorbs water and gets wetter itself."),
        Riddle(listOf("father's son", "brothers and sisters i have none", "that man's father is my father's son"), "Brothers and sisters I have none, but that man's father is my father's son. Who is he?", "My son!", "Since you have no brothers, 'my father's son' is YOU. So you are that man's father."),
        Riddle(listOf("mary's father has 5", "five daughters"), "Mary's father has 5 daughters: Nana, Nene, Nini, Nono. What is the 5th daughter's name?", "Mary!", "The question already told you the father is MARY's father — not 'Nunu'."),
        Riddle(listOf("bat and a ball", "bat and ball cost"), "A bat and a ball cost $1.10 total. The bat costs $1.00 more than the ball. How much does the ball cost?", "$0.05 (5 cents)!", "If ball = $0.05, then bat = $1.05 ($1.00 more). Together: $1.05 + $0.05 = $1.10. (If ball were $0.10, total would be $1.20!)"),
        Riddle(listOf("5 machines", "5 minutes to make 5 widgets"), "If 5 machines take 5 minutes to make 5 widgets, how long do 100 machines take to make 100 widgets?", "5 minutes!", "Each machine makes 1 widget in 5 minutes — so 100 machines working simultaneously still take just 5 minutes."),
        Riddle(listOf("lily pad", "doubles in size every day", "48 days to cover"), "A patch of lily pads doubles daily. If it takes 48 days to cover the whole lake, how many days to cover half?", "47 days!", "Working backward from full coverage on day 48, it must be half-full the day before (day 47)."),
        Riddle(listOf("3 apples", "take away 2", "you take two"), "If there are 3 apples and you take away 2, how many do YOU have?", "You have 2 apples!", "Because YOU took 2 apples, those 2 are the ones you hold."),
        Riddle(listOf("before mount everest was discovered", "highest mountain before everest"), "What was the highest mountain on Earth before Mount Everest was discovered?", "Still Mount Everest!", "Just because humans hadn't measured or discovered it yet didn't stop it from being the highest."),
        Riddle(listOf("once in a minute", "twice in a moment"), "What occurs once in a minute, twice in a moment, and never in a thousand years?", "The letter 'M'.", "M-inute (1), M-o-M-ent (2), thousand years (0)."),
        Riddle(listOf("cities, but no houses", "mountains, but no trees", "water, but no fish"), "What has cities but no houses, mountains but no trees, and water but no fish?", "A map.", "A map represents geographic features symbolically without holding real objects."),
        Riddle(listOf("hands, but can not clap", "hands but cannot clap"), "What has hands but can't clap?", "A clock.", "Hour, minute, and second hands move around the clock face."),
        Riddle(listOf("broken before you can use it", "must be broken before"), "What has to be broken before you can use it?", "An egg.", "You have to crack the shell to cook or bake with it."),
        Riddle(listOf("goes up but never comes down", "goes up and never comes down"), "What goes up but never comes down?", "Your age.", "Time only moves forward, so age only increases."),
        Riddle(listOf("head and a tail", "no body"), "What has a head and a tail but no body?", "A coin.", "Coins have a heads side and a tails side."),
        Riddle(listOf("chicken or the egg", "came first chicken"), "Which came first: the chicken or the egg?", "Biologically, the egg came first!", "Egg-laying creatures (dinosaurs, reptiles, fish) existed hundreds of millions of years before the first bird/chicken evolved from a mutated proto-chicken egg."),
        Riddle(listOf("full of holes but still holds water"), "What is full of holes but still holds water?", "A sponge.", "Its porous structure traps water via capillary action."),
        Riddle(listOf("two mothers and two daughters"), "Two mothers and two daughters went fishing and caught 3 fish — one each. How?", "There were only 3 people: Grandmother, Mother, and Daughter.", "The Mother is both a daughter (to Grandmother) and a mother (to Daughter)."),
        Riddle(listOf("you can catch", "not throw"), "What can you catch, but not throw?", "A cold.", "Wordplay on 'catch' meaning contract an illness."),
        Riddle(listOf("starts with e and ends with e", "only one letter"), "What begins with 'E', ends with 'E', and contains only one letter?", "An envelope.", "Wordplay on 'letter' (alphabet character vs. mailed letter)."),
        Riddle(listOf("plane crashes on the border", "survivors"), "A plane crashes on the exact border of Nepal and China. Where do they bury the survivors?", "You don't bury SURVIVORS!", "Survivors are alive!"),
        Riddle(listOf("take off my skin", "make you cry"), "Take off my skin and I won't cry, but you will! What am I?", "An onion.", "Peeling an onion releases volatile sulfur compounds that irritate eyes."),
        Riddle(listOf("more you take, the more you leave behind"), "The more you take, the more you leave behind. What are they?", "Footsteps.", "Every step you take leaves another footprint behind."),
        Riddle(listOf("always in front of you", "can't be seen"), "What is always in front of you but can't be seen?", "The future.", "Time ahead of you hasn't happened yet."),
        Riddle(listOf("speak without a mouth", "hear without ears"), "I speak without a mouth and hear without ears. I have no body, but I come alive with wind. What am I?", "An echo.", "Sound reflects off walls or mountains."),
        Riddle(listOf("10 candles", "3 blow out"), "There are 10 lit candles. Wind blows out 3. How many candles remain in the morning?", "3 candles (if left burning overnight)!", "The 7 lit candles burn completely away; only the 3 extinguished ones remain!"),
        Riddle(listOf("divide 30 by half and add 10"), "Divide 30 by half and add 10. What do you get?", "70!", "Half is 0.5, NOT 2. So 30 ÷ 0.5 = 60, and 60 + 10 = 70."),
        Riddle(listOf("if yesterday was tomorrow"), "If yesterday was tomorrow, today would be Friday. What day is today?", "Sunday (or Wednesday depending on phrasing)!", "Standard reading: 'If (actual tomorrow) were treated as yesterday, today would be Friday' → Friday + 2 = Sunday. Reverse reading ('if actual yesterday were tomorrow') → Friday − 2 = Wednesday."),
        Riddle(listOf("a doctor gives you 3 pills"), "A doctor gives you 3 pills and says take 1 every 30 minutes. How long do they last?", "60 minutes (1 hour)!", "Pill 1 at 0 min, Pill 2 at 30 min, Pill 3 at 60 min."),
        Riddle(listOf("blue house is made of blue bricks", "green house"), "If a red house is made of red bricks and a blue house of blue bricks, what is a greenhouse made of?", "Glass!", "A greenhouse is a clear glass structure for growing plants."),
        Riddle(listOf("word is spelled incorrectly in every dictionary"), "Which word is spelled incorrectly in every dictionary?", "The word 'incorrectly'!", "Literally spelled i-n-c-o-r-r-e-c-t-l-y."),
    )

    fun allSeedItems(): List<SeedItem> = riddles.map { r ->
        SeedItem(
            q = r.question,
            a = "${r.answer}\nLogic: ${r.explanation}",
            category = "Logic",
            keywords = "riddle logic puzzle trick out of box brain teaser",
        )
    }

    fun trySolve(rawInput: String): BotReply? {
        val raw = rawInput.trim()
        val q = raw.lowercase(Locale.US)
            .replace("−", "-")
            .replace("×", "*")
            .replace("÷", "/")
            .replace(Regex("""\s+"""), " ")

        // 0. Broad logic/riddle menu
        if (Regex("""^(logic questions|logical questions|riddles|brain teasers|out of box questions|puzzle list)$""").matches(q.trimEnd('?', '!', '.'))) {
            val sample = riddles.take(12).joinToString("\n") { "• ${it.question}" }
            return BotReply(
                title = "Out-of-the-Box Logic & Riddles (${riddles.size}+)",
                body = "I also solve live logic queries like 'if a=b then b=?', 'if a=b and b=c then a=?', 'if a=5 and b=a+3 then b=?', sequences like '2, 4, 8, 16, ?', clock angles, and compass turns!",
                detailBox = sample,
                badge = "Logic",
            )
        }

        // 1. Live equality symmetry & transitivity:
        //    "if a=b then b=?" / "if a = b, b = ?" / "if a=b and b=c then a=?"
        solveEqualityLogic(q)?.let { return it }

        // 2. Live substitution: "if a=5 and b=a+3 then b=?" / "if x=4 then 2x+1=?"
        solveSubstitution(q)?.let { return it }

        // 3. Live comparison transitivity: "if ram is taller than hari and hari is taller than shyam"
        solveComparisonChain(q)?.let { return it }

        // 4. Syllogisms: "if all dogs are animals and max is a dog"
        solveSyllogism(q)?.let { return it }

        // 5. Number & alphabet sequence prediction
        solveSequence(raw)?.let { return it }

        // 6. Clock hand angle: "angle between clock hands at 3:30"
        solveClockAngle(q)?.let { return it }

        // 7. Compass direction turns: "facing north turn right then left"
        solveDirectionTurn(q)?.let { return it }

        // 8. Curated lateral-thinking riddles
        for (r in riddles) {
            if (r.triggers.any { q.contains(it) }) {
                return BotReply(
                    title = "Logic Answer: ${r.answer}",
                    body = r.question,
                    detailBox = "Reasoning:\n${r.explanation}",
                    badge = "Logic",
                )
            }
        }

        return null
    }

    private fun solveEqualityLogic(q: String): BotReply? {
        // Transitivity: "if a=b and b=c then a=?" (or c=?)
        val trans = Regex("""(?:if|given|suppose)\s+([a-z0-9_]+)\s*=\s*([a-z0-9_]+)\s*(?:,|and|&)\s*([a-z0-9_]+)\s*=\s*([a-z0-9_]+)\s*(?:,|then|what is|find)\s*([a-z0-9_]+)\s*(?:=\s*\?|\?)?""").find(q)
        if (trans != null) {
            val (l1, r1, l2, r2, target) = trans.destructured
            val adj = mutableMapOf<String, MutableSet<String>>()
            fun link(x: String, y: String) {
                adj.getOrPut(x) { mutableSetOf() }.add(y)
                adj.getOrPut(y) { mutableSetOf() }.add(x)
            }
            link(l1, r1)
            link(l2, r2)
            // BFS from target
            val visited = mutableSetOf(target)
            val parent = mutableMapOf<String, String>()
            val queue = ArrayDeque<String>()
            queue.add(target)
            while (queue.isNotEmpty()) {
                val cur = queue.removeFirst()
                for (nxt in adj[cur].orEmpty()) {
                    if (visited.add(nxt)) {
                        parent[nxt] = cur
                        queue.add(nxt)
                    }
                }
            }
            val eqs = visited.filter { it != target }
            if (eqs.isNotEmpty()) {
                val rhs = eqs.joinToString(" = ")
                val isReflexiveOnly = eqs.size == 1 && eqs[0] == target
                if (!isReflexiveOnly) {
                    val answer = "$target = $rhs"
                    return BotReply(
                        title = "Logic Deduction: $answer",
                        body = "By the Transitive & Symmetric Properties of equality, $target equals $rhs.",
                        detailBox = "Given:\n1. $l1 = $r1\n2. $l2 = $r2\n\nChain:\n$answer\n\nRule: If A = B and B = C, then A = C (and C = A).",
                        badge = "Logic",
                    )
                }
            }
        }

        // Symmetry: "if a=b then b=?" (also "if a equals b then b = what")
        val sym = Regex("""(?:if|given|suppose)\s+([a-z0-9_+*/()-]+)\s*(?:=|equals|is equal to)\s*([a-z0-9_+*/()-]+)\s*(?:,|then|so)\s*(?:what is\s+)?([a-z0-9_+*/()-]+)\s*(?:=\s*\?|=\s*what|equals\s*what|\?|$)""").find(q)
        if (sym != null) {
            val lhs = sym.groupValues[1].trim()
            val rhs = sym.groupValues[2].trim()
            val ask = sym.groupValues[3].trim()
            // Avoid stealing numeric algebra like "if x=2 then x+3=?"
            if (ask == rhs) {
                return BotReply(
                    title = "Logic Answer: $rhs = $lhs",
                    body = "Because equality works both ways (Symmetric Property), if $lhs = $rhs, then $rhs = $lhs!",
                    detailBox = "Rule: Symmetric Property of Equality\nIf A = B, then B = A.\n\nApplied:\n$lhs = $rhs  ⇒  $rhs = $lhs\n\n(Bonus: In programming, '=' assigns a value rather than equating — in math & logic, it's symmetric.)",
                    badge = "Logic",
                )
            }
            if (ask == lhs) {
                return BotReply(
                    title = "Logic Answer: $lhs = $rhs",
                    body = "You already defined $lhs = $rhs!",
                    detailBox = "Given: $lhs = $rhs\nTherefore: $lhs = $rhs.",
                    badge = "Logic",
                )
            }
        }
        return null
    }

    private fun solveSubstitution(q: String): BotReply? {
        // Pattern: "if a=5 and b=a+3 then b=?" or "if x=4 then 2x+3=?"
        val assigns = Regex("""([a-z])\s*=\s*(-?\d+(?:\.\d+)?|[a-z0-9.+\-*/()]+)""").findAll(q).toList()
        if (!q.startsWith("if ") && !q.startsWith("given ") && !q.startsWith("suppose ")) return null
        val thenIdx = q.indexOf("then")
        if (thenIdx < 0) return null

        val givenPart = q.substring(0, thenIdx)
        val askPart = q.substring(thenIdx + 4).trim().trimEnd('?', '.', ' ')
            .replace(Regex("""^what is\s+"""), "")
            .replace(Regex("""=\s*\??$"""), "")
            .trim()
        if (askPart.isEmpty() || assigns.isEmpty()) return null

        val vars = mutableMapOf<String, Double>()
        val steps = mutableListOf<String>()

        // Multi-pass resolution so b=a+3 resolves after a=5
        val givenAssigns = Regex("""([a-z])\s*=\s*(-?\d+(?:\.\d+)?|[a-z0-9.+\-*/() ]+?)(?=\s*(?:,|and|&|$))""").findAll(givenPart).toList()
        repeat(3) {
            for (m in givenAssigns) {
                val name = m.groupValues[1]
                if (name in vars) continue
                val expr = m.groupValues[2].trim()
                val substituted = substituteVars(expr, vars)
                val value = SmartMathEngine.evalExpression(substituted)
                if (value != null) {
                    vars[name] = value
                    steps.add("$name = $expr → ${SmartMathEngine.formatNum(value)}")
                }
            }
        }
        if (vars.isEmpty()) return null

        val targetExpr = substituteVars(askPart, vars)
        if (Regex("""[a-z]""").containsMatchIn(targetExpr)) return null
        val result = SmartMathEngine.evalExpression(targetExpr) ?: return null
        val resFmt = SmartMathEngine.formatNum(result)
        return BotReply(
            title = "Logic Result: $askPart = $resFmt",
            body = "By substitution, $askPart evaluates to $resFmt.",
            detailBox = "Steps:\n${steps.joinToString("\n") { "• $it" }}\n• Evaluate $askPart → $targetExpr = $resFmt",
            badge = "Logic",
        )
    }

    private fun substituteVars(expr: String, vars: Map<String, Double>): String {
        var s = expr.replace(" ", "")
        // Insert explicit * between digit and variable: "2x" -> "2*x"
        s = s.replace(Regex("""(\d)([a-z])"""), "$1*$2")
        for ((k, v) in vars) {
            val vStr = if (v < 0) "($v)" else SmartMathEngine.formatNum(v)
            s = s.replace(Regex("""\b${Regex.escape(k)}\b"""), vStr)
        }
        return s
    }

    private fun solveComparisonChain(q: String): BotReply? {
        val adjPatterns = listOf(
            "taller" to "tallest",
            "shorter" to "shortest",
            "older" to "oldest",
            "younger" to "youngest",
            "faster" to "fastest",
            "slower" to "slowest",
            "bigger" to "biggest",
            "larger" to "largest",
            "smaller" to "smallest",
            "heavier" to "heaviest",
            "lighter" to "lightest",
            "greater" to "greatest",
        )
        for ((comp, sup) in adjPatterns) {
            if (!q.contains("$comp than")) continue
            val matches = Regex("""([a-z0-9]+)\s+(?:is\s+)?$comp\s+than\s+([a-z0-9]+)""").findAll(q).toList()
            if (matches.size >= 2) {
                val edges = matches.map { it.groupValues[1] to it.groupValues[2] }
                val allNodes = edges.flatMap { listOf(it.first, it.second) }.distinct()
                val losers = edges.map { it.second }.toSet()
                val winners = edges.map { it.first }.toSet()
                val top = allNodes.firstOrNull { it !in losers }
                val bottom = allNodes.firstOrNull { it !in winners }
                if (top != null && bottom != null) {
                    val ordered = topoOrder(allNodes, edges)
                    val chainText = ordered.joinToString(" > ") { cap(it) }
                    return BotReply(
                        title = "${cap(sup)}: ${cap(top)}",
                        body = "Ranking from $sup to opposite: $chainText. Therefore ${cap(top)} is the $sup and ${cap(bottom)} is at the other end.",
                        detailBox = "Given:\n${edges.joinToString("\n") { "• ${cap(it.first)} is $comp than ${cap(it.second)}" }}\n\nDeduced order:\n$chainText",
                        badge = "Logic",
                    )
                }
            }
        }
        return null
    }

    private fun topoOrder(nodes: List<String>, edges: List<Pair<String, String>>): List<String> {
        val result = mutableListOf<String>()
        val rem = nodes.toMutableList()
        val remEdges = edges.toMutableList()
        while (rem.isNotEmpty()) {
            val losers = remEdges.map { it.second }.toSet()
            val pick = rem.firstOrNull { it !in losers } ?: rem.first()
            result.add(pick)
            rem.remove(pick)
            remEdges.removeAll { it.first == pick }
        }
        return result
    }

    private fun solveSyllogism(q: String): BotReply? {
        // "if all dogs are animals and max is a dog"
        val m = Regex("""all\s+([a-z]+)\s+are\s+([a-z]+)\s*(?:,|and)\s+([a-z]+)\s+is\s+(?:a|an)\s+([a-z]+)""").find(q)
            ?: return null
        val (group, superGroup, subject, subjGroup) = m.destructured
        val singular = group.removeSuffix("s")
        val subjSingular = subjGroup.removeSuffix("s")
        if (singular == subjSingular || group == subjGroup) {
            return BotReply(
                title = "Yes: ${cap(subject)} is a ${cap(superGroup.removeSuffix("s"))}!",
                body = "By deductive syllogism (Modus Ponens): every member of '$group' belongs to '$superGroup'.",
                detailBox = "Premise 1: All $group are $superGroup.\nPremise 2: ${cap(subject)} is a $subjGroup.\nConclusion: Therefore, ${cap(subject)} must be in $superGroup.",
                badge = "Logic",
            )
        }
        return null
    }

    private fun solveSequence(raw: String): BotReply? {
        val q = raw.lowercase(Locale.US)
        val hasPrompt = q.contains("next") || q.contains("sequence") || q.contains("pattern") || q.contains("?")
        if (!hasPrompt) return null

        // Alphabet sequence: "A, C, E, G, ?"
        val lettersMatch = Regex("""([A-Za-z](?:\s*,\s*[A-Za-z]){2,})""").find(raw)
        if (lettersMatch != null) {
            val chars = lettersMatch.groupValues[1].split(",").map { it.trim().uppercase(Locale.US).first() }
            if (chars.all { it in 'A'..'Z' }) {
                val diffs = chars.zipWithNext { a, b -> b - a }
                if (diffs.distinct().size == 1) {
                    val step = diffs.first()
                    val nextChar = 'A' + ((chars.last() - 'A' + step + 26) % 26)
                    return BotReply(
                        title = "Next Letter: $nextChar",
                        body = "Each letter shifts by ${if (step >= 0) "+$step" else "$step"} positions in the alphabet.",
                        detailBox = "Pattern: ${chars.joinToString(", ")}, [$nextChar]\nPositions: ${chars.joinToString(", ") { (it - 'A' + 1).toString() }} → step $step",
                        badge = "Pattern",
                    )
                }
            }
        }

        // Numeric sequence: "2, 4, 6, 8, ?"
        val numMatch = Regex("""(-?\d+(?:\.\d+)?(?:\s*,\s*-?\d+(?:\.\d+)?){2,})""").find(raw) ?: return null
        val nums = numMatch.groupValues[1].split(",").mapNotNull { it.trim().toDoubleOrNull() }
        if (nums.size < 3) return null

        val diffs = nums.zipWithNext { a, b -> b - a }
        if (diffs.distinct().size == 1) {
            val d = diffs.first()
            val next = nums.last() + d
            val f = SmartMathEngine.formatNum(next)
            return BotReply(
                title = "Next Number: $f",
                body = "Arithmetic sequence: constant difference of ${SmartMathEngine.formatNum(d)}.",
                detailBox = "Sequence: ${nums.joinToString(", ") { SmartMathEngine.formatNum(it) }}, [$f]\nStep: +(${SmartMathEngine.formatNum(d)}) each time.",
                badge = "Pattern",
            )
        }
        if (nums.all { it != 0.0 }) {
            val ratios = nums.zipWithNext { a, b -> b / a }
            if (ratios.all { abs(it - ratios.first()) < 1e-6 }) {
                val r = ratios.first()
                val next = nums.last() * r
                val f = SmartMathEngine.formatNum(next)
                return BotReply(
                    title = "Next Number: $f",
                    body = "Geometric sequence: multiply by ${SmartMathEngine.formatNum(r)} each step.",
                    detailBox = "Sequence: ${nums.joinToString(", ") { SmartMathEngine.formatNum(it) }}, [$f]\nRatio: ×${SmartMathEngine.formatNum(r)}",
                    badge = "Pattern",
                )
            }
        }
        // Fibonacci-like: a[i] = a[i-1] + a[i-2]
        if (nums.size >= 4 && (2 until nums.size).all { abs(nums[it] - (nums[it - 1] + nums[it - 2])) < 1e-6 }) {
            val next = nums[nums.lastIndex] + nums[nums.lastIndex - 1]
            val f = SmartMathEngine.formatNum(next)
            return BotReply(
                title = "Next Number: $f",
                body = "Fibonacci-style sequence: each term is the sum of the previous two terms.",
                detailBox = "Calculation: ${SmartMathEngine.formatNum(nums[nums.lastIndex - 1])} + ${SmartMathEngine.formatNum(nums.lastIndex.let { nums[it] })} = $f",
                badge = "Pattern",
            )
        }
        // Second differences constant (squares, triangular, quadratic)
        if (diffs.size >= 3) {
            val secondDiffs = diffs.zipWithNext { a, b -> b - a }
            if (secondDiffs.distinct().size == 1) {
                val nextDiff = diffs.last() + secondDiffs.first()
                val next = nums.last() + nextDiff
                val f = SmartMathEngine.formatNum(next)
                return BotReply(
                    title = "Next Number: $f",
                    body = "Quadratic sequence: differences grow by ${SmartMathEngine.formatNum(secondDiffs.first())} each step.",
                    detailBox = "1st differences: ${diffs.joinToString(", ") { SmartMathEngine.formatNum(it) }}\nNext difference: ${SmartMathEngine.formatNum(nextDiff)}\nNext term: ${SmartMathEngine.formatNum(nums.last())} + ${SmartMathEngine.formatNum(nextDiff)} = $f",
                    badge = "Pattern",
                )
            }
        }
        return null
    }

    private fun solveClockAngle(q: String): BotReply? {
        if (!q.contains("clock") || !q.contains("angle")) return null
        val m = Regex("""(\d{1,2})\s*:\s*(\d{2})""").find(q) ?: return null
        val h = m.groupValues[1].toIntOrNull() ?: return null
        val min = m.groupValues[2].toIntOrNull() ?: return null
        if (h !in 0..23 || min !in 0..59) return null
        val h12 = h % 12
        val hourAngle = 30.0 * h12 + 0.5 * min
        val minAngle = 6.0 * min
        var diff = abs(hourAngle - minAngle)
        if (diff > 180.0) diff = 360.0 - diff
        return BotReply(
            title = "Clock Angle at $h:${min.toString().padStart(2, '0')} = ${SmartMathEngine.formatNum(diff)}°",
            body = "The smaller angle between the hour and minute hands is ${SmartMathEngine.formatNum(diff)}°.",
            detailBox = "Formula: |30H − 5.5M|\n• Hour hand = 30 × $h12 + 0.5 × $min = ${SmartMathEngine.formatNum(hourAngle)}°\n• Minute hand = 6 × $min = ${SmartMathEngine.formatNum(minAngle)}°\n• Difference = ${SmartMathEngine.formatNum(diff)}° (reflex: ${SmartMathEngine.formatNum(360 - diff)}°)",
            badge = "Logic",
        )
    }

    private fun solveDirectionTurn(q: String): BotReply? {
        if (!Regex("""\b(facing|walk|walks|turn right|turn left)\b""").containsMatchIn(q)) return null
        val dirs = listOf("North", "East", "South", "West")
        var idx = when {
            q.contains("north") -> 0
            q.contains("east") -> 1
            q.contains("south") -> 2
            q.contains("west") -> 3
            else -> return null
        }
        val turns = Regex("""\b(right|left|around|back)\b""").findAll(q).map { it.groupValues[1] }.toList()
        if (turns.isEmpty()) return null
        val start = dirs[idx]
        val trace = mutableListOf("Start: $start")
        for (t in turns) {
            idx = when (t) {
                "right" -> (idx + 1) % 4
                "left" -> (idx + 3) % 4
                else -> (idx + 2) % 4
            }
            trace.add("Turn $t → ${dirs[idx]}")
        }
        return BotReply(
            title = "Now Facing: ${dirs[idx]}",
            body = "Starting from $start and following ${turns.size} turn(s), you end up facing ${dirs[idx]}.",
            detailBox = trace.joinToString("\n"),
            badge = "Logic",
        )
    }

    private fun cap(s: String): String = s.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.US) else it.toString() }
}
