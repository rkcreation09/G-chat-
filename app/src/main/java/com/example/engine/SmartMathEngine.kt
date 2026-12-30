package com.example.engine

import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cbrt
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.ln
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

object SmartMathEngine {
    fun formatNum(n: Double): String {
        if (!n.isFinite()) return "Undefined"
        if (abs(n) < 1e-12) return "0"
        if (abs(n - floor(n + 1e-12)) < 1e-12 && abs(n) < 1e15) {
            return Math.round(n).toString()
        }
        return String.format(Locale.US, "%.10g", n).let { s ->
            if (s.contains('.') && !s.contains('e') && !s.contains('E')) {
                s.trimEnd('0').trimEnd('.')
            } else {
                s
            }
        }
    }

    /**
     * Normalizes Unicode math operators, superscripts, and natural English/Nepali words
     * BEFORE operator detection so inputs like "6×6", "12÷4", "5²", or "6 x 6" always work.
     */
    fun normalizeMathSymbols(raw: String): String {
        return raw
            .replace("×", "*")
            .replace("✕", "*")
            .replace("✖", "*")
            .replace("·", "*")
            .replace("⋅", "*")
            .replace("÷", "/")
            .replace("⁄", "/")
            .replace("−", "-")
            .replace("–", "-")
            .replace("—", "-")
            .replace("π", "pi")
            .replace("⁰", "^0")
            .replace("¹", "^1")
            .replace("²", "^2")
            .replace("³", "^3")
            .replace("⁴", "^4")
            .replace("⁵", "^5")
            .replace("⁶", "^6")
            .replace("⁷", "^7")
            .replace("⁸", "^8")
            .replace("⁹", "^9")
            .replace(Regex("""√\s*\(([^)]+)\)"""), "sqrt($1)")
            .replace(Regex("""√\s*(\d+(?:\.\d+)?)"""), "sqrt($1)")
            .replace(Regex("""∛\s*\(([^)]+)\)"""), "cbrt($1)")
            .replace(Regex("""∛\s*(\d+(?:\.\d+)?)"""), "cbrt($1)")
    }

