package com.example.engine

import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt

data class FormulaItem(
    val id: String,
    val category: String,
    val title: String,
    val names: List<String>,
    val formula: String,
    val rule: String,
    val exampleQuery: String,
)

object FormulaEngine {
    private val f = SmartMathEngine::formatNum

    val catalog: List<FormulaItem> = listOf(
        // Geometry 2D
        FormulaItem("area_circle", "Geometry", "Area of Circle", listOf("area of circle", "circle area"), "A = πr²", "Multiply π (≈3.14159) by the square of radius r.", "area of circle r=7"),
        FormulaItem("circ_circle", "Geometry", "Circumference of Circle", listOf("circumference of circle", "circle circumference", "perimeter of circle"), "C = 2πr", "Multiply 2 × π × radius r.", "circumference r=7"),
        FormulaItem("area_square", "Geometry", "Area & Perimeter of Square", listOf("area of square", "square area", "perimeter of square"), "A = s²  |  P = 4s", "Square side s for area; multiply by 4 for perimeter.", "area of square s=6"),
        FormulaItem("area_rect", "Geometry", "Area & Perimeter of Rectangle", listOf("area of rectangle", "rectangle area", "perimeter of rectangle"), "A = l × w  |  P = 2(l + w)", "Multiply length l by width w.", "area of rectangle l=12 w=5"),
        FormulaItem("area_tri", "Geometry", "Area of Triangle", listOf("area of triangle", "triangle area"), "A = ½ × b × h", "Multiply half of base b by height h.", "area of triangle b=10 h=6"),
        FormulaItem("heron", "Geometry", "Heron's Formula (Triangle)", listOf("heron", "heron's formula", "herons formula"), "s = (a+b+c)/2,  A = √(s(s−a)(s−b)(s−c))", "Finds triangle area from three side lengths.", "triangle a=3 b=4 c=5"),
        FormulaItem("area_parallelogram", "Geometry", "Area of Parallelogram", listOf("area of parallelogram", "parallelogram"), "A = b × h", "Base times perpendicular height.", "area of parallelogram b=8 h=5"),
        FormulaItem("area_trapezoid", "Geometry", "Area of Trapezoid / Trapezium", listOf("area of trapezoid", "area of trapezium", "trapezoid", "trapezium"), "A = ½(a + b) × h", "Average of parallel bases times height.", "trapezoid a=6 b=10 h=4"),
        FormulaItem("area_rhombus", "Geometry", "Area of Rhombus", listOf("area of rhombus", "rhombus"), "A = ½ × d₁ × d₂", "Half the product of both diagonals.", "rhombus d1=6 d2=8"),
        FormulaItem("pythagoras", "Geometry", "Pythagorean Theorem", listOf("pythagoras", "pythagorean theorem", "hypotenuse"), "c = √(a² + b²)", "Finds hypotenuse or missing leg of a right triangle.", "pythagoras a=3 b=4"),

        // Geometry 3D
        FormulaItem("vol_cube", "3D Geometry", "Cube Volume & Surface Area", listOf("volume of cube", "cube volume", "surface area of cube"), "V = s³  |  SA = 6s²", "Side cubed for volume; 6 × side² for surface area.", "volume of cube s=4"),
        FormulaItem("vol_cuboid", "3D Geometry", "Cuboid Volume & Surface Area", listOf("volume of cuboid", "cuboid volume", "rectangular prism"), "V = l × w × h  |  SA = 2(lw+wh+hl)", "Length × width × height.", "cuboid l=5 w=4 h=3"),
        FormulaItem("vol_cylinder", "3D Geometry", "Cylinder Volume & Surface Area", listOf("volume of cylinder", "cylinder volume", "surface area of cylinder"), "V = πr²h  |  SA = 2πr(r + h)", "Base area πr² multiplied by height h.", "volume of cylinder r=3 h=10"),
        FormulaItem("vol_sphere", "3D Geometry", "Sphere Volume & Surface Area", listOf("volume of sphere", "sphere volume", "surface area of sphere"), "V = ⁴⁄₃πr³  |  SA = 4πr²", "Uses radius r of the sphere.", "volume of sphere r=7"),
        FormulaItem("vol_cone", "3D Geometry", "Cone Volume", listOf("volume of cone", "cone volume"), "V = ⅓πr²h", "One-third of cylinder volume with same r and h.", "volume of cone r=3 h=4"),

        // Coordinate Geometry & Series
        FormulaItem("distance_2d", "Coordinate", "Distance Formula", listOf("distance formula", "distance between"), "d = √((x₂ − x₁)² + (y₂ − y₁)²)", "Distance between two points (x₁, y₁) and (x₂, y₂).", "distance (1,2) and (4,6)"),
        FormulaItem("midpoint", "Coordinate", "Midpoint & Slope Formula", listOf("midpoint formula", "slope formula", "gradient formula"), "M = ((x₁+x₂)/2, (y₁+y₂)/2)  |  m = (y₂−y₁)/(x₂−x₁)", "Midpoint and slope between two points.", "slope of (1,2) and (5,10)"),
        FormulaItem("ap_formula", "Series", "Arithmetic Progression (AP)", listOf("arithmetic progression", "ap formula", "nth term"), "aₙ = a + (n − 1)d  |  Sₙ = n/2 · (2a + (n − 1)d)", "First term a, common difference d, term count n.", "ap a=2 d=3 n=10"),
        FormulaItem("gp_formula", "Series", "Geometric Progression (GP)", listOf("geometric progression", "gp formula"), "aₙ = a·rⁿ⁻¹  |  Sₙ = a(rⁿ − 1)/(r − 1)", "First term a, common ratio r, term count n.", "gp a=2 r=3 n=5"),

        // Finance
        FormulaItem("simple_interest", "Finance", "Simple Interest", listOf("simple interest", "si formula", "interest formula"), "SI = (P × R × T) / 100", "Principal × Rate(%) × Time(years) ÷ 100.", "simple interest p=1000 r=5 t=2"),
        FormulaItem("compound_interest", "Finance", "Compound Interest", listOf("compound interest", "ci formula"), "A = P(1 + R/100)^T  |  CI = A − P", "Compound amount minus original Principal.", "compound interest p=1000 r=10 t=2"),
        FormulaItem("profit_loss", "Finance", "Profit, Loss & Discount", listOf("profit formula", "loss formula", "discount formula", "profit and loss"), "P = SP − CP  |  P% = (P/CP)×100\nDiscount = MP × D%/100", "Compare selling price (SP) vs cost price (CP).", "cp=100 sp=125"),

        // Physics
        FormulaItem("ohms_law", "Physics", "Ohm's Law", listOf("ohm's law", "ohms law", "voltage formula", "resistance formula"), "V = I × R  |  I = V/R  |  R = V/I", "Voltage = Current × Resistance.", "ohm's law i=2 r=10"),
        FormulaItem("speed", "Physics", "Speed, Distance & Time", listOf("speed formula", "velocity formula"), "v = d / t  |  d = v·t  |  t = d/v", "Speed equals distance divided by time.", "speed d=120 t=2"),
        FormulaItem("force", "Physics", "Newton's Second Law", listOf("newton second law", "force formula"), "F = m × a", "Force equals mass times acceleration.", "force m=10 a=5"),
        FormulaItem("work_power", "Physics", "Work & Power", listOf("work formula", "power formula"), "W = F × d  |  P = W / t", "Work (J) = Force × displacement; Power (W) = Work / time.", "work f=20 d=5"),
        FormulaItem("kinetic_energy", "Physics", "Kinetic Energy", listOf("kinetic energy", "ke formula"), "KE = ½mv²", "Half of mass times velocity squared.", "kinetic energy m=4 v=6"),
        FormulaItem("potential_energy", "Physics", "Potential Energy", listOf("potential energy", "pe formula"), "PE = mgh  (g = 9.8 m/s²)", "Mass × gravity × height.", "potential energy m=5 h=10"),
        FormulaItem("density", "Physics", "Density", listOf("density formula", "density"), "ρ = m / V", "Mass divided by volume.", "density m=500 v=250"),
        FormulaItem("pressure", "Physics", "Pressure", listOf("pressure formula"), "P = F / A", "Force divided by surface area.", "pressure f=100 a=4"),

        // Algebra, Stats & Health
        FormulaItem("quadratic", "Algebra", "Quadratic Formula", listOf("quadratic formula", "quadratic equation"), "x = (−b ± √(b² − 4ac)) / 2a", "Solves ax² + bx + c = 0 step by step.", "x^2 - 5x + 6 = 0"),
        FormulaItem("perm_comb", "Algebra", "Permutation & Combination", listOf("permutation formula", "combination formula", "npr formula", "ncr formula"), "nPr = n!/(n−r)!  |  nCr = n!/(r!(n−r)!)", "Counting arrangements and selections.", "5C2"),
        FormulaItem("bmi", "Health", "Body Mass Index (BMI)", listOf("bmi formula", "body mass index"), "BMI = w / h²", "Weight (kg) divided by height (m) squared.", "bmi w=70 h=1.75"),
    )

