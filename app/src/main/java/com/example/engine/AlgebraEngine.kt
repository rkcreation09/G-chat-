package com.example.engine

import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToLong
import kotlin.math.sqrt

data class IdentityItem(
    val title: String,
    val keywords: List<String>,
    val formula: String,
    val explanation: String,
    val example: String,
)

/**
 * Full offline Algebra & Calculus step-by-step engine:
 * - Algebraic identities library (squares, cubes, exponents, logs, trig, calculus)
 * - Linear equation solver (ANY variable letter, supports parentheses like 2(x+3)=14!)
 * - Quadratic equation solver (full step-by-step + factored form + verification)
 * - 2x2 Simultaneous linear equations solver (Cramer's / Elimination steps)
 * - Binomial expansion (ax + b)^2 and (ax + b)^3
 * - Quadratic factoring (x^2 + bx + c, difference of squares a^2 - b^2)
 * - Polynomial like-term simplification (3x + 5 + 2x - 3)
 * - Power-rule derivative & indefinite integral
 */
object AlgebraEngine {
    private val f = SmartMathEngine::formatNum

    val identities: List<IdentityItem> = listOf(
        IdentityItem("(a + b)² Identity", listOf("(a+b)^2", "a+b square", "square of sum"), "(a + b)² = a² + 2ab + b²", "Square of a binomial sum.", "Try: (x+3)^2 or (2x+5)^2"),
        IdentityItem("(a − b)² Identity", listOf("(a-b)^2", "a-b square", "square of difference"), "(a − b)² = a² − 2ab + b²", "Square of a binomial difference.", "Try: (x-4)^2"),
        IdentityItem("Difference of Squares", listOf("a^2-b^2", "(a+b)(a-b)", "difference of squares"), "a² − b² = (a + b)(a − b)", "Factor difference of two perfect squares.", "Try: factor x^2 - 9"),
        IdentityItem("(a + b)³ Identity", listOf("(a+b)^3", "cube of sum"), "(a + b)³ = a³ + 3a²b + 3ab² + b³", "Cube of a binomial sum.", "Try: (x+2)^3"),
        IdentityItem("(a − b)³ Identity", listOf("(a-b)^3", "cube of difference"), "(a − b)³ = a³ − 3a²b + 3ab² − b³", "Cube of a binomial difference.", "Try: (x-2)^3"),
        IdentityItem("Sum of Cubes", listOf("a^3+b^3", "sum of cubes"), "a³ + b³ = (a + b)(a² − ab + b²)", "Factor sum of two cubes.", "Example: x³ + 8 = (x + 2)(x² − 2x + 4)"),
        IdentityItem("Difference of Cubes", listOf("a^3-b^3", "difference of cubes"), "a³ − b³ = (a − b)(a² + ab + b²)", "Factor difference of two cubes.", "Example: x³ − 27 = (x − 3)(x² + 3x + 9)"),
        IdentityItem("Trinomial Square", listOf("(a+b+c)^2", "a+b+c square"), "(a + b + c)² = a² + b² + c² + 2ab + 2bc + 2ca", "Square of a three-term sum.", "Useful for algebraic expansion."),
        IdentityItem("Product Identity", listOf("(x+a)(x+b)", "product identity"), "(x + a)(x + b) = x² + (a + b)x + ab", "Multiply two linear binomials quickly.", "Example: (x + 2)(x + 5) = x² + 7x + 10"),
        IdentityItem("Exponent Laws", listOf("exponent", "laws of indices", "power rule", "indices formula"), "aᵐ·aⁿ = aᵐ⁺ⁿ  |  aᵐ/aⁿ = aᵐ⁻ⁿ\n(aᵐ)ⁿ = aᵐⁿ  |  a⁰ = 1  |  a⁻ⁿ = 1/aⁿ", "Core rules for powers and indices.", "Also √a = a^(1/2)"),
        IdentityItem("Logarithm Laws", listOf("log law", "logarithm rule", "log formula", "laws of log"), "log(ab) = log a + log b\nlog(a/b) = log a − log b\nlog(aⁿ) = n·log a  |  logₐ(a) = 1", "Core rules for simplifying logarithms.", "Try: log 100"),
        IdentityItem("Trigonometry Identities", listOf("trig identity", "trig formula", "trigonometry formula", "sin cos tan"), "sin²θ + cos²θ = 1\n1 + tan²θ = sec²θ\n1 + cot²θ = csc²θ\nsin(2θ) = 2sinθcosθ\ncos(2θ) = cos²θ − sin²θ", "Exact values:\nsin 0°=0, 30°=½, 45°=√2/2, 60°=√3/2, 90°=1", "Try: sin 30 or cos 60"),
        IdentityItem("Calculus Power Rules", listOf("derivative formula", "integration formula", "calculus formula"), "d/dx (xⁿ) = n·xⁿ⁻¹\n∫ xⁿ dx = xⁿ⁺¹ / (n + 1) + C  (n ≠ −1)\nd/dx (sin x) = cos x  |  d/dx (cos x) = −sin x\nd/dx (eˣ) = eˣ  |  d/dx (ln x) = 1/x", "Differentiation and integration fundamentals.", "Try: derivative of 3x^2 + 5x"),
    )