    fun trySolve(raw: String): BotReply? {
        val orig = raw.trim()
        val preNormalized = normalizeMathSymbols(orig)
        val q = preNormalized.lowercase(Locale.US)

        solveStatistics(q)?.let { return it }
        solveUnitConversion(q)?.let { return it }
        solveCombinatorics(q)?.let { return it }
        solveNumberTheory(q)?.let { return it }
        solveRatio(q)?.let { return it }
        solvePercentage(q)?.let { return it }
        solveRoots(q)?.let { return it }
        solveSumNatural(q)?.let { return it }

        // Do not hijack equations (handled by AlgebraEngine)
        if (q.contains("=") && Regex("""[a-z]""").containsMatchIn(q.replace("sqrt", "").replace("cbrt", "").replace("sin", "").replace("cos", "").replace("tan", "").replace("log", "").replace("ln", "").replace("abs", "").replace("pi", ""))) {
            return null
        }

        // Convert natural math phrasing (English + Nepali/Hinglish)
        var expr = q
            .replace(Regex("""^(what is|what's|whats|calculate|calc|solve|compute|evaluate|find|answer|value of)\s+"""), "")
            .replace(Regex("""[?=]+$"""), "")
            .replace(Regex("""square root of\s*(-?\d+(?:\.\d+)?)"""), "sqrt($1)")
            .replace(Regex("""cube root of\s*(-?\d+(?:\.\d+)?)"""), "cbrt($1)")
            .replace(Regex("""square of\s*(-?\d+(?:\.\d+)?)"""), "($1^2)")
            .replace(Regex("""cube of\s*(-?\d+(?:\.\d+)?)"""), "($1^3)")
            .replace(Regex("""\b(plus|add|jod|jodne)\b"""), "+")
            .replace(Regex("""\b(minus|subtract|ghatau|ghatane)\b"""), "-")
            .replace(Regex("""\b(times|multiplied by|multiply|guna|into)\b"""), "*")
            .replace(Regex("""\b(divided by|divide by|divide|over|bhag)\b"""), "/")
            .replace(Regex("""\b(to the power of|power|pow)\b"""), "^")
            // Allow "sin 30", "cos 60", "log 100", "sqrt 16" without parentheses
            .replace(Regex("""\b(sqrt|cbrt|sin|cos|tan|log|ln|abs)\s+(-?\d+(?:\.\d+)?)"""), "$1($2)")
            // Convert "6x6" or "6 x 6" or "12 X 3" to multiplication
            .replace(Regex("""(\d+(?:\.\d+)?)\s*x\s*(\d+(?:\.\d+)?)"""), "$1*$2")
            // Handle "100 + 20%" and "100 - 15%"
            .replace(Regex("""(\d+(?:\.\d+)?)\s*([+\-])\s*(\d+(?:\.\d+)?)\s*%""")) { m ->
                val base = m.groupValues[1]
                val op = m.groupValues[2]
                val pct = m.groupValues[3]
                "$base$op($base*$pct/100)"
            }
            // Trailing percentage like "25%" -> "(25/100)"
            .replace(Regex("""(\d+(?:\.\d+)?)\s*%(?!\s*\d)"""), "($1/100)")
            // Handle inline factorial like "5!" inside expressions
            .replace(Regex("""(\d+)!""")) { m ->
                val n = m.groupValues[1].toIntOrNull()
                if (n != null && n in 0..20) factorial(n).toString() else m.value
            }

        // Convert plain spaces between operators cleanly for detection
        val compact = expr.replace(Regex("""\s+"""), "")
        if (compact.isEmpty()) return null
        if (!Regex("""[0-9]|pi|sqrt|cbrt|sin|cos|tan|log|ln""").containsMatchIn(compact)) return null
        if (!Regex("""[+\-*/^%()]|sqrt|cbrt|sin|cos|tan|log|ln""").containsMatchIn(compact)) return null

        // Only evaluate pure math expressions (reject natural sentences containing stray letters)
        val sanitized = insertImplicitMultiply(compact)
        if (!Regex("""^[0-9+\-*/^().,%a-z]+$""").matches(sanitized)) return null

        val trace = mutableListOf<String>()
        val result = evalWithSteps(sanitized, trace) ?: return null
        val formattedResult = formatNum(result)
        val prettyExpr = compact
            .replace("*", " × ")
            .replace("/", " ÷ ")
            .replace(Regex("""\s+"""), " ")
            .trim()

        val stepsText = buildString {
            append("Expression: ").append(prettyExpr)
            val distinctSteps = trace.distinct().take(10)
            if (distinctSteps.isNotEmpty()) {
                append("\n\nStep-by-step:")
                distinctSteps.forEachIndexed { idx, step ->
                    append("\n").append(idx + 1).append(". ").append(step)
                }
            }
            append("\n\nAnswer = ").append(formattedResult)
        }

        return BotReply(
            title = "Result: $formattedResult",
            body = "$prettyExpr = $formattedResult",
            detailBox = stepsText,
            badge = "Calculator",
        )
    }

    private fun insertImplicitMultiply(s: String): String {
        return s
            .replace(Regex("""(\d|\))(?=\(|sqrt|cbrt|sin|cos|tan|log|ln|abs|pi\b)"""), "$1*")
            .replace(Regex("""(pi|\))(?=\d)"""), "$1*")
    }

    fun evalExpression(raw: String): Double? {
        val norm = normalizeMathSymbols(raw)
            .replace(Regex("""\s+"""), "")
            .lowercase(Locale.US)
            .let(::insertImplicitMultiply)
        if (norm.isEmpty() || !Regex("""^[0-9+\-*/^().,%a-z]+$""").matches(norm)) return null
        return evalWithSteps(norm, null)
    }

