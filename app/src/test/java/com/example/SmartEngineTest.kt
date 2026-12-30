package com.example

import com.example.engine.AlgebraEngine
import com.example.engine.DateTimeEngine
import com.example.engine.FormulaEngine
import com.example.engine.SmartMathEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SmartEngineTest {
    @Test
    fun unicodeMultiplicationDivisionAndPowersWork() {
        val mul = SmartMathEngine.trySolve("6×6")
        assertNotNull(mul)
        assertEquals("Result: 36", mul!!.title)
        assertTrue(mul.detailBox.contains("6 × 6 = 36"))

        val asciiX = SmartMathEngine.trySolve("7 x 8")
        assertNotNull(asciiX)
        assertEquals("Result: 56", asciiX!!.title)

        val div = SmartMathEngine.trySolve("144÷12")
        assertNotNull(div)
        assertEquals("Result: 12", div!!.title)

        val sub = SmartMathEngine.trySolve("25−9")
        assertNotNull(sub)
        assertEquals("Result: 16", sub!!.title)

        val sq = SmartMathEngine.trySolve("5²")
        assertNotNull(sq)
        assertEquals("Result: 25", sq!!.title)

        val pemdas = SmartMathEngine.trySolve("(2 + 3) × 4 − 6 ÷ 2")
        assertNotNull(pemdas)
        assertEquals("Result: 17", pemdas!!.title)
        assertTrue(pemdas.detailBox.contains("Step-by-step:"))

        val trig = SmartMathEngine.trySolve("sin 30 + cos 60")
        assertNotNull(trig)
        assertEquals("Result: 1", trig!!.title)

        val pctAdd = SmartMathEngine.trySolve("100 + 20%")
        assertNotNull(pctAdd)
        assertEquals("Result: 120", pctAdd!!.title)

        val nepaliOp = SmartMathEngine.trySolve("10 jod 5 guna 2")
        assertNotNull(nepaliOp)
        assertEquals("Result: 20", nepaliOp!!.title)
    }

    @Test
    fun rootsStatsNumberTheoryAndUnitsWork() {
        val root3 = SmartMathEngine.trySolve("root of 3")
        assertNotNull(root3)
        assertTrue(root3!!.body.contains("1.732"))

        val revRoot = SmartMathEngine.trySolve("9 root")
        assertNotNull(revRoot)
        assertTrue(revRoot!!.body.contains("3"))

        val stats = SmartMathEngine.trySolve("mean of 10, 20, 30, 40")
        assertNotNull(stats)
        assertTrue(stats!!.body.contains("25"))

        val comb = SmartMathEngine.trySolve("5C2")
        assertNotNull(comb)
        assertTrue(comb!!.body.contains("10"))

        val data = SmartMathEngine.trySolve("1024 mb to gb")
        assertNotNull(data)
        assertTrue(data!!.body.contains("1 GB"))

        val temp = SmartMathEngine.trySolve("100 c to f")
        assertNotNull(temp)
        assertTrue(temp!!.body.contains("212"))

        val gcd = SmartMathEngine.trySolve("gcd 48, 18")
        assertNotNull(gcd)
        assertTrue(gcd!!.body.contains("6"))
        assertTrue(gcd.detailBox.contains("Euclidean"))

        val pf = SmartMathEngine.trySolve("prime factors of 60")
        assertNotNull(pf)
        assertTrue(pf!!.body.contains("2 × 2 × 3 × 5"))
    }

    @Test
    fun algebraSolversAndIdentitiesWork() {
        val linear = AlgebraEngine.trySolve("2x + 4 = 10")
        assertNotNull(linear)
        assertEquals("x = 3", linear!!.body)
        assertTrue(linear.detailBox.contains("Check:"))

        val parens = AlgebraEngine.trySolve("2(x + 3) = 14")
        assertNotNull(parens)
        assertEquals("x = 4", parens!!.body)

        val anyVar = AlgebraEngine.trySolve("3y - 5 = 16")
        assertNotNull(anyVar)
        assertEquals("y = 7", anyVar!!.body)

        val quad = AlgebraEngine.trySolve("x^2 - 5x + 6 = 0")
        assertNotNull(quad)
        assertTrue(quad!!.body.contains("3") && quad.body.contains("2"))
        assertTrue(quad.detailBox.contains("Discriminant"))

        val system = AlgebraEngine.trySolve("x + y = 10, x - y = 4")
        assertNotNull(system)
        assertTrue(system!!.body.contains("x = 7") && system.body.contains("y = 3"))

        val expand = AlgebraEngine.trySolve("(x + 3)^2")
        assertNotNull(expand)
        assertTrue(expand!!.body.contains("6x") && expand.body.contains("9"))

        val factor = AlgebraEngine.trySolve("factor x^2 - 9")
        assertNotNull(factor)
        assertTrue(factor!!.body.contains("(x − 3)(x + 3)"))

        val identity = AlgebraEngine.trySolve("(a+b)^2")
        assertNotNull(identity)
        assertTrue(identity!!.detailBox.contains("a² + 2ab + b²"))

        val deriv = AlgebraEngine.trySolve("derivative of 3x^2 + 5x - 2")
        assertNotNull(deriv)
        assertTrue(deriv!!.body.contains("6x") && deriv.body.contains("5"))

        val integ = AlgebraEngine.trySolve("integrate 6x^2 + 4x")
        assertNotNull(integ)
        assertTrue(integ!!.body.contains("2x³") && integ.body.contains("+ C"))

        val simp = AlgebraEngine.trySolve("simplify 3x + 5 + 2x - 3")
        assertNotNull(simp)
        assertEquals("5x + 2", simp!!.body)
    }

    @Test
    fun formulasWithNaturalLanguageAndNepaliDigitsWork() {
        val circleNatural = FormulaEngine.trySolve("area of circle radius 7")
        assertNotNull(circleNatural)
        assertTrue(circleNatural!!.body.contains("153.93"))

        val si = FormulaEngine.trySolve("simple interest p=1000 r=5 t=2")
        assertNotNull(si)
        assertTrue(si!!.body.contains("100"))

        val profit = FormulaEngine.trySolve("cp=100 sp=125")
        assertNotNull(profit)
        assertTrue(profit!!.body.contains("25%"))

        val cube = FormulaEngine.trySolve("volume of cube s=4")
        assertNotNull(cube)
        assertTrue(cube!!.body.contains("64"))

        val dist = FormulaEngine.trySolve("distance (1,2) and (4,6)")
        assertNotNull(dist)
        assertTrue(dist!!.body.contains("5"))

        val heron = FormulaEngine.trySolve("triangle a=3 b=4 c=5")
        assertNotNull(heron)
        assertTrue(heron!!.body.contains("6"))

        val ohm = FormulaEngine.trySolve("ohm's law v=20 r=10")
        assertNotNull(ohm)
        assertTrue(ohm!!.body.contains("2 Amps"))

        val ap = FormulaEngine.trySolve("ap a=2 d=3 n=10")
        assertNotNull(ap)
        assertTrue(ap!!.body.contains("29") && ap.body.contains("155"))

        val bmi = FormulaEngine.trySolve("bmi w=70 h=1.75")
        assertNotNull(bmi)
        assertTrue(bmi!!.body.contains("Normal"))

        assertEquals("२०८३", DateTimeEngine.toNepaliDigits(2083))
    }

    @Test
    fun worldKnowledgePacksAndCountriesWork() {
        val countries = com.example.data.WorldCountriesData.all
        assertTrue("Expected >= 190 countries, got ${countries.size}", countries.size >= 190)

        val bhutan = com.example.data.WorldCountriesData.lookup("capital of bhutan")
        assertNotNull(bhutan)
        assertTrue(bhutan!!.body.contains("Thimphu"))
        assertTrue(bhutan.detailBox.isEmpty())

        val asia = com.example.data.WorldCountriesData.lookup("countries in south asia")
        assertNotNull(asia)
        assertTrue(asia!!.body.contains("Nepal"))

        val shortcut = com.example.data.WorldKnowledgePacks.lookupDirect("ctrl + c")
        assertNotNull(shortcut)
        assertTrue(shortcut!!.body.contains("Copy"))

        val shortcutTypo = com.example.data.WorldKnowledgePacks.lookupDirect("crtl+s")
        assertNotNull(shortcutTypo)
        assertTrue(shortcutTypo!!.body.contains("Save"))

        val tri = com.example.data.WorldKnowledgePacks.lookupDirect("types of triangle")
        assertNotNull(tri)
        assertTrue(tri!!.body.contains("Equilateral") && tri.body.contains("Scalene"))

        val shapes3d = com.example.data.WorldKnowledgePacks.lookupDirect("3d shapes")
        assertNotNull(shapes3d)
        assertTrue(shapes3d!!.body.contains("Cube") && shapes3d.body.contains("Sphere"))

        val spots = com.example.data.WorldKnowledgePacks.lookupDirect("famous spots")
        assertNotNull(spots)
        assertTrue(spots!!.detailBox.contains("Taj Mahal"))

        val people = com.example.data.WorldKnowledgePacks.lookupDirect("famous people")
        assertNotNull(people)
        assertTrue(people!!.detailBox.contains("Einstein"))

        val weights = com.example.data.WorldKnowledgePacks.lookupDirect("object weights")
        assertNotNull(weights)
        assertTrue(weights!!.body.contains("Earth"))
    }

    @Test
    fun historyScienceDistancesAndIntentFixWork() {
        val everest = com.example.data.WorldHistoryAndSciencePack.lookupDirect("where is my everest")
        assertNotNull(everest)
        assertTrue(everest!!.body.contains("Nepal"))
        assertTrue(everest.body.contains("Tibet") || everest.body.contains("Solukhumbu"))
        assertTrue(!everest.body.contains("Tenzing") && !everest.body.contains("Pasang"))

        val sunEarth = com.example.data.WorldHistoryAndSciencePack.lookupDirect("distance between sun and earth")
        assertNotNull(sunEarth)
        assertTrue(sunEarth!!.body.contains("149.6 million km"))

        val earthSunRev = com.example.data.WorldHistoryAndSciencePack.lookupDirect("how far is earth from sun")
        assertNotNull(earthSunRev)
        assertTrue(earthSunRev!!.body.contains("149.6 million km"))

        val nepalHist = com.example.data.WorldHistoryAndSciencePack.lookupDirect("history of nepal")
        assertNotNull(nepalHist)
        assertTrue(nepalHist!!.body.contains("Prithvi Narayan Shah") || nepalHist.detailBox.contains("Prithvi Narayan Shah"))

        val worldHist = com.example.data.WorldHistoryAndSciencePack.lookupDirect("history of world")
        assertNotNull(worldHist)
        assertTrue(worldHist!!.body.contains("Industrial") || worldHist.detailBox.contains("Industrial"))

        val sciProblems = com.example.data.WorldHistoryAndSciencePack.lookupDirect("science problems and solutions")
        assertNotNull(sciProblems)
        assertTrue(sciProblems!!.body.contains("Climate Change") || sciProblems.detailBox.contains("Climate Change"))

        val histPeople = com.example.data.WorldHistoryAndSciencePack.lookupDirect("historical persons")
        assertNotNull(histPeople)
        assertTrue(
            histPeople!!.body.contains("Araniko") ||
                histPeople.detailBox.contains("Araniko") ||
                histPeople.body.contains("Ashoka") ||
                histPeople.detailBox.contains("Ashoka"),
        )

        val seeded = com.example.data.SeedKnowledge.toEntities()
        assertTrue("Expected non-empty seed entities", seeded.isNotEmpty())
        assertTrue(seeded.all { it.question.isNotBlank() && it.answer.isNotBlank() && it.category.isNotBlank() })
        val categories = seeded.map { it.category }.toSet()
        assertTrue(categories.contains("Distances"))
        assertTrue(categories.contains("SciTech"))
        assertTrue(categories.contains("Nepal History"))
        assertTrue(categories.contains("World History"))
        assertTrue(categories.contains("History People"))
    }

    @Test
    fun universeDynamicLogicGlobalFiguresEssaysNumbersAndLanguagesWork() {
        // 1. Universe distance facts + dynamic pair calculator
        val sunEarthFact = com.example.data.WorldHistoryAndSciencePack.lookupDirect("fact of distance between sun and earth")
        assertNotNull(sunEarthFact)
        assertTrue(sunEarthFact!!.body.contains("149.6 million km"))
        assertTrue(sunEarthFact.detailBox.contains("Perihelion") && sunEarthFact.detailBox.contains("171 years"))

        val marsJupiter = com.example.data.WorldHistoryAndSciencePack.lookupDirect("distance between mars and jupiter")
        assertNotNull(marsJupiter)
        assertTrue(marsJupiter!!.detailBox.contains("Closest:") && marsJupiter.detailBox.contains("Farthest:"))

        // 2. Logic puzzle & out-of-the-box solver
        val eqSym = com.example.engine.LogicPuzzleEngine.trySolve("if a=b then b=?")
        assertNotNull(eqSym)
        assertTrue(eqSym!!.title.contains("b = a"))

        val eqTrans = com.example.engine.LogicPuzzleEngine.trySolve("if a=b and b=c then a=?")
        assertNotNull(eqTrans)
        assertTrue(eqTrans!!.title.contains("c"))

        val sub = com.example.engine.LogicPuzzleEngine.trySolve("if a=5 and b=a+3 then b=?")
        assertNotNull(sub)
        assertTrue(sub!!.title.contains("8"))

        val riddle = com.example.engine.LogicPuzzleEngine.trySolve("which is heavier 1 kg iron or 1 kg cotton")
        assertNotNull(riddle)
        assertTrue(riddle!!.title.contains("1 kg"))

        val seq = com.example.engine.LogicPuzzleEngine.trySolve("2, 4, 8, 16, ?")
        assertNotNull(seq)
        assertTrue(seq!!.title.contains("32"))

        val clock = com.example.engine.LogicPuzzleEngine.trySolve("angle between clock hands at 3:30")
        assertNotNull(clock)
        assertTrue(clock!!.title.contains("75"))

        // 3. Global figures (Sai Baba, Mahatma Gandhi typo)
        val sai = com.example.data.GlobalFiguresPack.lookupDirect("who is sai baba")
        assertNotNull(sai)
        assertTrue(sai!!.detailBox.contains("Sabka Malik Ek"))

        val gandhi = com.example.data.GlobalFiguresPack.lookupDirect("facts about mamtma gandi")
        assertNotNull(gandhi)
        assertTrue(gandhi!!.title.contains("Mahatma Gandhi") && gandhi.detailBox.contains("Dandi Salt March"))

        // 4. Essay writer (small object, education, and 40,000-word limit cap)
        val eduEssay = com.example.engine.EssayEngine.tryWrite("write essay on importance of education in 600 words")
        assertNotNull(eduEssay)
        val eduWords = eduEssay!!.body.trim().split(Regex("""\s+""")).size
        assertTrue("Expected ~600 words, got $eduWords", eduWords in 550..620)

        val bigEssay = com.example.engine.EssayEngine.tryWrite("essay on ant in 40000 words")
        assertNotNull(bigEssay)
        val bigWords = bigEssay!!.body.trim().split(Regex("""\s+""")).size
        assertTrue("Expected near 40,000 words, got $bigWords", bigWords in 39000..40000)

        // 5. Numbers (prime, composite / "components", analyze, table)
        val primes = com.example.engine.NumberTheoryEngine.trySolve("prime numbers 1 to 100")
        assertNotNull(primes)
        assertTrue(primes!!.title.contains("25 found"))

        val comps = com.example.engine.NumberTheoryEngine.trySolve("components numbers 1 to 100")
        assertNotNull(comps)
        assertTrue(comps!!.title.contains("74 found"))

        val checkPrime = com.example.engine.NumberTheoryEngine.trySolve("is 97 prime")
        assertNotNull(checkPrime)
        assertTrue(checkPrime!!.body.contains("PRIME"))

        val analyze28 = com.example.engine.NumberTheoryEngine.trySolve("analyze 28")
        assertNotNull(analyze28)
        assertTrue(analyze28!!.detailBox.contains("Perfect") && analyze28.detailBox.contains("XXVIII"))

        // 6. Alphabets & Languages
        val npAlpha = com.example.data.AlphabetAndLanguagesPack.lookupDirect("nepali alphabet")
        assertNotNull(npAlpha)
        assertTrue(npAlpha!!.detailBox.contains("क") && npAlpha.detailBox.contains("ज्ञ"))

        val morse = com.example.data.AlphabetAndLanguagesPack.lookupDirect("morse code SOS")
        assertNotNull(morse)
        assertEquals("... --- ...", morse!!.body)

        val langs = com.example.data.AlphabetAndLanguagesPack.lookupDirect("all languages in world")
        assertNotNull(langs)
        assertTrue(langs!!.detailBox.contains("Nepali") && langs.detailBox.contains("Japanese"))

        val categories = com.example.data.SeedKnowledge.toEntities().map { it.category }.toSet()
        assertTrue(categories.contains("Global Figures"))
        assertTrue(categories.contains("Logic"))
        assertTrue(categories.contains("Numbers"))
        assertTrue(categories.contains("Languages"))
    }

    @Test
    fun definitionsGrammarCodingTyposAndFocusedAnswersWork() {
        // 1. Typo & broken sentence normalization
        assertEquals(
            "write essay on cow in simple words 200 words",
            com.example.engine.SmartInputNormalizer.normalize("wrte essy on cow in simpl words 200 words"),
        )
        assertEquals(
            "what is the capital of india",
            com.example.engine.SmartInputNormalizer.normalize("wht is the captial of inida"),
        )
        assertEquals(
            "shortcut of paste",
            com.example.engine.SmartInputNormalizer.normalize("shorcut of pste"),
        )

        // 2. Focused country capital answer (NO whole country dump!)
        val indiaCap = com.example.data.WorldCountriesData.lookup(
            com.example.engine.SmartInputNormalizer.normalize("wht is the captial of inida"),
        )
        assertNotNull(indiaCap)
        assertEquals("Capital of India", indiaCap!!.title)
        assertEquals("The capital of India is New Delhi.", indiaCap.body)
        assertTrue("Expected empty detailBox for focused capital query", indiaCap.detailBox.isEmpty())

        // 3. Focused action-to-shortcut answer ("shortcut of paste" -> ONLY Ctrl + V!)
        val pasteKey = com.example.data.WorldKnowledgePacks.lookupDirect(
            com.example.engine.SmartInputNormalizer.normalize("shorcut of pste"),
        )
        assertNotNull(pasteKey)
        assertTrue(pasteKey!!.title.contains("Ctrl + V"))
        assertTrue(!pasteKey.body.contains("Ctrl + S"))

        // 4. Core science definitions (sound, heat, light, electricity...)
        val sound = com.example.data.DefinitionsGrammarAndCodingPack.lookupDirect("what is sound")
        assertNotNull(sound)
        assertTrue(sound!!.body.contains("vibrating") && sound.detailBox.contains("343 m/s"))

        val heat = com.example.data.DefinitionsGrammarAndCodingPack.lookupDirect("what is heat")
        assertNotNull(heat)
        assertTrue(heat!!.body.contains("thermal energy") && heat.detailBox.contains("Conduction"))

        // 5. Detailed English grammar
        val grammar = com.example.data.DefinitionsGrammarAndCodingPack.lookupDirect("english grammar")
        assertNotNull(grammar)
        assertTrue(grammar!!.detailBox.contains("12 Tenses") && grammar.detailBox.contains("Passive Voice"))

        val tenses = com.example.data.DefinitionsGrammarAndCodingPack.lookupDirect("all tenses")
        assertNotNull(tenses)
        assertTrue(tenses!!.detailBox.contains("PRESENT:") && tenses.detailBox.contains("PAST:") && tenses.detailBox.contains("FUTURE:"))

        // 6. Coding guides (HTML, JavaScript, Python, Kotlin, SQL)
        val js = com.example.data.DefinitionsGrammarAndCodingPack.lookupDirect(
            com.example.engine.SmartInputNormalizer.normalize("wht is javascrpt"),
        )
        assertNotNull(js)
        assertTrue(js!!.title.contains("JavaScript") && js.detailBox.contains("const greet"))

        val html = com.example.data.DefinitionsGrammarAndCodingPack.lookupDirect("html")
        assertNotNull(html)
        assertTrue(html!!.detailBox.contains("<!DOCTYPE html>"))

        // 7. Simple-words essay with typos & custom word count
        val simpleNorm = com.example.engine.SmartInputNormalizer.normalize("wrte eassy on rain in simpl words 180 words")
        val simpleEssay = com.example.engine.EssayEngine.tryWrite(simpleNorm)
        assertNotNull(simpleEssay)
        assertTrue(simpleEssay!!.badge.contains("Simple"))
        val simpleCount = simpleEssay.body.trim().split(Regex("""\s+""")).size
        assertTrue("Expected ~180 words, got $simpleCount", simpleCount in 160..190)

        // 8. Smart conversational / test-knowledge response
        val smartReply = com.example.engine.SmartInputNormalizer.smartConversationReply(
            "test your knowledge",
            com.example.engine.SmartInputNormalizer.normalize("test your knowledge"),
        )
        assertNotNull(smartReply)
        assertTrue(smartReply!!.title.contains("Challenge"))

        // 9. Seed includes Coding
        val cats = com.example.data.SeedKnowledge.toEntities().map { it.category }.toSet()
        assertTrue(cats.contains("Coding"))
    }

    @Test
    fun nationalSymbolsReligionsAndMicroTo40kEssaysWork() {
        // 1. All 195 country symbols loaded & exact focused responses
        assertTrue("Expected >= 190 symbol rows", com.example.data.CountrySymbolsData.all.size >= 190)

        val npAnthem = com.example.data.CountrySymbolsData.lookupDirect(
            com.example.engine.SmartInputNormalizer.normalize("natinal anthm of nepal"),
        )
        assertNotNull(npAnthem)
        assertTrue(npAnthem!!.body.contains("Sayaun Thunga Phool Ka"))
        assertTrue(npAnthem.detailBox.isEmpty())

        val inAnimal = com.example.data.CountrySymbolsData.lookupDirect("national animal of india")
        assertNotNull(inAnimal)
        assertEquals("Bengal Tiger", inAnimal!!.body)

        val usBird = com.example.data.CountrySymbolsData.lookupDirect("national bird of usa")
        assertNotNull(usBird)
        assertEquals("Bald Eagle", usBird!!.body)

        val jpAll = com.example.data.CountrySymbolsData.lookupDirect("national symbols of japan")
        assertNotNull(jpAll)
        assertTrue(jpAll!!.body.contains("Kimigayo") && jpAll.detailBox.contains("Sakura"))

        // 2. World religions, main books, and moral stories
        val allRel = com.example.data.WorldReligionsPack.lookupDirect("all religions")
        assertNotNull(allRel)
        assertTrue(allRel!!.detailBox.contains("Hinduism") && allRel.detailBox.contains("Kirat"))

        val islamBook = com.example.data.WorldReligionsPack.lookupDirect("holy book of islam")
        assertNotNull(islamBook)
        assertTrue(islamBook!!.body.contains("Quran"))
        assertTrue(islamBook.detailBox.isEmpty())

        val budStory = com.example.data.WorldReligionsPack.lookupDirect("story of buddhism")
        assertNotNull(budStory)
        assertTrue(budStory!!.title.contains("Mustard Seed"))

        val kirat = com.example.data.WorldReligionsPack.lookupDirect("kirat mundhum")
        assertNotNull(kirat)
        assertTrue(kirat!!.body.contains("Mundhum"))

        // 3. Essays from 10 words up to 40k shorthand + G-Chat & developer Ramesh Khanal (King Rk)
        val tinyEssay = com.example.engine.EssayEngine.tryWrite("write essay on g-chat in 10 words")
        assertNotNull(tinyEssay)
        val tinyWords = tinyEssay!!.body.trim().split(Regex("""\s+""")).size
        assertTrue("Expected 10 words, got $tinyWords", tinyWords in 9..10)
        assertTrue(tinyEssay.body.contains("G-Chat"))

        val devEssay = com.example.engine.EssayEngine.tryWrite("essay on g-chat developer in 150 words")
        assertNotNull(devEssay)
        assertTrue(devEssay!!.body.contains("Ramesh Khanal") && devEssay.body.contains("King Rk"))

        val kEssay = com.example.engine.EssayEngine.tryWrite("essay on cow in 2k words")
        assertNotNull(kEssay)
        val kWords = kEssay!!.body.trim().split(Regex("""\s+""")).size
        assertTrue("Expected ~2000 words, got $kWords", kWords in 1900..2020)

        val maxEssay = com.example.engine.EssayEngine.tryWrite("essay on ant in 40k words")
        assertNotNull(maxEssay)
        val maxWords = maxEssay!!.body.trim().split(Regex("""\s+""")).size
        assertTrue("Expected near 40,000 words, got $maxWords", maxWords in 39000..40000)

        // 4. Seed v6 includes National Symbols & Religions
        val cats = com.example.data.SeedKnowledge.toEntities().map { it.category }.toSet()
        assertTrue(cats.contains("National Symbols"))
        assertTrue(cats.contains("Religions"))
    }

    @Test
    fun nepalDetailedVoicePackWorks() {
        val tellAbout = com.example.data.NepalDetailedPack.lookupDirect("tell me about nepal")
        assertNotNull(tellAbout)
        assertTrue(tellAbout!!.body.contains("Sagarmatha") && tellAbout.body.contains("Lumbini"))
        assertTrue(tellAbout.body.contains("Sayaun Thunga Phool Ka"))

        val sayDetails = com.example.data.NepalDetailedPack.lookupDirect("say about nepal in details")
        assertNotNull(sayDetails)
        assertEquals("About Nepal — Full Overview", sayDetails!!.title)

        val provinces = com.example.data.NepalDetailedPack.lookupDirect("provinces of nepal")
        assertNotNull(provinces)
        assertTrue(provinces!!.body.contains("Gandaki") && provinces.body.contains("Pokhara"))

        val flag = com.example.data.NepalDetailedPack.lookupDirect("flag of nepal")
        assertNotNull(flag)
        assertTrue(flag!!.body.contains("triangles") && flag.body.contains("Moon"))

        val festivals = com.example.data.NepalDetailedPack.lookupDirect("festivals of nepal")
        assertNotNull(festivals)
        assertTrue(festivals!!.body.contains("Dashain") && festivals.body.contains("Tihar"))

        val rivers = com.example.data.NepalDetailedPack.lookupDirect("rivers and lakes of nepal")
        assertNotNull(rivers)
        assertTrue(rivers!!.body.contains("Rara") && rivers.body.contains("Karnali"))

        val food = com.example.data.NepalDetailedPack.lookupDirect("food of nepal")
        assertNotNull(food)
        assertTrue(food!!.body.contains("Dal Bhat") && food.body.contains("Momo"))

        val unesco = com.example.data.NepalDetailedPack.lookupDirect("unesco sites of nepal")
        assertNotNull(unesco)
        assertTrue(unesco!!.body.contains("Chitwan") && unesco.body.contains("Lumbini"))

        val heroes = com.example.data.NepalDetailedPack.lookupDirect("national heroes of nepal")
        assertNotNull(heroes)
        assertTrue(heroes!!.body.contains("Bhanubhakta") && heroes.body.contains("Araniko"))

        // Ensure essay/capital/anthem queries are NOT hijacked
        assertEquals(null, com.example.data.NepalDetailedPack.lookupDirect("capital of nepal"))
        assertEquals(null, com.example.data.NepalDetailedPack.lookupDirect("national anthem of nepal"))
        assertEquals(null, com.example.data.NepalDetailedPack.lookupDirect("write essay on nepal"))

        // Seed v7 includes "about nepal in detail"
        val seedQuestions = com.example.data.SeedKnowledge.toEntities().map { it.question }.toSet()
        assertTrue(seedQuestions.contains("about nepal in detail"))
    }
}