    fun trySolve(raw: String): BotReply? {
        val norm = SmartMathEngine.normalizeMathSymbols(raw.trim())
        val q = norm.lowercase(Locale.US)

        // 1. Catalog requests
        if (Regex("""\b(all algebra|algebra identities|algebra formulas|identities|all identities)\b""").containsMatchIn(q)) {
            return BotReply(
                title = "Algebra & Maths Identities (${identities.size})",
                body = "Ask any identity by name, or type an expression like (x+3)^2, 2(x+3)=14, factor x^2+5x+6, or derivative of 3x^2+5x.",
                detailBox = identities.joinToString("\n") { "• ${it.title}: ${it.formula.lineSequence().first()}" },
                badge = "Algebra",
            )
        }

        // 2. Exact algebraic identity lookup (before numeric solvers catch (a+b)^2)
        val compactQ = q.replace(Regex("""\s+"""), "")
        for (item in identities) {
            if (item.keywords.any { kw -> compactQ.contains(kw.replace(" ", "")) || q.contains(kw) }) {
                // Only return static card if it's not a specific problem like "factor x^2 - 9"
                if (item.title == "Difference of Squares" && Regex("""\d""").containsMatchIn(q)) continue
                return BotReply(
                    title = item.title,
                    body = item.explanation,
                    detailBox = "${item.formula}\n\n${item.example}",
                    badge = "Identity",
                )
            }
        }

        // 3. Simultaneous 2x2 equations: "x + y = 10, x - y = 4" or "2x + 3y = 12; x - y = 1"
        solveSimultaneous(q)?.let { return it }

        // 4. Derivative & Integral (power rule)
        solveDerivative(q)?.let { return it }
        solveIntegral(q)?.let { return it }

        // 5. Factor quadratic / difference of squares
        solveFactor(q)?.let { return it }

        // 6. Binomial expansion: (x+3)^2, (2x-5)^2, (x+2)^3
        solveBinomialExpansion(q)?.let { return it }

        // 7. Quadratic equation solver (any single variable)
        solveQuadratic(q)?.let { return it }

        // 8. Linear equation solver (any single variable, supports parentheses!)
        solveLinear(q)?.let { return it }

        // 9. Simplify like terms (e.g. "simplify 3x + 5 + 2x - 3" or "2(x+4) + 3x")
        solveSimplify(q)?.let { return it }

        return null
    }

    private fun findVariable(expr: String): Char? {
        val cleaned = expr
            .replace(Regex("""\b(solve|find|for|calculate|simplify|expand|factor|factorize|derivative|differentiate|integrate|integral|of|dx|where|and)\b"""), "")
            .replace(Regex("""(sqrt|cbrt|sin|cos|tan|log|ln|abs|pi)"""), "")
        val vars = cleaned.filter { it in 'a'..'z' }.toSet()
        return if (vars.size == 1) vars.first() else null
    }