    private fun evalWithSteps(s: String, steps: MutableList<String>?): Double? {
        val parser = ExprParser(s, steps)
        return runCatching {
            val res = parser.parseExpr()
            if (parser.isAtEnd() && res.isFinite()) res else null
        }.getOrNull()
    }

    private fun solvePercentage(q: String): BotReply? {
        // "15% of 200"
        Regex("""(-?\d+(?:\.\d+)?)\s*%\s*of\s*(-?\d+(?:\.\d+)?)""").find(q)?.let { m ->
            val p = m.groupValues[1].toDoubleOrNull() ?: return null
            val total = m.groupValues[2].toDoubleOrNull() ?: return null
            val res = (p / 100.0) * total
            return BotReply(
                title = "Percentage: ${formatNum(res)}",
                body = "${formatNum(p)}% of ${formatNum(total)} = ${formatNum(res)}",
                detailBox = "Formula: (P / 100) × Total\n" +
                    "1. P / 100 = ${formatNum(p)} / 100 = ${formatNum(p / 100.0)}\n" +
                    "2. ${formatNum(p / 100.0)} × ${formatNum(total)} = ${formatNum(res)}",
                badge = "Percentage",
            )
        }
        // "what percent of 200 is 50" or "50 is what percent of 200"
        Regex("""(\d+(?:\.\d+)?)\s*(?:is\s+what\s+percent|out\s+of|/\s*)\s*(?:of\s+)?(\d+(?:\.\d+)?)\s*(?:percent|%)?""").find(q)?.let { m ->
            if (!q.contains("percent") && !q.contains("%")) return@let
            val part = m.groupValues[1].toDoubleOrNull() ?: return null
            val whole = m.groupValues[2].toDoubleOrNull() ?: return null
            if (whole == 0.0) return null
            val pct = (part / whole) * 100.0
            return BotReply(
                title = "Percentage: ${formatNum(pct)}%",
                body = "${formatNum(part)} is ${formatNum(pct)}% of ${formatNum(whole)}",
                detailBox = "Formula: (Part / Whole) × 100\n" +
                    "1. ${formatNum(part)} / ${formatNum(whole)} = ${formatNum(part / whole)}\n" +
                    "2. × 100 = ${formatNum(pct)}%",
                badge = "Percentage",
            )
        }
        return null
    }

    private fun solveRoots(q: String): BotReply? {
        val cube = Regex("""(?:cube root of|cbrt)\s*(-?\d+(?:\.\d+)?)""").find(q)
            ?: Regex("""(-?\d+(?:\.\d+)?)\s*(?:cube root|cbrt)""").find(q)
        if (cube != null && !Regex("""[+\-*/^]""").containsMatchIn(q.replace(cube.value, ""))) {
            val n = cube.groupValues[1].toDoubleOrNull() ?: return null
            val res = cbrt(n)
            return BotReply(
                title = "Cube Root: ${formatNum(res)}",
                body = "∛${formatNum(n)} = ${formatNum(res)}",
                detailBox = "Formula: ∛n = n^(1/3)\n" +
                    "1. Find x such that x³ = ${formatNum(n)}\n" +
                    "2. x = ${formatNum(res)}\n" +
                    "Check: (${formatNum(res)})³ ≈ ${formatNum(res * res * res)}",
                badge = "Math",
            )
        }

        val sq = Regex("""(?:square root of|root of|under root|sqrt)\s*(-?\d+(?:\.\d+)?)""").find(q)
            ?: Regex("""(-?\d+(?:\.\d+)?)\s*(?:square root|root|sqrt|ko root)""").find(q)
        if (sq != null && !Regex("""[+\-*/^]""").containsMatchIn(q.replace(sq.value, ""))) {
            val n = sq.groupValues[1].toDoubleOrNull() ?: return null
            if (n < 0) {
                val imag = sqrt(-n)
                return BotReply(
                    title = "Imaginary Result",
                    body = "√(${formatNum(n)}) = ${formatNum(imag)}i",
                    detailBox = "Rule: √(−n) = i × √n\n1. √(${formatNum(-n)}) = ${formatNum(imag)}\n2. Multiply by i → ${formatNum(imag)}i",
                    badge = "Math",
                )
            }
            val res = sqrt(n)
            return BotReply(
                title = "Square Root: ${formatNum(res)}",
                body = "√${formatNum(n)} = ${formatNum(res)}",
                detailBox = "Formula: √n = n^(1/2)\n" +
                    "1. Find x ≥ 0 such that x² = ${formatNum(n)}\n" +
                    "2. x = ${formatNum(res)}\n" +
                    "Check: (${formatNum(res)})² ≈ ${formatNum(res * res)}",
                badge = "Math",
            )
        }
        return null
    }

