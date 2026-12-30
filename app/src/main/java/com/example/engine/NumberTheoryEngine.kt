package com.example.engine

import com.example.data.SeedKnowledge.SeedItem
import java.math.BigInteger
import java.util.Locale
import kotlin.math.sqrt

/**
 * Complete offline Number Theory & Number Knowledge engine:
 * - Instant analyzer for ANY integer (prime vs composite, even/odd, factors, prime factorization,
 *   perfect/abundant/deficient, square/cube/triangular/Fibonacci/Armstrong/palindrome,
 *   binary/octal/hex/Roman numeral, digit sum, Nepali digits)
 * - Dynamic lists for primes, composites, even, odd, squares, cubes, triangular, Fibonacci,
 *   twin primes, perfect numbers up to 10,000
 * - Multiplication table generator ("table of 17")
 * - Complete "types of numbers" & Roman numerals encyclopedia
 */
object NumberTheoryEngine {

    private val seedItems = listOf(
        SeedItem(
            "types of numbers",
            "Main Number Systems & Types:\n• Natural (N): 1, 2, 3, 4…\n• Whole (W): 0, 1, 2, 3…\n• Integers (Z): …, −2, −1, 0, 1, 2…\n• Rational (Q): fractions p/q (q ≠ 0), terminating/repeating decimals\n• Irrational: non-repeating decimals (π, √2, √3, e)\n• Real (R): Rational + Irrational\n• Imaginary / Complex (C): a + bi (i = √−1)\n• Prime: >1 with only 2 factors (1 and itself): 2, 3, 5, 7, 11…\n• Composite: >1 with more than 2 factors: 4, 6, 8, 9, 10, 12…\n• Note: 0 and 1 are NEITHER prime nor composite!\n• Even (divisible by 2) & Odd (not divisible by 2)\n• Perfect: equals sum of proper divisors (6, 28, 496, 8128)\n• Co-prime: two numbers with GCD = 1 (e.g., 8 & 15)\n• Fibonacci: 0, 1, 1, 2, 3, 5, 8, 13, 21…",
            "Numbers",
            "prime composite natural whole integer rational irrational real complex perfect",
        ),
        SeedItem(
            "prime numbers",
            "A prime number is a whole number greater than 1 that has exactly two factors: 1 and itself.\n• Only even prime: 2 (smallest prime!)\n• First 25 primes (1–100): 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97.\n• There are infinitely many primes (Euclid's theorem).\nTry: 'prime numbers 1 to 200' or 'is 97 prime'.",
            "Numbers",
            "primes list 1 to 100 math",
        ),
        SeedItem(
            "composite numbers",
            "A composite number is a whole number greater than 1 with MORE than two factors (it can be divided evenly by numbers besides 1 and itself).\n• Smallest composite: 4 (2 × 2)\n• Smallest odd composite: 9 (3 × 3)\n• From 1 to 100 there are 74 composite numbers, 25 prime numbers, and 1 (neither).\nTry: 'composite numbers 1 to 100' or 'is 51 composite'.",
            "Numbers",
            "components composite list 1 to 100 math",
        ),
        SeedItem(
            "roman numerals",
            "Roman Numeral Symbols:\nI = 1 | V = 5 | X = 10 | L = 50 | C = 100 | D = 500 | M = 1000\nSubtractive rules: IV = 4, IX = 9, XL = 40, XC = 90, CD = 400, CM = 900.\nExample: 2026 = MMXXVI. Ask 'analyze 2026' to convert any number (1–3999)!",
            "Numbers",
            "roman number converter math",
        ),
    )

    fun allSeedItems(): List<SeedItem> = seedItems