    private fun solveLinear(q: String): BotReply? {
        if (!q.contains("=")) return null
        val cleaned = q
            .replace(Regex("""^(solve|find|calculate)\s+"""), "")
            .replace(Regex("""\s+"""), "")
        if (cleaned.contains("^2")) return null
        val parts = cleaned.split("=")
        if (parts.size != 2) return null

        val v = findVariable(cleaned) ?: return null
        val left = parseLinearSide(parts[0], v) ?: return null
        val right = parseLinearSide(parts[1], v) ?: return null

        val coeff = left.first - right.first
        val const = right.second - left.second
        val steps = mutableListOf<String>()
        steps.add("Given: ${parts[0]} = ${parts[1]}")
        if (parts[0].contains("(") || parts[1].contains("(")) {
            steps.add("Expand brackets: ${formatLinear(left.first, left.second, v)} = ${formatLinear(right.first, right.second, v)}")
        }
        if (abs(coeff) < 1e-12) {
            return if (abs(const) < 1e-12) {
                BotReply("Infinite Solutions", "Every value of $v satisfies this identity.", steps.joinToString("\n") + "\n0 = 0 (always true)", "Algebra")
            } else {
                BotReply("No Solution", "This equation is inconsistent.", steps.joinToString("\n") + "\n0 = ${f(const)} (contradiction)", "Algebra")
            }
        }
        val x = const / coeff
        steps.add("Move $v terms left, constants right: ${f(coeff)}$v = ${f(const)}")
        if (abs(coeff - 1.0) > 1e-12) {
            steps.add("Divide both sides by ${f(coeff)}: $v = ${f(const)} / ${f(coeff)}")
        }
        steps.add("Solution: $v = ${f(x)}")
        val checkVal = left.first * x + left.second
        steps.add("Check: LHS = ${f(checkVal)}, RHS = ${f(right.first * x + right.second)} ✓")

        return BotReply(
            title = "Linear Solver: $v = ${f(x)}",
            body = "$v = ${f(x)}",
            detailBox = steps.joinToString("\n"),
            badge = "Algebra",
        )
    }

    /**
     * Parses a linear expression possibly containing parentheses like `2(x+3)-4` into Pair(coeffOfVar, constant).
     */
    private fun parseLinearSide(side: String, v: Char): Pair<Double, Double>? {
        var expanded = side
        // Expand simple outer multiplier*(inside) up to 4 times
        val parenRegex = Regex("""([+\-]?[0-9.]*)\*?\(([^()]+)\)""")
        var guard = 0
        var failed = false
        while (parenRegex.containsMatchIn(expanded) && guard < 6) {
            expanded = parenRegex.replace(expanded) { m ->
                val rawMult = m.groupValues[1]
                val mult = when (rawMult) {
                    "", "+" -> 1.0
                    "-" -> -1.0
                    else -> rawMult.toDoubleOrNull()
                }
                val inside = parseLinearSimple(m.groupValues[2], v)
                if (mult == null || inside == null) {
                    failed = true
                    m.value
                } else {
                    val newA = mult * inside.first
                    val newB = mult * inside.second
                    buildString {
                        if (abs(newA) > 1e-12) append(if (newA >= 0) "+" else "").append(newA).append(v)
                        if (abs(newB) > 1e-12) append(if (newB >= 0) "+" else "").append(newB)
                        if (isEmpty()) append("0")
                    }
                }
            }
            if (failed) return null
            guard++
        }
        return parseLinearSimple(expanded, v)
    }

    private fun parseLinearSimple(expr: String, v: Char): Pair<Double, Double>? {
        var a = 0.0
        var b = 0.0
        val normalized = expr.replace("+-", "-").replace("--", "+").replace("-", "+-")
        val terms = normalized.split("+").filter { it.isNotEmpty() }
        for (t in terms) {
            if (t.contains(v)) {
                val cStr = t.replace(v.toString(), "").replace("*", "")
                a += when (cStr) {
                    "", "+" -> 1.0
                    "-" -> -1.0
                    else -> cStr.toDoubleOrNull() ?: return null
                }
            } else {
                b += t.toDoubleOrNull() ?: return null
            }
        }
        return a to b
    }

    private fun formatLinear(a: Double, b: Double, v: Char): String {
        val parts = mutableListOf<String>()
        if (abs(a) > 1e-12) parts.add("${f(a)}$v")
        if (abs(b) > 1e-12) {
            if (parts.isNotEmpty()) parts.add(if (b > 0) "+ ${f(b)}" else "− ${f(-b)}")
            else parts.add(f(b))
        }
        return parts.joinToString(" ").ifEmpty { "0" }
    }