    private fun solveSumNatural(q: String): BotReply? {
        val m = Regex("""sum\s+(?:of\s+)?(?:first\s+)?(\d+)\s+natural""").find(q)
            ?: Regex("""sum\s+1\s+to\s+(\d+)""").find(q)
            ?: return null
        val n = m.groupValues[1].toLongOrNull() ?: return null
        val sum = n * (n + 1) / 2
        return BotReply(
            title = "Sum 1 to $n = $sum",
            body = "1 + 2 + … + $n = $sum",
            detailBox = "Formula: S = n(n + 1) / 2\n1. $n × ($n + 1) / 2 = $n × ${n + 1} / 2\n2. ${n * (n + 1)} / 2 = $sum",
            badge = "Series",
        )
    }

    private fun solveRatio(q: String): BotReply? {
        val m = Regex("""(?:ratio|divide)\s+(\d+(?:\.\d+)?)\s*:\s*(\d+(?:\.\d+)?)\s+(?:total|of|sum)\s*=?\s*(\d+(?:\.\d+)?)""").find(q)
            ?: return null
        val a = m.groupValues[1].toDoubleOrNull() ?: return null
        val b = m.groupValues[2].toDoubleOrNull() ?: return null
        val total = m.groupValues[3].toDoubleOrNull() ?: return null
        val parts = a + b
        if (parts == 0.0) return null
        val partA = total * (a / parts)
        val partB = total * (b / parts)
        return BotReply(
            title = "Ratio Split",
            body = "${formatNum(partA)} : ${formatNum(partB)}",
            detailBox = "1. Sum of ratio parts = ${formatNum(a)} + ${formatNum(b)} = ${formatNum(parts)}\n" +
                "2. One part = ${formatNum(total)} / ${formatNum(parts)} = ${formatNum(total / parts)}\n" +
                "3. First share = ${formatNum(a)} × ${formatNum(total / parts)} = ${formatNum(partA)}\n" +
                "4. Second share = ${formatNum(b)} × ${formatNum(total / parts)} = ${formatNum(partB)}",
            badge = "Ratio",
        )
    }

    private fun solveStatistics(q: String): BotReply? {
        if (!Regex("""\b(mean|average|avg|median|mode|range)\b""").containsMatchIn(q)) return null
        val nums = Regex("""-?\d+(?:\.\d+)?""").findAll(q).mapNotNull { it.value.toDoubleOrNull() }.toList()
        if (nums.size < 2) return null

        val sorted = nums.sorted()
        val sum = nums.sum()
        val mean = sum / nums.size
        val median = if (sorted.size % 2 == 1) {
            sorted[sorted.size / 2]
        } else {
            (sorted[sorted.size / 2 - 1] + sorted[sorted.size / 2]) / 2.0
        }
        val freq = nums.groupingBy { it }.eachCount()
        val maxFreq = freq.values.maxOrNull() ?: 1
        val modes = if (maxFreq > 1) freq.filterValues { it == maxFreq }.keys.sorted().joinToString(", ") { formatNum(it) } else "None (all unique)"
        val range = sorted.last() - sorted.first()

        return BotReply(
            title = "Mean = ${formatNum(mean)}",
            body = "Mean: ${formatNum(mean)} • Median: ${formatNum(median)} • Range: ${formatNum(range)}",
            detailBox = "Data (sorted): ${sorted.joinToString(", ") { formatNum(it) }}\n" +
                "Count (n): ${nums.size}\n" +
                "1. Sum = ${nums.joinToString(" + ") { formatNum(it) }} = ${formatNum(sum)}\n" +
                "2. Mean = ${formatNum(sum)} / ${nums.size} = ${formatNum(mean)}\n" +
                "3. Median = ${formatNum(median)}\n" +
                "4. Mode = $modes\n" +
                "5. Range = ${formatNum(sorted.last())} − ${formatNum(sorted.first())} = ${formatNum(range)}",
            badge = "Statistics",
        )
    }