    fun trySolve(rawInput: String): BotReply? {
        val raw = rawInput.trim()
        val q = raw.lowercase(Locale.US)
            .replace("components numbers", "composite numbers")
            .replace("component numbers", "composite numbers")
            .replace("component number", "composite number")
            .replace("components number", "composite number")
            .replace(Regex("""\bcomposit\b"""), "composite")
            .trimEnd('?', '!', '.')

        // 1. Types of numbers / Roman numerals guide
        if (Regex("""\b(types of numbers|all numbers knowledge|number systems|kinds of numbers|numbers knowledge)\b""").containsMatchIn(q)) {
            val item = seedItems.first { it.q == "types of numbers" }
            return BotReply("Types of Numbers & Complete Guide", item.a, "Ask: 'prime numbers 1 to 100', 'composite numbers 1 to 100', 'is 97 prime', 'analyze 28', 'twin primes', 'perfect numbers', or 'table of 19'.", "Numbers")
        }
        if (Regex("""^roman numerals?$""").matches(q)) {
            val item = seedItems.first { it.q == "roman numerals" }
            return BotReply("Roman Numerals", item.a, "Try: 'analyze 2026' or 'roman of 99'", "Numbers")
        }

        // 2. Roman numeral of specific number
        Regex("""roman\s+(?:numeral\s+)?(?:of|for)\s+(\d+)""").find(q)?.let { m ->
            val n = m.groupValues[1].toIntOrNull()
            if (n != null && n in 1..3999) {
                return BotReply("Roman Numeral: $n = ${toRoman(n)}", "$n written in Roman numerals is ${toRoman(n)}.", "Nepali: ${DateTimeEngine.toNepaliDigits(n)}", "Numbers")
            }
        }

        // 3. Multiplication table: "table of 17" / "17 table"
        (Regex("""\btable\s+(?:of|for)\s+(\d{1,6})\b""").find(q)
            ?: Regex("""^(\d{1,5})\s+(?:times\s+)?table$""").find(q))?.let { m ->
            val n = m.groupValues[1].toLongOrNull() ?: return@let
            val rows = (1..10).joinToString("\n") { i -> "$n × $i = ${n * i}" }
            return BotReply("Multiplication Table of $n", "1 to 10 table for $n:", rows, "Numbers")
        }

        // 4. Prime / Composite / Special list generators with optional range
        solveNumberList(q)?.let { return it }

        // 5. Direct single-number classification & deep analyzer
        val isPrimeQ = Regex("""^(?:is\s+)?(\d{1,18})\s+(?:a\s+)?(prime|composite|component|even|odd|perfect|palindrome|armstrong|square|cube)(?:\s+number)?$""").find(q)
        val isPrimePrefix = Regex("""^is\s+(?:prime|composite)\s+(\d{1,18})$""").find(q)
        val analyzeQ = Regex("""^(?:analyze|analyse|about number|properties of|info on number|number info|facts about number|tell me about number)\s+(-?\d{1,18})$""").find(q)

        val numStr = isPrimeQ?.groupValues?.get(1) ?: isPrimePrefix?.groupValues?.get(1) ?: analyzeQ?.groupValues?.get(1)
        if (numStr != null) {
            return analyzeNumber(numStr)
        }

        return null
    }