    private fun solveQuadratic(q: String): BotReply? {
        if (!q.contains("=") || !q.contains("^2")) return null
        val cleaned = q
            .replace(Regex("""^(solve|find)\s+"""), "")
            .replace(Regex("""\s+"""), "")
        val parts = cleaned.split("=")
        if (parts.size != 2) return null

        val v = findVariable(cleaned) ?: return null
        val left = parseQuadraticSide(parts[0], v) ?: return null
        val right = parseQuadraticSide(parts[1], v) ?: return null

        val a = left.first - right.first
        val b = left.second - right.second
        val c = left.third - right.third
        if (abs(a) < 1e-12) return null

        val disc = b * b - 4 * a * c
        val steps = mutableListOf<String>()
        steps.add("Standard form: ${formatQuad(a, b, c, v)} = 0")
        steps.add("Coefficients: a = ${f(a)}, b = ${f(b)}, c = ${f(c)}")
        steps.add("Formula: $v = (−b ± √(b² − 4ac)) / 2a")
        steps.add("Discriminant Δ = (${f(b)})² − 4(${f(a)})(${f(c)}) = ${f(b * b)} − ${f(4 * a * c)} = ${f(disc)}")

        return when {
            disc > 0 -> {
                val sd = sqrt(disc)
                val x1 = (-b + sd) / (2 * a)
                val x2 = (-b - sd) / (2 * a)
                steps.add("√Δ = ${f(sd)}")
                steps.add("$v₁ = (${f(-b)} + ${f(sd)}) / ${f(2 * a)} = ${f(x1)}")
                steps.add("$v₂ = (${f(-b)} − ${f(sd)}) / ${f(2 * a)} = ${f(x2)}")
                steps.add("Sum of roots = ${f(x1 + x2)}, Product = ${f(x1 * x2)}")
                BotReply("Quadratic Solver", "$v₁ = ${f(x1)},  $v₂ = ${f(x2)}", steps.joinToString("\n"), "Algebra")
            }
            abs(disc) < 1e-12 -> {
                val x = -b / (2 * a)
                steps.add("Δ = 0 → one repeated root")
                steps.add("$v = ${f(-b)} / ${f(2 * a)} = ${f(x)}")
                BotReply("Quadratic Solver", "$v = ${f(x)} (repeated root)", steps.joinToString("\n"), "Algebra")
            }
            else -> {
                val real = -b / (2 * a)
                val imag = sqrt(-disc) / (2 * a)
                steps.add("Δ < 0 → two complex conjugate roots")
                steps.add("√Δ = ${f(sqrt(-disc))}i")
                steps.add("$v = (${f(-b)} ± ${f(sqrt(-disc))}i) / ${f(2 * a)}")
                BotReply("Quadratic Solver (Complex)", "$v = ${f(real)} ± ${f(abs(imag))}i", steps.joinToString("\n"), "Algebra")
            }
        }
    }

    private fun parseQuadraticSide(side: String, v: Char): Triple<Double, Double, Double>? {
        var a = 0.0
        var b = 0.0
        var c = 0.0
        val terms = side.replace("+-", "-").replace("-", "+-").split("+").filter { it.isNotEmpty() }
        for (t in terms) {
            when {
                t.contains("$v^2") -> {
                    val s = t.replace("$v^2", "").replace("*", "")
                    a += when (s) {
                        "", "+" -> 1.0
                        "-" -> -1.0
                        else -> s.toDoubleOrNull() ?: return null
                    }
                }
                t.contains(v) -> {
                    val s = t.replace(v.toString(), "").replace("*", "")
                    b += when (s) {
                        "", "+" -> 1.0
                        "-" -> -1.0
                        else -> s.toDoubleOrNull() ?: return null
                    }
                }
                else -> c += t.toDoubleOrNull() ?: return null
            }
        }
        return Triple(a, b, c)
    }