    private fun solveCombinatorics(q: String): BotReply? {
        val npr = Regex("""(\d+)\s*p\s*(\d+)""").find(q)
        if (npr != null && (q.trim() == npr.value.trim() || q.contains("npr") || q.contains("permut"))) {
            val n = npr.groupValues[1].toIntOrNull() ?: return null
            val r = npr.groupValues[2].toIntOrNull() ?: return null
            if (n > 20 || r > n || r < 0) return null
            val res = factorial(n) / factorial(n - r)
            return BotReply(
                title = "Permutation: ${n}P$r = $res",
                body = "${n}P$r = $res",
                detailBox = "Formula: nPr = n! / (n − r)!\n1. $n! = ${factorial(n)}\n2. ($n − $r)! = ${n - r}! = ${factorial(n - r)}\n3. ${factorial(n)} / ${factorial(n - r)} = $res",
                badge = "Combinatorics",
            )
        }
        val ncr = Regex("""(\d+)\s*c\s*(\d+)""").find(q)
        if (ncr != null && (q.trim() == ncr.value.trim() || q.contains("ncr") || q.contains("combin"))) {
            val n = ncr.groupValues[1].toIntOrNull() ?: return null
            val r = ncr.groupValues[2].toIntOrNull() ?: return null
            if (n > 20 || r > n || r < 0) return null
            val res = factorial(n) / (factorial(r) * factorial(n - r))
            return BotReply(
                title = "Combination: ${n}C$r = $res",
                body = "${n}C$r = $res",
                detailBox = "Formula: nCr = n! / (r! × (n − r)!)\n1. $n! = ${factorial(n)}\n2. $r! × ${n - r}! = ${factorial(r)} × ${factorial(n - r)} = ${factorial(r) * factorial(n - r)}\n3. Result = $res",
                badge = "Combinatorics",
            )
        }
        return null
    }