    private fun extractParams(q: String): Map<String, Double> {
        val map = mutableMapOf<String, Double>()
        // 1. Key=Value style: r=7, d1=6, cp=100, sp=120, mp=500
        Regex("""\b([a-z]{1,2}\d?)\s*=\s*(-?\d+(?:\.\d+)?)""").findAll(q).forEach { m ->
            m.groupValues[2].toDoubleOrNull()?.let { value -> map[m.groupValues[1]] = value }
        }
        // 2. Natural English words: "radius 7", "length 12", "width 5", "base 10", "height 6", "principal 1000"
        val aliases = mapOf(
            "radius" to "r", "length" to "l", "width" to "w", "breadth" to "w",
            "base" to "b", "height" to "h", "side" to "s", "principal" to "p",
            "rate" to "r", "time" to "t", "mass" to "m", "accel" to "a",
            "acceleration" to "a", "force" to "f", "distance" to "d",
            "speed" to "v", "velocity" to "v", "current" to "i",
            "resistance" to "r", "voltage" to "v", "weight" to "w",
            "volume" to "v", "area" to "a", "discount" to "d",
        )
        for ((word, key) in aliases) {
            if (key !in map) {
                Regex("""\b$word\s+(?:is\s+|of\s+)?(-?\d+(?:\.\d+)?)""").find(q)?.let { m ->
                    m.groupValues[1].toDoubleOrNull()?.let { map[key] = it }
                }
            }
        }
        return map
    }