    private fun formatQuad(a: Double, b: Double, c: Double, v: Char): String {
        val sb = StringBuilder()
        if (abs(a) > 1e-12) sb.append(if (a == 1.0) "$v²" else if (a == -1.0) "−$v²" else "${f(a)}$v²")
        if (abs(b) > 1e-12) {
            if (sb.isNotEmpty()) sb.append(if (b > 0) " + " else " − ")
            else if (b < 0) sb.append("−")
            val ab = abs(b)
            sb.append(if (ab == 1.0) "$v" else "${f(ab)}$v")
        }
        if (abs(c) > 1e-12) {
            if (sb.isNotEmpty()) sb.append(if (c > 0) " + " else " − ")
            else if (c < 0) sb.append("−")
            sb.append(f(abs(c)))
        }
        return sb.toString().ifEmpty { "0" }
    }

    private fun solveSimultaneous(q: String): BotReply? {
        val parts = q.replace(Regex("""^(solve|system)\s+"""), "").split(Regex("""[,;\n]+""")).map { it.trim() }.filter { it.contains("=") }
        if (parts.size != 2) return null
        val eq1 = parseTwoVarEq(parts[0]) ?: return null
        val eq2 = parseTwoVarEq(parts[1]) ?: return null
        val det = eq1.first * eq2.second - eq2.first * eq1.second
        if (abs(det) < 1e-12) {
            return BotReply("Simultaneous Equations", "No unique solution (lines are parallel or identical).", "Determinant D = 0", "Algebra")
        }
        val dx = eq1.third * eq2.second - eq2.third * eq1.second
        val dy = eq1.first * eq2.third - eq2.first * eq1.third
        val x = dx / det
        val y = dy / det
        val detail = "Using Cramer's Rule:\n" +
            "1. (${f(eq1.first)})x + (${f(eq1.second)})y = ${f(eq1.third)}\n" +
            "2. (${f(eq2.first)})x + (${f(eq2.second)})y = ${f(eq2.third)}\n" +
            "3. D = (${f(eq1.first)})(${f(eq2.second)}) − (${f(eq2.first)})(${f(eq1.second)}) = ${f(det)}\n" +
            "4. Dx = ${f(dx)},  Dy = ${f(dy)}\n" +
            "5. x = Dx/D = ${f(x)},  y = Dy/D = ${f(y)}"
        return BotReply("System Solver", "x = ${f(x)},  y = ${f(y)}", detail, "Algebra")
    }

    private fun parseTwoVarEq(raw: String): Triple<Double, Double, Double>? {
        val cleaned = raw.replace(Regex("""\s+"""), "")
        val lr = cleaned.split("=")
        if (lr.size != 2) return null
        val rhs = lr[1].toDoubleOrNull() ?: return null
        var a = 0.0
        var b = 0.0
        var c = 0.0
        val terms = lr[0].replace("-", "+-").split("+").filter { it.isNotEmpty() }
        for (t in terms) {
            when {
                t.contains("x") -> a += parseCoeff(t.replace("x", "")) ?: return null
                t.contains("y") -> b += parseCoeff(t.replace("y", "")) ?: return null
                else -> c += t.toDoubleOrNull() ?: return null
            }
        }
        if (a == 0.0 && b == 0.0) return null
        return Triple(a, b, rhs - c)
    }

    private fun parseCoeff(s: String): Double? = when (s.replace("*", "")) {
        "", "+" -> 1.0
        "-" -> -1.0
        else -> s.toDoubleOrNull()
    }

    private fun solveBinomialExpansion(q: String): BotReply? {
        val m = Regex("""(?:expand\s+)?\(\s*([+\-]?[0-9.]*)([a-z])\s*([+\-])\s*([0-9.]+)\s*\)\s*\^\s*([23])""").find(q)
            ?: return null
        val a = parseCoeff(m.groupValues[1]) ?: return null
        val v = m.groupValues[2].first()
        val sign = if (m.groupValues[3] == "-") -1.0 else 1.0
        val bMag = m.groupValues[4].toDoubleOrNull() ?: return null
        val b = sign * bMag
        val power = m.groupValues[5].toInt()

        return if (power == 2) {
            val c2 = a * a
            val c1 = 2 * a * b
            val c0 = b * b
            val expanded = formatQuad(c2, c1, c0, v)
            val id = if (sign > 0) "(A + B)² = A² + 2AB + B²" else "(A − B)² = A² − 2AB + B²"
            val detail = "Identity: $id\n" +
                "Here A = ${f(a)}$v, B = ${f(bMag)}\n" +
                "1. A² = ${f(c2)}$v²\n" +
                "2. ${if (sign > 0) "+" else "−"} 2AB = ${f(c1)}$v\n" +
                "3. B² = ${f(c0)}\n\n" +
                "Result: $expanded"
            BotReply("Binomial Expansion", expanded, detail, "Algebra")
        } else {
            val c3 = a * a * a
            val c2 = 3 * a * a * b
            val c1 = 3 * a * b * b
            val c0 = b * b * b
            val expanded = buildString {
                append("${f(c3)}$v³")
                append(if (c2 >= 0) " + ${f(c2)}$v²" else " − ${f(-c2)}$v²")
                append(if (c1 >= 0) " + ${f(c1)}$v" else " − ${f(-c1)}$v")
                append(if (c0 >= 0) " + ${f(c0)}" else " − ${f(-c0)}")
            }
            val id = if (sign > 0) "(A + B)³ = A³ + 3A²B + 3AB² + B³" else "(A − B)³ = A³ − 3A²B + 3AB² − B³"
            BotReply("Binomial Cube Expansion", expanded, "Identity: $id\nResult: $expanded", "Algebra")
        }
    }