    private fun solveNumberTheory(q: String): BotReply? {
        // Factorial
        val factMatch = Regex("""(?:factorial of|factorial)\s*(\d+)""").find(q)
            ?: Regex("""^(\d+)\s*!$""").find(q)
        if (factMatch != null) {
            val n = factMatch.groupValues[1].toIntOrNull() ?: return null
            if (n > 20) {
                return BotReply("Factorial", "$n! exceeds 64-bit integer range. Try n ≤ 20.", badge = "Math")
            }
            val res = factorial(n)
            val chain = if (n in 1..10) (n downTo 1).joinToString(" × ") else "$n × ${n - 1} × … × 1"
            return BotReply(
                title = "Factorial: $res",
                body = "$n! = $res",
                detailBox = "Formula: n! = n × (n − 1) × … × 1\nStep: $chain = $res",
                badge = "Math",
            )
        }

        // Prime check + Prime factorization
        val factorMatch = Regex("""(?:prime\s+factor(?:s|ization)?\s+(?:of\s+)?|factorize\s+)(\d+)""").find(q)
        if (factorMatch != null) {
            val n = factorMatch.groupValues[1].toLongOrNull() ?: return null
            if (n < 2L) return BotReply("Prime Factorization", "$n has no prime factorization.", badge = "Math")
            val factors = primeFactors(n)
            val grouped = factors.groupingBy { it }.eachCount()
                .entries.joinToString(" × ") { (p, c) -> if (c == 1) "$p" else "$p^$c" }
            return BotReply(
                title = "Prime Factors of $n",
                body = "$n = ${factors.joinToString(" × ")}",
                detailBox = "Exponential form: $grouped\nTotal prime factors: ${factors.size}",
                badge = "Number Theory",
            )
        }

        val primeMatch = Regex("""(?:is\s+)?(\d+)\s+(?:a\s+)?prime""").find(q)
        if (primeMatch != null) {
            val n = primeMatch.groupValues[1].toLongOrNull() ?: return null
            val prime = isPrime(n)
            val detail = if (!prime && n >= 2L) "Factorization: $n = ${primeFactors(n).joinToString(" × ")}" else "Positive divisors: 1 and $n."
            return BotReply(
                title = if (prime) "$n is Prime" else "$n is Not Prime",
                body = if (prime) "$n is a prime number." else if (n < 2L) "$n is neither prime nor composite." else "$n is a composite number.",
                detailBox = detail,
                badge = "Number Theory",
            )
        }

        // GCD / HCF with Euclidean algorithm steps
        val gcdMatch = Regex("""(?:gcd|hcf)\s*(?:of)?\s*(\d+)\s*[, ]\s*(?:and\s+)?(\d+)""").find(q)
        if (gcdMatch != null) {
            val a = gcdMatch.groupValues[1].toLongOrNull() ?: return null
            val b = gcdMatch.groupValues[2].toLongOrNull() ?: return null
            val steps = mutableListOf<String>()
            val g = gcdWithSteps(a, b, steps)
            return BotReply(
                title = "GCD / HCF = $g",
                body = "GCD($a, $b) = $g",
                detailBox = "Euclidean Algorithm:\n" + steps.joinToString("\n"),
                badge = "Number Theory",
            )
        }

        // LCM with steps
        val lcmMatch = Regex("""lcm\s*(?:of)?\s*(\d+)\s*[, ]\s*(?:and\s+)?(\d+)""").find(q)
        if (lcmMatch != null) {
            val a = lcmMatch.groupValues[1].toLongOrNull() ?: return null
            val b = lcmMatch.groupValues[2].toLongOrNull() ?: return null
            if (a == 0L || b == 0L) return null
            val g = gcdWithSteps(a, b, null)
            val l = (a / g) * b
            return BotReply(
                title = "LCM = $l",
                body = "LCM($a, $b) = $l",
                detailBox = "Formula: LCM(a, b) = (a × b) / GCD(a, b)\n1. GCD($a, $b) = $g\n2. ($a × $b) / $g = ${a * b} / $g = $l",
                badge = "Number Theory",
            )
        }
        return null
    }

    private fun factorial(n: Int): Long {
        var res = 1L
        for (i in 2..n) res *= i
        return res
    }

    private fun gcdWithSteps(a: Long, b: Long, steps: MutableList<String>?): Long {
        var x = abs(a)
        var y = abs(b)
        while (y != 0L) {
            val q = x / y
            val r = x % y
            steps?.add("$x = $y × $q + $r")
            x = y
            y = r
        }
        return x
    }

    private fun primeFactors(n: Long): List<Long> {
        var rem = n
        val out = mutableListOf<Long>()
        var d = 2L
        while (d * d <= rem) {
            while (rem % d == 0L) {
                out.add(d)
                rem /= d
            }
            d = if (d == 2L) 3L else d + 2L
        }
        if (rem > 1L) out.add(rem)
        return out
    }