    private fun solveNumberList(q: String): BotReply? {
        val rangeMatch = Regex("""(\d+)\s*(?:to|-|–|through)\s*(\d+)""").find(q)
        val upToMatch = Regex("""(?:up to|upto|below|under|till|first)\s+(\d+)""").find(q)

        val (start, end) = when {
            rangeMatch != null -> {
                val a = rangeMatch.groupValues[1].toIntOrNull() ?: 1
                val b = rangeMatch.groupValues[2].toIntOrNull() ?: 100
                minOf(a, b).coerceAtLeast(0) to maxOf(a, b).coerceAtMost(5000)
            }
            upToMatch != null -> 1 to (upToMatch.groupValues[1].toIntOrNull() ?: 100).coerceAtMost(5000)
            else -> 1 to 100
        }

        return when {
            Regex("""\b(twin primes?)\b""").containsMatchIn(q) -> {
                val limit = end.coerceAtLeast(100).coerceAtMost(1000)
                val pairs = (3..limit - 2).filter { isPrimeLong(it.toLong()) && isPrimeLong((it + 2).toLong()) }
                    .map { "($it, ${it + 2})" }
                BotReply("Twin Primes ($start–$limit)", "Twin primes are prime pairs separated by 2. Found ${pairs.size} pairs:", pairs.joinToString(", "), "Numbers")
            }
            Regex("""\b(prime numbers?|all primes?|list of primes?|primes)\b""").containsMatchIn(q) -> {
                val primes = (maxOf(2, start)..end).filter { isPrimeLong(it.toLong()) }
                val shown = if (primes.size > 300) primes.take(300).joinToString(", ") + " …" else primes.joinToString(", ")
                BotReply(
                    title = "Prime Numbers ($start to $end): ${primes.size} found",
                    body = "A prime number (>1) has exactly 2 factors: 1 and itself. (2 is the only even prime!)",
                    detailBox = "$shown\n\nSum of first ${minOf(primes.size, 300)} shown: ${primes.take(300).sum()}",
                    badge = "Numbers",
                )
            }
            Regex("""\b(composite numbers?|all composites?|list of composites?|composites)\b""").containsMatchIn(q) -> {
                val comps = (maxOf(4, start)..end).filter { !isPrimeLong(it.toLong()) }
                val shown = if (comps.size > 300) comps.take(300).joinToString(", ") + " …" else comps.joinToString(", ")
                BotReply(
                    title = "Composite Numbers ($start to $end): ${comps.size} found",
                    body = "A composite number (>1) has MORE than 2 factors (1 and 0 are neither prime nor composite).",
                    detailBox = shown,
                    badge = "Numbers",
                )
            }
            Regex("""\b(perfect numbers?)\b""").containsMatchIn(q) -> {
                BotReply(
                    title = "Perfect Numbers",
                    body = "A perfect number equals the sum of its proper positive divisors.",
                    detailBox = "First 5 known perfect numbers:\n• 6 = 1 + 2 + 3\n• 28 = 1 + 2 + 4 + 7 + 14\n• 496\n• 8,128\n• 33,550,336\n(All known perfect numbers are even; none odd has ever been found!)",
                    badge = "Numbers",
                )
            }
            Regex("""\b(fibonacci numbers?|fibonacci sequence|fibonacci series)\b""").containsMatchIn(q) -> {
                val fib = mutableListOf(0L, 1L)
                val count = if (upToMatch != null) end.coerceIn(5, 50) else 20
                while (fib.size < count) fib.add(fib[fib.lastIndex] + fib[fib.lastIndex - 1])
                BotReply("Fibonacci Sequence (first $count)", "Each term equals the sum of the two preceding numbers (ratio approaches Golden Ratio φ ≈ 1.618).", fib.joinToString(", "), "Numbers")
            }
            Regex("""\b(even numbers?)\b""").containsMatchIn(q) -> {
                val evens = (start..end).filter { it % 2 == 0 }
                BotReply("Even Numbers ($start to $end): ${evens.size}", "Divisible by 2 (ends in 0, 2, 4, 6, 8).", evens.take(200).joinToString(", "), "Numbers")
            }
            Regex("""\b(odd numbers?)\b""").containsMatchIn(q) -> {
                val odds = (start..end).filter { it % 2 != 0 }
                BotReply("Odd Numbers ($start to $end): ${odds.size}", "Not divisible by 2 (ends in 1, 3, 5, 7, 9).", odds.take(200).joinToString(", "), "Numbers")
            }
            Regex("""\b(square numbers?|perfect squares?)\b""").containsMatchIn(q) -> {
                val sq = (1..25).map { "$it² = ${it * it}" }
                BotReply("Perfect Square Numbers (1² to 25²)", "A square number is an integer multiplied by itself (n × n).", sq.joinToString(" | "), "Numbers")
            }
            Regex("""\b(cube numbers?|perfect cubes?)\b""").containsMatchIn(q) -> {
                val cb = (1..15).map { "$it³ = ${it * it * it}" }
                BotReply("Perfect Cube Numbers (1³ to 15³)", "A cube number is n × n × n.", cb.joinToString(" | "), "Numbers")
            }
            Regex("""\b(triangular numbers?)\b""").containsMatchIn(q) -> {
                val tr = (1..20).map { it * (it + 1) / 2 }
                BotReply("Triangular Numbers (first 20)", "Formula: T(n) = n(n + 1) / 2.", tr.joinToString(", "), "Numbers")
            }
            else -> null
        }
    }