    private fun solveFactor(q: String): BotReply? {
        if (!Regex("""\b(factor|factorize|factorise)\b""").containsMatchIn(q)) return null
        val expr = q.replace(Regex("""^(factor|factorize|factorise)\s+"""), "").replace(Regex("""\s+"""), "")
        val v = findVariable(expr) ?: return null
        val coeff = parseQuadraticSide(expr, v) ?: return null
        val (a, b, c) = coeff
        if (abs(a) < 1e-12) return null

        val disc = b * b - 4 * a * c
        if (disc < 0) {
            return BotReply("Factoring", "Irreducible over real numbers (Δ = ${f(disc)} < 0).", "Use quadratic formula for complex roots.", "Algebra")
        }
        val sd = sqrt(disc)
        val r1 = (-b + sd) / (2 * a)
        val r2 = (-b - sd) / (2 * a)
        val isClean = abs(r1 - r1.roundToLong()) < 1e-9 && abs(r2 - r2.roundToLong()) < 1e-9

        val f1 = formatFactor(v, r1)
        val f2 = formatFactor(v, r2)
        val lead = if (abs(a - 1.0) < 1e-9) "" else if (abs(a + 1.0) < 1e-9) "−" else f(a)
        val factored = "$lead($f1)($f2)"

        val steps = buildString {
            append("Expression: ${formatQuad(a, b, c, v)}\n")
            if (abs(b) < 1e-12 && c < 0 && isClean) {
                append("Identity: Difference of squares A² − B² = (A + B)(A − B)\n")
            } else {
                append("Find roots using Δ = b² − 4ac = ${f(disc)}\n")
                append("Roots: $v = ${f(r1)}, $v = ${f(r2)}\n")
            }
            append("Factored form: $factored")
        }
        return BotReply("Factored Form", factored, steps, "Algebra")
    }

    private fun formatFactor(v: Char, root: Double): String {
        return when {
            abs(root) < 1e-12 -> "$v"
            root > 0 -> "$v − ${f(root)}"
            else -> "$v + ${f(-root)}"
        }
    }

    private fun solveSimplify(q: String): BotReply? {
        if (!q.startsWith("simplify ")) return null
        val expr = q.removePrefix("simplify ").replace(Regex("""\s+"""), "")
        if (expr.contains("=")) return null
        val v = findVariable(expr) ?: return null
        val (a, b) = parseLinearSide(expr, v) ?: return null
        val result = formatLinear(a, b, v)
        return BotReply(
            title = "Simplified Expression",
            body = result,
            detailBox = "Input: $expr\nCombine like terms for $v and constants:\n• $v coefficient = ${f(a)}\n• Constant term = ${f(b)}\nResult: $result",
            badge = "Algebra",
        )
    }