    private fun isPrime(n: Long): Boolean {
        if (n < 2L) return false
        if (n == 2L || n == 3L) return true
        if (n % 2L == 0L || n % 3L == 0L) return false
        var i = 5L
        while (i * i <= n) {
            if (n % i == 0L || n % (i + 2L) == 0L) return false
            i += 6L
        }
        return true
    }

    private fun solveUnitConversion(q: String): BotReply? {
        val m = Regex(
            """(-?\d+(?:\.\d+)?)\s*(km|m|cm|mm|mi|ft|in|kg|g|lb|c|f|k|sec|s|min|hr|h|day|b|kb|mb|gb|tb)\s*(?:to|in|into)\s*(km|m|cm|mm|mi|ft|in|kg|g|lb|c|f|k|sec|s|min|hr|h|day|b|kb|mb|gb|tb)\b""",
        ).find(q) ?: return null

        val valNum = m.groupValues[1].toDoubleOrNull() ?: return null
        val from = m.groupValues[2]
        val to = m.groupValues[3]

        val len = mapOf("km" to 1000.0, "m" to 1.0, "cm" to 0.01, "mm" to 0.001, "mi" to 1609.344, "ft" to 0.3048, "in" to 0.0254)
        val wt = mapOf("kg" to 1.0, "g" to 0.001, "lb" to 0.45359237)
        val time = mapOf("s" to 1.0, "sec" to 1.0, "min" to 60.0, "h" to 3600.0, "hr" to 3600.0, "day" to 86400.0)
        val data = mapOf("b" to 1.0, "kb" to 1024.0, "mb" to 1024.0.pow(2), "gb" to 1024.0.pow(3), "tb" to 1024.0.pow(4))

        if (from in len && to in len) {
            val out = valNum * len.getValue(from) / len.getValue(to)
            val factor = len.getValue(from) / len.getValue(to)
            return BotReply("Unit Conversion", "${formatNum(valNum)} $from = ${formatNum(out)} $to", "Factor: 1 $from = ${formatNum(factor)} $to\nStep: ${formatNum(valNum)} × ${formatNum(factor)} = ${formatNum(out)} $to", "Unit")
        }
        if (from in wt && to in wt) {
            val out = valNum * wt.getValue(from) / wt.getValue(to)
            val factor = wt.getValue(from) / wt.getValue(to)
            return BotReply("Unit Conversion", "${formatNum(valNum)} $from = ${formatNum(out)} $to", "Factor: 1 $from = ${formatNum(factor)} $to", "Unit")
        }
        if (from in time && to in time) {
            val out = valNum * time.getValue(from) / time.getValue(to)
            return BotReply("Unit Conversion", "${formatNum(valNum)} $from = ${formatNum(out)} $to", badge = "Unit")
        }
        if (from in data && to in data) {
            val out = valNum * data.getValue(from) / data.getValue(to)
            return BotReply("Data Size Conversion", "${formatNum(valNum)} ${from.uppercase()} = ${formatNum(out)} ${to.uppercase()}", "Binary base: 1024\nStep: ${formatNum(valNum)} × ${formatNum(data.getValue(from) / data.getValue(to))} = ${formatNum(out)}", "Unit")
        }

        return when ("$from->$to") {
            "c->f" -> {
                val res = valNum * 9.0 / 5.0 + 32.0
                BotReply("Temperature", "${formatNum(valNum)}°C = ${formatNum(res)}°F", "Formula: F = (C × 9/5) + 32\n1. ${formatNum(valNum)} × 1.8 = ${formatNum(valNum * 1.8)}\n2. + 32 = ${formatNum(res)}°F", "Unit")
            }
            "f->c" -> {
                val res = (valNum - 32.0) * 5.0 / 9.0
                BotReply("Temperature", "${formatNum(valNum)}°F = ${formatNum(res)}°C", "Formula: C = (F − 32) × 5/9\n1. ${formatNum(valNum)} − 32 = ${formatNum(valNum - 32.0)}\n2. × 5/9 = ${formatNum(res)}°C", "Unit")
            }
            "c->k" -> {
                val res = valNum + 273.15
                BotReply("Temperature", "${formatNum(valNum)}°C = ${formatNum(res)} K", "Formula: K = C + 273.15", "Unit")
            }
            "k->c" -> {
                val res = valNum - 273.15
                BotReply("Temperature", "${formatNum(valNum)} K = ${formatNum(res)}°C", "Formula: C = K − 273.15", "Unit")
            }
            else -> null
        }
    }