    fun trySolve(raw: String): BotReply? {
        val q = SmartMathEngine.normalizeMathSymbols(raw.trim()).lowercase(java.util.Locale.US)

        // Coordinate geometry pairs: "(x1,y1) and (x2,y2)"
        solveCoordinateProblem(q)?.let { return it }

        val p = extractParams(q)
        if (p.isNotEmpty()) {
            when {
                q.contains("circle") && q.contains("area") && p["r"] != null -> {
                    val r = p.getValue("r")
                    val a = PI * r * r
                    return BotReply("Area of Circle", "A = ${f(a)}", "Formula: A = πr²\n1. r² = ${f(r)}² = ${f(r * r)}\n2. A = π × ${f(r * r)} = ${f(a)}", "Geometry")
                }
                (q.contains("circumference") || (q.contains("perimeter") && q.contains("circle"))) && p["r"] != null -> {
                    val r = p.getValue("r")
                    val c = 2 * PI * r
                    return BotReply("Circumference of Circle", "C = ${f(c)}", "Formula: C = 2πr\n1. 2 × π × ${f(r)} = ${f(c)}", "Geometry")
                }
                q.contains("square") && (q["area"] || q.contains("area") || q.contains("perimeter")) && p["s"] != null -> {
                    val s = p.getValue("s")
                    return BotReply("Square", "Area = ${f(s * s)}, Perimeter = ${f(4 * s)}", "Area = s² = ${f(s)}² = ${f(s * s)}\nPerimeter = 4s = 4 × ${f(s)} = ${f(4 * s)}", "Geometry")
                }
                q.contains("cube") && p["s"] != null -> {
                    val s = p.getValue("s")
                    return BotReply("Cube", "Volume = ${f(s * s * s)}, Surface Area = ${f(6 * s * s)}", "V = s³ = ${f(s)}³ = ${f(s * s * s)}\nSA = 6s² = 6 × ${f(s * s)} = ${f(6 * s * s)}", "3D Geometry")
                }
                q.contains("cuboid") && p["l"] != null && p["w"] != null && p["h"] != null -> {
                    val l = p.getValue("l"); val w = p.getValue("w"); val h = p.getValue("h")
                    val v = l * w * h; val sa = 2 * (l * w + w * h + h * l)
                    return BotReply("Cuboid", "Volume = ${f(v)}, Surface Area = ${f(sa)}", "V = l × w × h = ${f(l)} × ${f(w)} × ${f(h)} = ${f(v)}\nSA = 2(lw + wh + hl) = ${f(sa)}", "3D Geometry")
                }
                q.contains("cylinder") && p["r"] != null && p["h"] != null -> {
                    val r = p.getValue("r"); val h = p.getValue("h")
                    val v = PI * r * r * h; val sa = 2 * PI * r * (r + h)
                    return BotReply("Cylinder", "V = ${f(v)}, SA = ${f(sa)}", "V = πr²h = π × ${f(r)}² × ${f(h)} = ${f(v)}\nSA = 2πr(r + h) = ${f(sa)}", "3D Geometry")
                }
                q.contains("sphere") && p["r"] != null -> {
                    val r = p.getValue("r")
                    val v = (4.0 / 3.0) * PI * r * r * r
                    val sa = 4.0 * PI * r * r
                    return BotReply("Sphere", "V = ${f(v)}, SA = ${f(sa)}", "V = ⁴⁄₃πr³ = ${f(v)}\nSA = 4πr² = ${f(sa)}", "3D Geometry")
                }
                q.contains("cone") && p["r"] != null && p["h"] != null -> {
                    val r = p.getValue("r"); val h = p.getValue("h")
                    val v = (1.0 / 3.0) * PI * r * r * h
                    return BotReply("Volume of Cone", "V = ${f(v)}", "V = ⅓πr²h = (1/3) × π × ${f(r)}² × ${f(h)} = ${f(v)}", "3D Geometry")
                }
                q.contains("rectangle") && p["l"] != null && p["w"] != null -> {
                    val l = p.getValue("l"); val w = p.getValue("w")
                    return BotReply("Rectangle", "Area = ${f(l * w)}, Perimeter = ${f(2 * (l + w))}", "A = l × w = ${f(l)} × ${f(w)} = ${f(l * w)}\nP = 2(l + w) = 2(${f(l + w)}) = ${f(2 * (l + w))}", "Geometry")
                }
                q.contains("parallelogram") && p["b"] != null && p["h"] != null -> {
                    val b = p.getValue("b"); val h = p.getValue("h")
                    return BotReply("Area of Parallelogram", "A = ${f(b * h)}", "Formula: A = b × h = ${f(b)} × ${f(h)} = ${f(b * h)}", "Geometry")
                }
                (q.contains("trapezoid") || q.contains("trapezium")) && p["a"] != null && p["b"] != null && p["h"] != null -> {
                    val a = p.getValue("a"); val b = p.getValue("b"); val h = p.getValue("h")
                    val area = 0.5 * (a + b) * h
                    return BotReply("Area of Trapezoid", "A = ${f(area)}", "Formula: A = ½(a + b) × h\n1. a + b = ${f(a + b)}\n2. 0.5 × ${f(a + b)} × ${f(h)} = ${f(area)}", "Geometry")
                }
                q.contains("rhombus") && p["d1"] != null && p["d2"] != null -> {
                    val d1 = p.getValue("d1"); val d2 = p.getValue("d2")
                    return BotReply("Area of Rhombus", "A = ${f(0.5 * d1 * d2)}", "Formula: A = ½ × d₁ × d₂ = 0.5 × ${f(d1)} × ${f(d2)} = ${f(0.5 * d1 * d2)}", "Geometry")
                }
                q.contains("triangle") && p["a"] != null && p["b"] != null && p["c"] != null -> {
                    val a = p.getValue("a"); val b = p.getValue("b"); val c = p.getValue("c")
                    val s = (a + b + c) / 2.0
                    val inner = s * (s - a) * (s - b) * (s - c)
                    if (inner < 0) return BotReply("Invalid Triangle", "These side lengths do not satisfy the triangle inequality.", badge = "Geometry")
                    val area = sqrt(inner)
                    return BotReply("Heron's Formula", "A = ${f(area)}", "1. s = (${f(a)} + ${f(b)} + ${f(c)}) / 2 = ${f(s)}\n2. A = √(${f(s)}×${f(s - a)}×${f(s - b)}×${f(s - c)})\n3. A = √${f(inner)} = ${f(area)}", "Geometry")
                }
                q.contains("triangle") && p["b"] != null && p["h"] != null -> {
                    val b = p.getValue("b"); val h = p.getValue("h")
                    return BotReply("Area of Triangle", "A = ${f(0.5 * b * h)}", "Formula: A = ½ × b × h\nStep: 0.5 × ${f(b)} × ${f(h)} = ${f(0.5 * b * h)}", "Geometry")
                }
                q.contains("pythagoras") && p["a"] != null && p["b"] != null -> {
                    val a = p.getValue("a"); val b = p.getValue("b")
                    val c = sqrt(a * a + b * b)
                    return BotReply("Pythagorean Theorem", "c = ${f(c)}", "Formula: c = √(a² + b²)\n1. a² + b² = ${f(a * a)} + ${f(b * b)} = ${f(a * a + b * b)}\n2. c = √${f(a * a + b * b)} = ${f(c)}", "Geometry")
                }
                q.contains("pythagoras") && p["c"] != null && p["a"] != null -> {
                    val c = p.getValue("c"); val a = p.getValue("a")
                    if (c < a) return BotReply("Invalid Right Triangle", "Hypotenuse c must be ≥ leg a.", badge = "Geometry")
                    val b = sqrt(c * c - a * a)
                    return BotReply("Pythagorean Theorem (Find b)", "b = ${f(b)}", "Formula: b = √(c² − a²)\n1. c² − a² = ${f(c * c)} − ${f(a * a)} = ${f(c * c - a * a)}\n2. b = ${f(b)}", "Geometry")
                }
                Regex("""\b(ap|arithmetic progression)\b""").containsMatchIn(q) && p["a"] != null && p["d"] != null && p["n"] != null -> {
                    val a = p.getValue("a"); val d = p.getValue("d"); val n = p.getValue("n")
                    val an = a + (n - 1) * d
                    val sn = (n / 2.0) * (2 * a + (n - 1) * d)
                    return BotReply("Arithmetic Progression (AP)", "aₙ = ${f(an)},  Sₙ = ${f(sn)}", "1. aₙ = a + (n − 1)d = ${f(a)} + ${f(n - 1)}×${f(d)} = ${f(an)}\n2. Sₙ = n/2 × (a + aₙ) = ${f(n / 2.0)} × ${f(a + an)} = ${f(sn)}", "Series")
                }
                Regex("""\b(gp|geometric progression)\b""").containsMatchIn(q) && p["a"] != null && p["r"] != null && p["n"] != null -> {
                    val a = p.getValue("a"); val r = p.getValue("r"); val n = p.getValue("n")
                    val an = a * r.pow(n - 1)
                    val sn = if (abs(r - 1.0) < 1e-12) a * n else a * (r.pow(n) - 1) / (r - 1)
                    return BotReply("Geometric Progression (GP)", "aₙ = ${f(an)},  Sₙ = ${f(sn)}", "1. aₙ = a·rⁿ⁻¹ = ${f(a)} × ${f(r)}^${f(n - 1)} = ${f(an)}\n2. Sₙ = ${f(sn)}", "Series")
                }
                (q.contains("simple interest") || Regex("""\bsi\b""").containsMatchIn(q)) && p["p"] != null && p["r"] != null && p["t"] != null -> {
                    val pr = p.getValue("p"); val r = p.getValue("r"); val t = p.getValue("t")
                    val si = (pr * r * t) / 100.0
                    return BotReply("Simple Interest", "SI = ${f(si)} (Total = ${f(pr + si)})", "Formula: SI = (P × R × T) / 100\n1. ${f(pr)} × ${f(r)} × ${f(t)} = ${f(pr * r * t)}\n2. ÷ 100 = ${f(si)}\n3. Amount = ${f(pr)} + ${f(si)} = ${f(pr + si)}", "Finance")
                }
                (q.contains("compound interest") || Regex("""\bci\b""").containsMatchIn(q)) && p["p"] != null && p["r"] != null && p["t"] != null -> {
                    val pr = p.getValue("p"); val r = p.getValue("r"); val t = p.getValue("t")
                    val amount = pr * (1.0 + r / 100.0).pow(t)
                    val ci = amount - pr
                    return BotReply("Compound Interest", "CI = ${f(ci)} (Amount = ${f(amount)})", "Formula: A = P(1 + R/100)^T\n1. 1 + ${f(r)}/100 = ${f(1 + r / 100.0)}\n2. A = ${f(pr)} × (${f(1 + r / 100.0)})^${f(t)} = ${f(amount)}\n3. CI = A − P = ${f(ci)}", "Finance")
                }
                p["cp"] != null && p["sp"] != null -> {
                    val cp = p.getValue("cp"); val sp = p.getValue("sp")
                    val diff = sp - cp
                    val pct = if (cp != 0.0) (abs(diff) / cp) * 100.0 else 0.0
                    val kind = if (diff >= 0) "Profit" else "Loss"
                    return BotReply("$kind: ${f(abs(diff))}", "$kind = ${f(abs(diff))} (${f(pct)}%)", "1. SP − CP = ${f(sp)} − ${f(cp)} = ${f(diff)}\n2. $kind% = (${f(abs(diff))} / ${f(cp)}) × 100 = ${f(pct)}%", "Finance")
                }
                p["mp"] != null && p["d"] != null -> {
                    val mp = p.getValue("mp"); val d = p.getValue("d")
                    val disc = mp * d / 100.0
                    val sp = mp - disc
                    return BotReply("Discount Price: ${f(sp)}", "Discount = ${f(disc)}, Final Price = ${f(sp)}", "1. Discount = MP × D% / 100 = ${f(mp)} × ${f(d)} / 100 = ${f(disc)}\n2. Selling Price = ${f(mp)} − ${f(disc)} = ${f(sp)}", "Finance")
                }
                (q.contains("ohm") || q.contains("voltage") || q.contains("current") || q.contains("resistance")) -> {
                    when {
                        p["i"] != null && p["r"] != null -> {
                            val v = p.getValue("i") * p.getValue("r")
                            return BotReply("Ohm's Law (Find V)", "V = ${f(v)} Volts", "V = I × R = ${f(p.getValue("i"))} × ${f(p.getValue("r"))} = ${f(v)} V", "Physics")
                        }
                        p["v"] != null && p["r"] != null && p.getValue("r") != 0.0 -> {
                            val i = p.getValue("v") / p.getValue("r")
                            return BotReply("Ohm's Law (Find I)", "I = ${f(i)} Amps", "I = V / R = ${f(p.getValue("v"))} / ${f(p.getValue("r"))} = ${f(i)} A", "Physics")
                        }
                        p["v"] != null && p["i"] != null && p.getValue("i") != 0.0 -> {
                            val r = p.getValue("v") / p.getValue("i")
                            return BotReply("Ohm's Law (Find R)", "R = ${f(r)} Ω", "R = V / I = ${f(p.getValue("v"))} / ${f(p.getValue("i"))} = ${f(r)} Ω", "Physics")
                        }
                    }
                }
                q.contains("speed") && p["d"] != null && p["t"] != null && p.getValue("t") != 0.0 -> {
                    val d = p.getValue("d"); val t = p.getValue("t")
                    return BotReply("Speed", "v = ${f(d / t)}", "v = d / t = ${f(d)} / ${f(t)} = ${f(d / t)}", "Physics")
                }
                q.contains("force") && p["m"] != null && p["a"] != null -> {
                    val m = p.getValue("m"); val a = p.getValue("a")
                    return BotReply("Force", "F = ${f(m * a)} N", "F = m × a = ${f(m)} × ${f(a)} = ${f(m * a)} N", "Physics")
                }
                q.contains("work") && p["f"] != null && p["d"] != null -> {
                    val force = p.getValue("f"); val d = p.getValue("d")
                    return BotReply("Work Done", "W = ${f(force * d)} J", "W = F × d = ${f(force)} × ${f(d)} = ${f(force * d)} J", "Physics")
                }
                q.contains("power") && p["w"] != null && p["t"] != null && p.getValue("t") != 0.0 -> {
                    val w = p.getValue("w"); val t = p.getValue("t")
                    return BotReply("Power", "P = ${f(w / t)} W", "P = W / t = ${f(w)} / ${f(t)} = ${f(w / t)} W", "Physics")
                }
                q.contains("kinetic energy") && p["m"] != null && p["v"] != null -> {
                    val m = p.getValue("m"); val v = p.getValue("v")
                    val ke = 0.5 * m * v * v
                    return BotReply("Kinetic Energy", "KE = ${f(ke)} J", "KE = ½mv² = 0.5 × ${f(m)} × ${f(v)}² = ${f(ke)} J", "Physics")
                }
                q.contains("potential energy") && p["m"] != null && p["h"] != null -> {
                    val m = p.getValue("m"); val h = p.getValue("h"); val g = p["g"] ?: 9.8
                    val pe = m * g * h
                    return BotReply("Potential Energy", "PE = ${f(pe)} J", "PE = mgh = ${f(m)} × ${f(g)} × ${f(h)} = ${f(pe)} J", "Physics")
                }
                q.contains("density") && p["m"] != null && p["v"] != null && p.getValue("v") != 0.0 -> {
                    val m = p.getValue("m"); val v = p.getValue("v")
                    return BotReply("Density", "ρ = ${f(m / v)}", "ρ = m / V = ${f(m)} / ${f(v)} = ${f(m / v)}", "Physics")
                }
                q.contains("pressure") && p["f"] != null && p["a"] != null && p.getValue("a") != 0.0 -> {
                    val force = p.getValue("f"); val a = p.getValue("a")
                    return BotReply("Pressure", "P = ${f(force / a)} Pa", "P = F / A = ${f(force)} / ${f(a)} = ${f(force / a)} Pa", "Physics")
                }
                q.contains("bmi") && p["w"] != null && p["h"] != null && p.getValue("h") > 0.0 -> {
                    val w = p.getValue("w"); val h = p.getValue("h")
                    val bmi = w / (h * h)
                    val label = when {
                        bmi < 18.5 -> "Underweight"
                        bmi < 25.0 -> "Normal"
                        bmi < 30.0 -> "Overweight"
                        else -> "Obese"
                    }
                    return BotReply("BMI: ${f(bmi)} ($label)", "BMI = ${f(bmi)} ($label)", "Formula: BMI = w / h²\n1. h² = ${f(h)}² = ${f(h * h)}\n2. BMI = ${f(w)} / ${f(h * h)} = ${f(bmi)}", "Health")
                }
            }
        }

        if (Regex("""\b(all formulas|list formulas|formulas)\b""").containsMatchIn(q)) {
            val summary = catalog.joinToString("\n") { "• ${it.title}: ${it.formula.lineSequence().first()}" }
            return BotReply(
                title = "Formula Library (${catalog.size} built-in)",
                body = "Ask any formula name or pass numbers like 'area of circle radius 7' or 'simple interest p=1000 r=5 t=2'.",
                detailBox = summary,
                badge = "Formulas",
            )
        }

        for (item in catalog) {
            if (item.names.any { q.contains(it) }) {
                return BotReply(
                    title = "${item.title} (${item.category})",
                    body = item.rule,
                    detailBox = "Formula:\n${item.formula}\n\nTry: ${item.exampleQuery}",
                    badge = "Formula",
                )
            }
        }
        return null
    }