    private fun analyzeNumber(numStr: String): BotReply {
        val big = runCatching { BigInteger(numStr) }.getOrNull()
            ?: return BotReply("Number Analyzer", "Invalid integer.", badge = "Numbers")
        val n: Long? = if (big >= BigInteger.valueOf(Long.MIN_VALUE) && big <= BigInteger.valueOf(Long.MAX_VALUE)) big.toLong() else null

        val absBig = big.abs()
        val isEven = absBig.mod(BigInteger.TWO) == BigInteger.ZERO
        val classification = when {
            big < BigInteger.ZERO -> "Negative integer"
            big == BigInteger.ZERO -> "Zero (neither prime nor composite; even integer)"
            big == BigInteger.ONE -> "Unit (1 is NEITHER prime nor composite!)"
            absBig.isProbablePrime(30) && (n == null || isPrimeLong(n)) -> "PRIME number (only factors: 1 and $numStr)"
            else -> "COMPOSITE number (has more than 2 positive factors)"
        }

        val lines = mutableListOf<String>()
        lines.add("• Classification: $classification")
        lines.add("• Parity: ${if (isEven) "Even" else "Odd"}")
        lines.add("• Digit sum: ${numStr.filter { it.isDigit() }.sumOf { it - '0' }}")
        lines.add("• Palindrome: ${if (absBig.toString() == absBig.toString().reversed()) "Yes" else "No"}")

        if (n != null && n > 1 && n <= 1_000_000_000L) {
            val factors = factorize(n)
            val grouped = factors.groupingBy { it }.eachCount().entries.joinToString(" × ") { (p, e) ->
                if (e == 1) "$p" else "$p^$e"
            }
            lines.add("• Prime factorization: $grouped")

            if (n <= 100_000L) {
                val divs = divisorsOf(n)
                val properSum = divs.filter { it != n }.sum()
                val abundance = when {
                    properSum == n -> "Perfect (sum = $properSum)"
                    properSum > n -> "Abundant (proper sum = $properSum > $n)"
                    else -> "Deficient (proper sum = $properSum < $n)"
                }
                lines.add("• Divisors (${divs.size}): ${if (divs.size <= 24) divs.joinToString(", ") else divs.take(24).joinToString(", ") + " …"}")
                lines.add("• Divisor type: $abundance")
            }

            val r = kotlin.math.round(sqrt(n.toDouble())).toLong()
            if (r * r == n) lines.add("• Perfect square: Yes ($r²)")
            val cr = kotlin.math.round(Math.cbrt(n.toDouble())).toLong()
            if (cr * cr * cr == n) lines.add("• Perfect cube: Yes ($cr³)")
            if (isArmstrong(n)) lines.add("• Armstrong (Narcissistic) number: Yes!")
            if (n in 1..3999) lines.add("• Roman numeral: ${toRoman(n.toInt())}")
        }

        if (absBig <= BigInteger.valueOf(Long.MAX_VALUE)) {
            val v = absBig.toLong()
            lines.add("• Binary: ${java.lang.Long.toBinaryString(v)} | Octal: ${java.lang.Long.toOctalString(v)} | Hex: ${java.lang.Long.toHexString(v).uppercase(Locale.US)}")
        }
        if (n != null && n in 0..999_999_999L) {
            lines.add("• Nepali digits: ${DateTimeEngine.toNepaliDigits(n.toInt())}")
        }

        return BotReply(
            title = "Number Analysis: $numStr",
            body = classification,
            detailBox = lines.joinToString("\n"),
            badge = "Numbers",
        )
    }

    fun isPrimeLong(n: Long): Boolean {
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

    private fun factorize(num: Long): List<Long> {
        var n = num
        val out = mutableListOf<Long>()
        while (n % 2L == 0L) {
            out.add(2L)
            n /= 2L
        }
        var d = 3L
        while (d * d <= n) {
            while (n % d == 0L) {
                out.add(d)
                n /= d
            }
            d += 2L
        }
        if (n > 1L) out.add(n)
        return out
    }

    private fun divisorsOf(n: Long): List<Long> {
        val small = mutableListOf<Long>()
        val large = mutableListOf<Long>()
        var d = 1L
        while (d * d <= n) {
            if (n % d == 0L) {
                small.add(d)
                if (d != n / d) large.add(n / d)
            }
            d++
        }
        return small + large.reversed()
    }

    private fun isArmstrong(n: Long): Boolean {
        val digits = n.toString().map { it - '0' }
        val p = digits.size
        val sum = digits.sumOf { d ->
            var res = 1L
            repeat(p) { res *= d }
            res
        }
        return sum == n
    }

    fun toRoman(number: Int): String {
        val pairs = listOf(
            1000 to "M", 900 to "CM", 500 to "D", 400 to "CD",
            100 to "C", 90 to "XC", 50 to "L", 40 to "XL",
            10 to "X", 9 to "IX", 5 to "V", 4 to "IV", 1 to "I",
        )
        var n = number
        val sb = StringBuilder()
        for ((v, s) in pairs) {
            while (n >= v) {
                sb.append(s)
                n -= v
            }
        }
        return sb.toString()
    }
}