    private class ExprParser(
        private val s: String,
        private val steps: MutableList<String>?,
    ) {
        private var i = 0

        fun isAtEnd(): Boolean = i == s.length
        private fun peek(): Char? = if (i < s.length) s[i] else null

        fun parseExpr(): Double {
            var v = parseTerm()
            while (i < s.length && (s[i] == '+' || s[i] == '-')) {
                val op = s[i++]
                val r = parseTerm()
                val out = if (op == '+') v + r else v - r
                val sym = if (op == '+') "+" else "−"
                steps?.add("${formatNum(v)} $sym ${formatNum(r)} = ${formatNum(out)}")
                v = out
            }
            return v
        }

        private fun parseTerm(): Double {
            var v = parsePower()
            while (i < s.length && (s[i] == '*' || s[i] == '/' || s[i] == '%')) {
                val op = s[i++]
                val r = parsePower()
                val out = when (op) {
                    '/' -> {
                        require(r != 0.0) { "div0" }
                        v / r
                    }
                    '%' -> {
                        require(r != 0.0) { "mod0" }
                        v % r
                    }
                    else -> v * r
                }
                val sym = when (op) {
                    '*' -> "×"
                    '/' -> "÷"
                    else -> "mod"
                }
                steps?.add("${formatNum(v)} $sym ${formatNum(r)} = ${formatNum(out)}")
                v = out
            }
            return v
        }

        private fun parsePower(): Double {
            var v = parseUnary()
            if (i < s.length && s[i] == '^') {
                i++
                val r = parsePower()
                val out = v.pow(r)
                steps?.add("${formatNum(v)}^${formatNum(r)} = ${formatNum(out)}")
                v = out
            }
            return v
        }

        private fun parseUnary(): Double {
            return when (peek()) {
                '+' -> {
                    i++
                    parseUnary()
                }
                '-' -> {
                    i++
                    -parseUnary()
                }
                else -> parsePrimary()
            }
        }

        private fun parsePrimary(): Double {
            if (peek() == '(') {
                i++
                val v = parseExpr()
                require(peek() == ')') { "paren" }
                i++
                return v
            }
            if (peek()?.isLetter() == true) {
                val start = i
                while (i < s.length && s[i].isLetter()) i++
                val name = s.substring(start, i)
                if (name == "pi") return PI
                if (name == "e") return Math.E
                require(peek() == '(') { "fn" }
                i++
                val arg = parseExpr()
                require(peek() == ')') { "paren" }
                i++
                val out = when (name) {
                    "sqrt" -> {
                        require(arg >= 0.0) { "neg" }
                        sqrt(arg)
                    }
                    "cbrt" -> cbrt(arg)
                    "sin" -> sin(Math.toRadians(arg))
                    "cos" -> cos(Math.toRadians(arg))
                    "tan" -> tan(Math.toRadians(arg))
                    "log" -> {
                        require(arg > 0.0) { "dom" }
                        log10(arg)
                    }
                    "ln" -> {
                        require(arg > 0.0) { "dom" }
                        ln(arg)
                    }
                    "abs" -> abs(arg)
                    else -> error("unknown")
                }
                steps?.add("$name(${formatNum(arg)}) = ${formatNum(out)}")
                return out
            }
            val start = i
            while (i < s.length && (s[i].isDigit() || s[i] == '.')) i++
            require(start < i) { "num" }
            return s.substring(start, i).toDouble()
        }
    }
}