    private fun solveCoordinateProblem(q: String): BotReply? {
        if (!Regex("""\b(distance|midpoint|slope|gradient)\b""").containsMatchIn(q)) return null
        val pts = Regex("""\(\s*(-?\d+(?:\.\d+)?)\s*,\s*(-?\d+(?:\.\d+)?)\s*\)""").findAll(q).toList()
        if (pts.size < 2) return null
        val x1 = pts[0].groupValues[1].toDoubleOrNull() ?: return null
        val y1 = pts[0].groupValues[2].toDoubleOrNull() ?: return null
        val x2 = pts[1].groupValues[1].toDoubleOrNull() ?: return null
        val y2 = pts[1].groupValues[2].toDoubleOrNull() ?: return null

        return when {
            q.contains("midpoint") -> {
                val mx = (x1 + x2) / 2.0
                val my = (y1 + y2) / 2.0
                BotReply("Midpoint", "M = (${f(mx)}, ${f(my)})", "Formula: M = ((x₁+x₂)/2, (y₁+y₂)/2)\n1. (${f(x1)} + ${f(x2)}) / 2 = ${f(mx)}\n2. (${f(y1)} + ${f(y2)}) / 2 = ${f(my)}", "Coordinate")
            }
            q.contains("slope") || q.contains("gradient") -> {
                val dx = x2 - x1; val dy = y2 - y1
                if (abs(dx) < 1e-12) {
                    BotReply("Slope", "Undefined (vertical line)", "Δx = 0 → slope = Δy / 0 (undefined)", "Coordinate")
                } else {
                    BotReply("Slope", "m = ${f(dy / dx)}", "Formula: m = (y₂ − y₁) / (x₂ − x₁)\nStep: (${f(y2)} − ${f(y1)}) / (${f(x2)} − ${f(x1)}) = ${f(dy)} / ${f(dx)} = ${f(dy / dx)}", "Coordinate")
                }
            }
            else -> {
                val dx = x2 - x1; val dy = y2 - y1
                val d = sqrt(dx * dx + dy * dy)
                BotReply("Distance Formula", "d = ${f(d)}", "Formula: d = √((x₂ − x₁)² + (y₂ − y₁)²)\n1. Δx = ${f(dx)}, Δy = ${f(dy)}\n2. d = √(${f(dx * dx)} + ${f(dy * dy)}) = √${f(dx * dx + dy * dy)} = ${f(d)}", "Coordinate")
            }
        }
    }

    private operator fun String.get(sub: String): Boolean = this.contains(sub)
}