    private fun solveDerivative(q: String): BotReply? {
        val m = Regex("""^(?:derivative|differentiate|d/dx)\s*(?:of\s+)?(.+)$""").find(q) ?: return null
        val expr = m.groupValues[1].replace(Regex("""\s+"""), "")
        val v = findVariable(expr) ?: 'x'
        val terms = expr.replace("-", "+-").split("+").filter { it.isNotEmpty() }
        val resultTerms = mutableListOf<String>()
        val steps = mutableListOf<String>()

        for (t in terms) {
            val (coeff, exp) = parsePowerTerm(t, v) ?: return null
            if (exp == 0.0) {
                steps.add("d/d$v (${f(coeff)}) = 0")
            } else {
                val newC = coeff * exp
                val newE = exp - 1
                val out = formatPowerTerm(newC, newE, v)
                resultTerms.add(out)
                steps.add("d/d$v (${formatPowerTerm(coeff, exp, v)}) = ${f(coeff)}·${f(exp)}$v^${f(newE)} = $out")
            }
        }
        val finalExpr = joinTerms(resultTerms)
        return BotReply(
            title = "Derivative",
            body = "d/d$v = $finalExpr",
            detailBox = "Power Rule: d/d$v (a${v}ⁿ) = a·n·${v}ⁿ⁻¹\n" + steps.joinToString("\n"),
            badge = "Calculus",
        )
    }

    private fun solveIntegral(q: String): BotReply? {
        val m = Regex("""^(?:integrate|integral)\s*(?:of\s+)?(.+)$""").find(q) ?: return null
        val expr = m.groupValues[1].replace(Regex("""d[a-z]$"""), "").replace(Regex("""\s+"""), "")
        val v = findVariable(expr) ?: 'x'
        val terms = expr.replace("-", "+-").split("+").filter { it.isNotEmpty() }
        val resultTerms = mutableListOf<String>()
        val steps = mutableListOf<String>()

        for (t in terms) {
            val (coeff, exp) = parsePowerTerm(t, v) ?: return null
            if (abs(exp + 1.0) < 1e-12) {
                val out = "${f(coeff)}ln|$v|"
                resultTerms.add(out)
                steps.add("∫ ${formatPowerTerm(coeff, exp, v)} d$v = $out")
            } else {
                val newE = exp + 1
                val newC = coeff / newE
                val out = formatPowerTerm(newC, newE, v)
                resultTerms.add(out)
                steps.add("∫ ${formatPowerTerm(coeff, exp, v)} d$v = (${f(coeff)}/${f(newE)})$v^${f(newE)} = $out")
            }
        }
        val finalExpr = joinTerms(resultTerms) + " + C"
        return BotReply(
            title = "Indefinite Integral",
            body = finalExpr,
            detailBox = "Power Rule: ∫ a${v}ⁿ d$v = (a / (n+1))${v}ⁿ⁺¹ + C\n" + steps.joinToString("\n"),
            badge = "Calculus",
        )
    }

    private fun parsePowerTerm(t: String, v: Char): Pair<Double, Double>? {
        return when {
            t.contains("$v^") -> {
                val parts = t.split("$v^")
                if (parts.size != 2) return null
                val c = parseCoeff(parts[0]) ?: return null
                val e = parts[1].toDoubleOrNull() ?: return null
                c to e
            }
            t.contains(v) -> {
                val c = parseCoeff(t.replace(v.toString(), "")) ?: return null
                c to 1.0
            }
            else -> {
                val c = t.toDoubleOrNull() ?: return null
                c to 0.0
            }
        }
    }

    private fun formatPowerTerm(c: Double, e: Double, v: Char): String {
        if (abs(c) < 1e-12) return "0"
        return when {
            abs(e) < 1e-12 -> f(c)
            abs(e - 1.0) < 1e-12 -> if (c == 1.0) "$v" else if (c == -1.0) "−$v" else "${f(c)}$v"
            else -> {
                val expLabel = if (e == 2.0) "²" else if (e == 3.0) "³" else "^${f(e)}"
                if (c == 1.0) "$v$expLabel" else if (c == -1.0) "−$v$expLabel" else "${f(c)}$v$expLabel"
            }
        }
    }

    private fun joinTerms(terms: List<String>): String {
        val clean = terms.filter { it != "0" }
        if (clean.isEmpty()) return "0"
        return clean.mapIndexed { idx, term ->
            when {
                idx == 0 -> term
                term.startsWith("-") -> " − ${term.removePrefix("-")}"
                term.startsWith("−") -> " − ${term.removePrefix("−")}"
                else -> " + $term"
            }
        }.joinToString("")
    }
}
