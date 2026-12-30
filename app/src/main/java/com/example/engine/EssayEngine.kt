package com.example.engine

import com.example.data.CountrySymbolsData
import com.example.data.GlobalFiguresPack
import com.example.data.WorldCountriesData
import com.example.data.WorldHistoryAndSciencePack
import com.example.data.WorldReligionsPack
import java.util.Locale

/**
 * Offline long-form essay generator supporting ANY small-to-big living or non-living
 * object, place, person, G-Chat, G-Chat developer, or abstract topic with ANY target
 * length from 10 words up to 40,000 words (including "40k" / "5k" shorthand).
 */
object EssayEngine {
    const val MIN_WORDS = 10
    const val MAX_WORDS = 40_000
    const val DEFAULT_WORDS = 550

    private enum class Domain {
        G_CHAT_AND_DEV,
        LIVING_CREATURE,
        PLANT_NATURE,
        NON_LIVING_OBJECT,
        COSMIC_EARTH,
        ABSTRACT_EDUCATION,
        PLACE_PERSON,
    }

    private val triggerRegex = Regex(
        """\b(?:write\s+(?:me\s+)?(?:a\s+|an\s+)?)?(?:\d+(?:\.\d+)?k?\s*[- ]?words?\s+)?(?:essay|composition|article|paragraph|speech|report)\s+(?:on|about|for|of)\s+(.+)""",
        RegexOption.IGNORE_CASE,
    )

    private val altTriggerRegex = Regex(
        """^(?:write|compose|generate)\s+(?:a\s+|an\s+)?(?:long|short|detailed|full)?\s*(?:\d+(?:\.\d+)?k?\s*[- ]?words?\s+)?(?:essay|composition|article|paragraph|speech)\s+(.+)""",
        RegexOption.IGNORE_CASE,
    )

    // Catch "write 20 words about dog", "describe g-chat in 50 words", "write 1k words on nepal"
    private val countAboutRegex = Regex(
        """^(?:write|describe|explain|tell me about)\s+(?:in\s+)?(\d[\d,]*(?:\.\d+)?k?)\s*[- ]?words?\s+(?:on|about|for|of)\s+(.+)""",
        RegexOption.IGNORE_CASE,
    )

    private val tailCountRegex = Regex(
        """^(?:write|describe|compose)\s+(?:about\s+)?(.+?)\s+in\s+(\d[\d,]*(?:\.\d+)?k?)\s*[- ]?words?\s*$""",
        RegexOption.IGNORE_CASE,
    )

    fun tryWrite(rawInput: String): BotReply? {
        val trimmed = rawInput.trim()
        val tailMatch = countAboutRegex.find(trimmed)
        val tailEndMatch = tailCountRegex.find(trimmed)
        val match = triggerRegex.find(trimmed) ?: altTriggerRegex.find(trimmed)

        val tail = when {
            match != null -> match.groupValues[1].trim()
            tailMatch != null -> tailMatch.groupValues[2].trim()
            tailEndMatch != null -> tailEndMatch.groupValues[1].trim()
            else -> return null
        }

        // Extract requested word count (supports "40000", "40,000", "40k", "1.5k", "10 words")
        val wordCountMatch = Regex("""(\d[\d,]*(?:\.\d+)?)(k)?\s*[- ]?words?""", RegexOption.IGNORE_CASE).find(trimmed)
        val rawRequested: Int? = wordCountMatch?.let { m ->
            val num = m.groupValues[1].replace(",", "").toDoubleOrNull() ?: return@let null
            val mult = if (m.groupValues[2].equals("k", ignoreCase = true)) 1000.0 else 1.0
            (num * mult).toInt()
        }
        val isShort = Regex("""\bshort\s+essay\b""", RegexOption.IGNORE_CASE).containsMatchIn(trimmed)
        val isLong = Regex("""\b(long|detailed|full)\s+essay\b""", RegexOption.IGNORE_CASE).containsMatchIn(trimmed)
        val isSimple = Regex("""\b(simple words?|easy words?|simple english|easy english|for kids|simple way|simple language|very simple|basic words?)\b""", RegexOption.IGNORE_CASE).containsMatchIn(trimmed)

        val wasClamped = rawRequested != null && rawRequested > MAX_WORDS
        val targetWords = when {
            rawRequested != null -> rawRequested.coerceIn(MIN_WORDS, MAX_WORDS)
            isShort -> 200
            isLong -> 1500
            isSimple -> 250
            else -> DEFAULT_WORDS
        }

        // Clean topic phrase
        var topic = tail
            .replace(Regex("""\bin\s+(?:very\s+)?(?:simple|easy|basic)\s+(?:words?|english|language|way)\b""", RegexOption.IGNORE_CASE), "")
            .replace(Regex("""\b(?:very\s+)?(?:simple|easy|basic)\s+(?:words?|english|language|way)\b""", RegexOption.IGNORE_CASE), "")
            .replace(Regex("""\bfor\s+(?:kids|children|beginners|class\s*\d+)\b""", RegexOption.IGNORE_CASE), "")
            .replace(Regex("""\bin\s+\d[\d,]*(?:\.\d+)?k?\s*[- ]?words?\b""", RegexOption.IGNORE_CASE), "")
            .replace(Regex("""\bof\s+\d[\d,]*(?:\.\d+)?k?\s*[- ]?words?\b""", RegexOption.IGNORE_CASE), "")
            .replace(Regex("""\b\d[\d,]*(?:\.\d+)?k?\s*[- ]?words?\b""", RegexOption.IGNORE_CASE), "")
            .replace(Regex("""\blimit\b""", RegexOption.IGNORE_CASE), "")
            .replace(Regex("""^(?:the\s+|a\s+|an\s+)?"""), "")
            .trim(' ', '.', ',', '?', '!', ':', '-', '"')
            .replace(Regex("""\s+"""), " ")

        if (topic.isBlank()) topic = "the importance of education"

        val displayTopic = titleCase(topic)
        val domain = classifyTopic(topic.lowercase(Locale.US))
        val embeddedFact = lookupEmbeddedFact(topic)

        val essayText = if (targetWords <= 99) {
            buildMicroEssay(displayTopic, domain, targetWords, isSimple, embeddedFact)
        } else if (isSimple) {
            buildSimpleEssay(displayTopic, domain, targetWords, embeddedFact)
        } else {
            buildEssay(displayTopic, domain, targetWords, embeddedFact)
        }
        val actualWords = countWords(essayText)
        val readingMin = (actualWords / 200).coerceAtLeast(1)

        val modeLabel = when {
            targetWords <= 99 -> "Ultra-Short"
            isSimple -> "Simple English"
            else -> "Detailed Essay"
        }
        val clampNote = if (wasClamped) " (capped at max 40,000-word limit)" else ""
        val meta = "Topic: $displayTopic | Style: $modeLabel | Words: ${"%,d".format(Locale.US, actualWords)}$clampNote | Est. read: ~$readingMin min"

        return BotReply(
            title = "Essay: $displayTopic (${"%,d".format(Locale.US, actualWords)} words)",
            body = essayText,
            detailBox = meta,
            badge = if (isSimple) "Simple • ${"%,d".format(Locale.US, actualWords)}w" else "Essay • ${"%,d".format(Locale.US, actualWords)}w",
        )
    }

    private fun classifyTopic(t: String): Domain = when {
        Regex("""\b(g-chat|gchat|global chat|ramesh khanal|ramesh|king rk|g-chat developer|gchat developer|your developer|app developer)\b""").containsMatchIn(t) ->
            Domain.G_CHAT_AND_DEV
        Regex("""\b(sun|moon|earth|mars|jupiter|saturn|venus|mercury|uranus|neptune|pluto|star|stars|galaxy|milky way|andromeda|universe|space|planet|black hole|comet|nebula|atmosphere|ocean|sea|mountain|everest|himalaya|river|rain|cloud|sky|wind|volcano|earthquake|climate)\b""").containsMatchIn(t) ->
            Domain.COSMIC_EARTH
        Regex("""\b(cow|dog|cat|lion|tiger|elephant|horse|goat|buffalo|yak|bird|sparrow|eagle|peacock|crow|pigeon|fish|whale|shark|dolphin|ant|bee|butterfly|spider|mosquito|fly|worm|insect|frog|snake|turtle|rabbit|deer|monkey|human|animal|living|creature|danphe|monal|snow leopard|rhino|panda)\b""").containsMatchIn(t) ->
            Domain.LIVING_CREATURE
        Regex("""\b(tree|trees|plant|plants|flower|rose|lotus|rhododendron|lali gurans|forest|grass|leaf|leaves|seed|fruit|apple|mango|banana|rice|wheat|banyan|bamboo|wood|garden|crop|nature|soil|agriculture)\b""").containsMatchIn(t) ->
            Domain.PLANT_NATURE
        Regex("""\b(education|school|teacher|student|learning|knowledge|discipline|time|honesty|truth|friendship|love|peace|health|happiness|poverty|freedom|democracy|patriotism|unity|hard work|success|confidence|internet|ai|artificial intelligence|science|technology|sports|music|art|reading|library|family|mother|father|respect|morality|environment|pollution|plastic|cybersecurity|economy|culture|tradition|festival|dashain|tihar|life|mind|brain)\b""").containsMatchIn(t) ->
            Domain.ABSTRACT_EDUCATION
        WorldCountriesData.lookup(t) != null || GlobalFiguresPack.lookupDirect(t) != null || WorldReligionsPack.lookupDirect(t) != null ->
            Domain.PLACE_PERSON
        else ->
            Domain.NON_LIVING_OBJECT
    }

    private fun lookupEmbeddedFact(topic: String): String? {
        if (Regex("""\b(g-chat|gchat|global chat|ramesh khanal|king rk|developer)\b""", RegexOption.IGNORE_CASE).containsMatchIn(topic)) {
            return "G-Chat (Global Chat) is a lightweight 100% offline smart Android chatbot developed by Ramesh Khanal (Nep-hop artist King Rk from Kapilvastu, Nepal; first rap: Madhe Raat), powered by SQLite FTS4 and built-in math, logic, coding, grammar, and essay engines."
        }
        WorldReligionsPack.lookupDirect(topic)?.let { return "${it.title}: ${it.body.replace("\n", " ")}" }
        WorldCountriesData.lookup(topic)?.let {
            val sym = CountrySymbolsData.lookupDirect("national symbols of $topic")
            val symNote = sym?.let { s -> " ${s.body}; ${s.detailBox.replace("\n", ", ")}" } ?: ""
            return "${it.title}: ${it.body}$symNote"
        }
        GlobalFiguresPack.lookupDirect(topic)?.let { return "${it.title}: ${it.body}" }
        WorldHistoryAndSciencePack.lookupDirect("fact of $topic")?.let { return "${it.title}: ${it.body}" }
        return null
    }

    private fun buildEssay(
        topic: String,
        domain: Domain,
        targetWords: Int,
        embeddedFact: String?,
    ): String {
        val chapters = mutableListOf<Pair<String, List<String>>>()
        val lower = topic.lowercase(Locale.US)

        // Core tailored paragraphs by domain
        chapters.add("1. Introduction" to introParagraphs(topic, lower, domain, embeddedFact))
        chapters.add("2. Nature, Structure, and Core Characteristics" to natureParagraphs(topic, lower, domain))
        chapters.add("3. Role in Everyday Life and Human Progress" to roleParagraphs(topic, lower, domain))
        chapters.add("4. Historical and Cultural Significance" to historyParagraphs(topic, lower, domain))
        chapters.add("5. Scientific, Environmental, and Global Perspectives" to scienceParagraphs(topic, lower, domain))
        chapters.add("6. Challenges, Responsibilities, and Future Outlook" to futureParagraphs(topic, lower, domain))
        chapters.add("7. Conclusion" to conclusionParagraphs(topic, lower, domain))

        val out = StringBuilder()
        var currentWords = 0

        if (targetWords <= 260) {
            // Concise single-pass essay
            val intro = chapters.first().second.first()
            val body = chapters[2].second.first()
            val conc = chapters.last().second.first()
            val compact = "$topic\n\n$intro\n\n$body\n\n$conc"
            return trimToWordLimit(compact, targetWords)
        }

        // Write core chapters up to ~80% of target or full core
        val coreReserve = if (targetWords > 1400) 140 else 0
        for ((heading, paras) in chapters.dropLast(1)) {
            if (currentWords >= targetWords - coreReserve) break
            out.append(heading).append("\n")
            for (p in paras) {
                if (currentWords >= targetWords - coreReserve) break
                out.append(p).append("\n\n")
                currentWords += countWords(p) + 1
            }
        }

        // If user requested a longer essay (up to 40,000 words!), expand with rich distinct thematic sections
        val expansionThemes = buildExpansionBank(topic, lower, domain)
        var chapterNo = 7
        var themeIdx = 0
        var pass = 1
        while (currentWords < targetWords - 140) {
            val (baseTitle, generators) = expansionThemes[themeIdx % expansionThemes.size]
            val sectionTitle = if (pass == 1) {
                "$chapterNo. $baseTitle"
            } else {
                "$chapterNo. $baseTitle — Perspective $pass"
            }
            out.append(sectionTitle).append("\n")
            currentWords += countWords(sectionTitle)
            for (gen in generators) {
                if (currentWords >= targetWords - 140) break
                val para = gen(pass)
                out.append(para).append("\n\n")
                currentWords += countWords(para)
            }
            chapterNo++
            themeIdx++
            if (themeIdx % expansionThemes.size == 0) pass++
        }

        // Final conclusion chapter
        val (concTitle, concParas) = chapters.last()
        val finalHeading = "${chapterNo}. ${concTitle.substringAfter(". ")}"
        out.append(finalHeading).append("\n")
        for (p in concParas) {
            if (currentWords >= targetWords + 40) break
            out.append(p).append("\n\n")
            currentWords += countWords(p)
        }

        return trimToWordLimit(out.toString().trim(), targetWords)
    }

    private fun buildSimpleEssay(
        topic: String,
        domain: Domain,
        targetWords: Int,
        embeddedFact: String?,
    ): String {
        val l = topic.lowercase(Locale.US)
        val factSentence = if (!embeddedFact.isNullOrBlank()) " One good fact is: $embeddedFact." else ""
        val blocks = when (domain) {
            Domain.LIVING_CREATURE -> listOf(
                "$topic is a living thing. We can see $l in nature and learn many things from it.$factSentence Every living thing has its own place on Earth.",
                "$topic eats food, grows, and moves to stay safe. Even a small living thing does useful work for nature. It helps keep the world clean and balanced.",
                "We should be kind to $l and never hurt it without a reason. When we care for animals and small creatures, our whole world becomes happier and healthier.",
            )
            Domain.PLANT_NATURE -> listOf(
                "$topic is a gift of nature. It grows from the soil using water, air, and sunlight.$factSentence Plants and trees make fresh air for us to breathe.",
                "Without green plants like $l, life on Earth would be very hard. They give us food, shade, rain, and beauty every day.",
                "We should plant more trees, save water, and keep our land clean. Taking care of $l means taking care of our future.",
            )
            Domain.ABSTRACT_EDUCATION -> listOf(
                "$topic is very important in our life. It helps us grow into good, smart, and happy people.$factSentence Every child and adult needs it to do well.",
                "With $l, we learn how to think clearly, solve problems, and help our family and country. It opens doors to good work and better living.",
                "Good habits take a little time every day. When we practice $l with honesty and patience, we build a bright and peaceful future for all.",
            )
            Domain.COSMIC_EARTH -> listOf(
                "$topic is a big and amazing part of our world and sky.$factSentence It helps us see how wonderful nature and space really are.",
                "People have watched and studied $l for a very long time. Science helps us learn simple facts about how it moves, shines, or changes.",
                "When we learn about $l, we love our planet even more. We should protect Earth so it stays safe for everyone.",
            )
            else -> listOf(
                "$topic is a very useful thing in our daily life.$factSentence Even if it is small or does not breathe, it helps us in many easy ways.",
                "We use $l at home, at school, or at work. People make and keep it carefully so it lasts a long time and stays safe to use.",
                "We should never waste good things. Taking good care of $l saves money, saves nature, and makes our everyday life better.",
            )
        }

        val extraSimple = listOf(
            "Let us think more about $l. It teaches us to notice small things around us. Good learners always ask simple questions like why and how.",
            "At home, parents and elders share good stories about $l. At school, teachers help students read, write, and talk about $l clearly.",
            "Every small step helps. If we stay clean, kind, and curious each day, we can use $l in the best way for ourselves and our friends.",
            "Nature and life are full of good lessons. Looking closely at $l helps us stay thankful for what we have today.",
            "People in towns and villages all care about $l in their own way. Sharing simple knowledge makes every home stronger and wiser.",
            "In short, $l is truly special. Keep learning, keep asking questions, and always try to do good for the world.",
        )

        val sb = StringBuilder()
        sb.append("$topic (Simple Words)\n\n")
        var words = countWords(sb.toString())
        for (p in blocks) {
            if (words >= targetWords) break
            sb.append(p).append("\n\n")
            words += countWords(p)
        }
        var idx = 0
        while (words < targetWords) {
            val p = extraSimple[idx % extraSimple.size]
            sb.append(p).append("\n\n")
            words += countWords(p)
            idx++
        }
        return trimToWordLimit(sb.toString().trim(), targetWords)
    }

    private fun buildMicroEssay(
        topic: String,
        domain: Domain,
        targetWords: Int,
        isSimple: Boolean,
        embeddedFact: String?,
    ): String {
        val l = topic.lowercase(Locale.US)
        val base = when {
            domain == Domain.G_CHAT_AND_DEV ->
                "G-Chat (Global Chat) is a fast, lightweight, offline smart chatbot built by Ramesh Khanal (King Rk) from Kapilvastu, Nepal. It answers math, logic, essays, coding, history, countries, religions, and daily questions without internet using SQLite FTS4."
            !embeddedFact.isNullOrBlank() -> embeddedFact
            isSimple ->
                "$topic is very useful and special in our world. It helps people learn, grow, and live better every day. When we care for $l and use it wisely, our whole life becomes bright, safe, and happy."
            else ->
                "$topic plays a meaningful role in life, nature, and human progress. Studying $l carefully deepens our understanding, inspires curiosity, and reminds us to care responsibly for our world and future generations."
        }
        val extra = " By learning more about $l and sharing knowledge kindly with others, every person can contribute to a wiser, cleaner, and more peaceful future for everyone around them."
        val text = buildString {
            append(base)
            while (countWords(toString()) < targetWords) {
                append(extra)
            }
        }
        return trimToWordLimit(text, targetWords)
    }

    private fun introParagraphs(t: String, l: String, d: Domain, fact: String?): List<String> {
        val fLine = if (!fact.isNullOrBlank()) " A key verified reference notes: $fact." else ""
        return when (d) {
            Domain.G_CHAT_AND_DEV -> listOf(
                "$t represents a creative vision of accessible, privacy-respecting technology built for everyone — even in places without steady internet access. Developed by Ramesh Khanal, also known as Nep-hop artist King Rk from Kapilvastu, Nepal (whose first rap is Madhe Raat), G-Chat (Global Chat) proves that a compact native Android app can carry extraordinary offline intelligence.$fLine",
                "Instead of relying on giant multi-gigabyte cloud models or constant Wi-Fi, G-Chat unites structured Kotlin engines, SQLite FTS4 full-text indexing, mathematical and logical solvers, encyclopedic knowledge packs, and user-teachable memory inside a tiny footprint built to run smoothly across Android 9 through 17.",
            )
            Domain.ABSTRACT_EDUCATION -> listOf(
                "$t stands among the most transformative foundations of individual growth and collective civilization. Across generations, societies that prioritize $l consistently achieve higher literacy, stronger economic stability, deeper social harmony, and greater resilience when facing unexpected crises.$fLine",
                "Unlike temporary trends that fade within a single decade, $t shapes how people think, question, cooperate, and solve real-world problems. Understanding its full meaning invites us to look beyond narrow short-term outcomes and recognize how deeply it guides human dignity and future opportunity.",
            )
            Domain.LIVING_CREATURE -> listOf(
                "In the vast web of life on Earth, $t holds a remarkable and irreplaceable place. Whether observed up close in a backyard or studied across distant habitats, every living organism—including $l—reflects millions of years of adaptation, survival, and ecological balance.$fLine",
                "Examining $t closely teaches us that size never measures importance. Even the smallest creature performs vital work inside ecosystems, while larger species help regulate landscapes, support human communities, and inspire wonder in science, art, and culture.",
            )
            Domain.PLANT_NATURE -> listOf(
                "Life on our planet depends silently and continuously upon the green kingdom, and $t is a vivid example of nature's generosity. Through roots, stems, leaves, and seeds, $l connects soil, water, air, and sunlight into the energy that sustains countless living beings.$fLine",
                "From purifying the atmosphere and conserving groundwater to supplying food, shelter, medicine, and beauty, $t reminds humanity that genuine prosperity grows only when we respect and protect the natural world around us.",
            )
            Domain.COSMIC_EARTH -> listOf(
                "Few subjects awaken curiosity and humility as powerfully as $t. Studying $l expands our sense of scale—revealing physical laws, vast distances, dramatic cycles, and delicate conditions that make Earth habitable inside an extraordinary universe.$fLine",
                "Since ancient civilizations first watched the skies and traced rivers, mountains, and oceans, people have asked how $l came to be and how it affects our survival. Modern science continues uncovering astonishing answers while opening new frontiers for discovery.",
            )
            Domain.PLACE_PERSON -> listOf(
                "$t occupies an enduring chapter in human memory, geography, and shared history. To study $l is to encounter stories of ambition, culture, heritage, resilience, and transformation that reach far beyond a single border or era.$fLine",
                "By examining the defining qualities, milestones, and lasting contributions connected with $t, readers gain clearer insight into how past decisions shape modern communities and inspire future generations.",
            )
            Domain.NON_LIVING_OBJECT -> listOf(
                "Everyday life is quietly supported by countless non-living objects, and $t illustrates how even the simplest thing can carry remarkable utility, design, and meaning. Though $l possesses no heartbeat or breath, it serves human intention and reflects ingenuity across generations.$fLine",
                "When we pause to look carefully at $t—from its raw materials and craftsmanship to its role in homes, classrooms, workplaces, and industries—we discover that nothing truly useful is ever ordinary.",
            )
        }
    }

    private fun natureParagraphs(t: String, l: String, d: Domain): List<String> = when (d) {
        Domain.LIVING_CREATURE -> listOf(
            "Biologically, $t exhibits specialized structures adapted precisely to its environment. Its body systems coordinate movement, sensory perception, nourishment, and reproduction so efficiently that scientists often study creatures like $l for inspiration in robotics, medicine, and engineering.",
            "Behaviorally, $t responds dynamically to light, temperature, seasons, food availability, and safety. Observing how $l interacts with others of its kind—and with surrounding species—highlights cooperation, instinct, and survival strategies honed across nature.",
        )
        Domain.PLANT_NATURE -> listOf(
            "At the heart of $t lies photosynthesis, the remarkable natural process by which green pigments capture solar energy and convert carbon dioxide and water into organic nutrients while releasing fresh oxygen. This quiet chemical miracle powers ecosystems far beyond a single garden or forest.",
            "Every physical part of $t serves a coordinated function: roots anchor and absorb minerals, transport vessels carry fluids upward and downward, and protective surfaces conserve moisture under changing weather patterns.",
        )
        Domain.COSMIC_EARTH -> listOf(
            "The physical nature of $t is governed by universal laws of gravity, motion, thermodynamics, and electromagnetism. Careful measurement reveals measurable patterns—such as cycles, composition, energy transfer, and scale—that help researchers model both past evolution and future behavior.",
            "Compared with ordinary human proportions, $t demonstrates extraordinary contrasts in temperature, pressure, mass, or distance, reminding us how delicately balanced our everyday environment really is.",
        )
        Domain.ABSTRACT_EDUCATION -> listOf(
            "The defining quality of $t is that it operates simultaneously at personal, social, and institutional levels. Personally, it cultivates awareness, judgment, and character; socially, it builds trust and cooperation; institutionally, it strengthens families, schools, and governance.",
            "True mastery of $t requires more than memorizing rules or repeating slogans. It demands steady practice, honest reflection, openness to feedback, and the courage to apply principles consistently even when circumstances grow difficult.",
        )
        else -> listOf(
            "Structurally, $t demonstrates how material properties—such as strength, weight, texture, shape, durability, and conductivity—determine practical performance. Good design aligns form with purpose so that $l can be handled safely, efficiently, and reliably.",
            "Whether manufactured in modern factories, shaped by skilled artisans, or formed naturally over time, $t reflects a thoughtful sequence of selection, refinement, testing, and quality control.",
        )
    }

    private fun roleParagraphs(t: String, l: String, d: Domain): List<String> = when (d) {
        Domain.ABSTRACT_EDUCATION -> listOf(
            "In everyday life, $t empowers individuals to make informed choices regarding health, careers, finances, relationships, and civic duties. Communities anchored in strong $l adapt more rapidly to technological change and reduce inequality across generations.",
            "Economic research consistently shows that investing in $l yields some of the highest long-term returns available to any nation, turning raw human potential into innovation, entrepreneurship, healthcare improvements, and responsible leadership.",
        )
        else -> listOf(
            "Within daily routines, $t contributes value that is often felt most clearly when it is absent. Across households, schools, farms, offices, and public spaces, $l supports productivity, comfort, learning, safety, or emotional well-being.",
            "When communities combine practical knowledge about $t with thoughtful stewardship, it becomes a bridge between ordinary habits and long-term progress—saving effort, reducing waste, and unlocking creative possibilities.",
        )
    }

    private fun historyParagraphs(t: String, l: String, d: Domain): List<String> = listOf(
        "Historically, humanity's relationship with $t has evolved alongside tools, trade routes, languages, and scientific breakthroughs. Earlier generations understood $l largely through direct observation and oral tradition, passing practical lessons from elders to youth.",
        "In literature, folklore, festivals, and visual arts, $t frequently appears as a symbol connecting material reality with deeper human values—such as patience, beauty, curiosity, gratitude, protection, or perseverance.",
    )

    private fun scienceParagraphs(t: String, l: String, d: Domain): List<String> = listOf(
        "Modern science examines $t through systematic observation, controlled measurement, and reproducible evidence. Each new instrument—from microscopes and sensors to satellites and offline computing tools—sharpens our understanding of how $l interacts with larger systems.",
        "From an environmental standpoint, every object, habit, and institution leaves a footprint in energy, water, materials, and land. Evaluating $t responsibly means asking how its benefits can be maximized while minimizing pollution, waste, and long-term ecological harm.",
    )

    private fun futureParagraphs(t: String, l: String, d: Domain): List<String> = listOf(
        "Looking ahead, the main challenges surrounding $t involve sustainability, equitable access, responsible stewardship, and continuous education. Rapid population growth, climate shifts, and fast-moving technology demand wiser planning rather than short-term exploitation.",
        "Practical solutions already exist: combining traditional wisdom with clean innovation, encouraging lifelong curiosity, improving durability and recycling, and empowering young people to protect and improve the systems connected to $l.",
    )

    private fun conclusionParagraphs(t: String, l: String, d: Domain): List<String> = listOf(
        "In conclusion, $t proves that careful attention transforms the familiar into the profound. Whether tiny or vast, living or non-living, physical or abstract, $l connects meaningfully with human life, natural balance, and shared progress.",
        "By studying $t thoughtfully, caring for it responsibly, and sharing accurate knowledge with others, we honor both the wisdom of the past and the promise of generations yet to come.",
    )

    private fun buildExpansionBank(t: String, l: String, d: Domain): List<Pair<String, List<(Int) -> String>>> {
        val lenses = listOf(
            "Analytical Framework & Key Dimensions" to listOf<(Int) -> String>(
                { p -> "A deeper examination of $t (lens $p) separates surface impressions from structural truth. First, we ask what essential function $l serves in its immediate environment. Second, we trace the inputs required to sustain or produce it. Third, we measure both intended outcomes and subtle side effects that emerge over months, years, or decades." },
                { p -> "Evaluating $t through qualitative and quantitative indicators reveals balance points often missed in casual conversation. Where measurement clarifies efficiency, scale, and reliability, qualitative reflection highlights ethics, beauty, fairness, and human satisfaction (iteration $p)." },
                { p -> "Students and researchers studying $l benefit from breaking the subject into manageable components before reconnecting them into a holistic picture. Systems thinking demonstrates that changing one variable connected to $t frequently produces ripple effects elsewhere." },
            ),
            "Practical Applications in Schools, Homes, and Communities" to listOf(
                { p -> "Inside classrooms, $t becomes an engaging bridge between textbook theory and hands-on discovery. Teachers can invite learners to observe, sketch, categorize, measure, or debate how $l connects to mathematics, science, language, and social studies (study module $p)." },
                { p -> "At the household level, thoughtful habits around $t promote thrift, organization, care, and mutual respect. Children who witness elders treating resources and ideas attentively carry those constructive standards into adulthood." },
                { p -> "Across rural villages and bustling cities alike, sharing practical knowledge about $l lowers barriers and strengthens community self-reliance—ensuring progress remains inclusive rather than concentrated in a few places." },
            ),
            "Comparative Perspective Across Scale and Time" to listOf(
                { p -> "Placing $t side by side with contrasting examples sharpens comprehension. Compared with smaller items, it reveals greater coordination or complexity; compared with larger systems, it emphasizes precision, adaptability, and foundational necessity (comparison $p)." },
                { p -> "Over historical cycles, attitudes toward $l shift dramatically: what one century overlooks, a later century often treasures as vital. Examining how priorities change trains the mind to judge modern trends with calmer perspective." },
                { p -> "Global exchange accelerates both opportunity and responsibility. Lessons learned in one country regarding $t can be adapted respectfully to local climates, languages, and resources—including mountainous, coastal, and urban communities worldwide." },
            ),
            "Ethical Stewardship and Human Values" to listOf(
                { p -> "Knowledge about $t gains its noblest purpose when paired with character. Values such as honesty, compassion, moderation, patience, and accountability determine whether human interaction with $l creates lasting harmony or avoidable harm (reflection $p)." },
                { p -> "In every generation, ethical stewardship asks a simple yet demanding question: will our choices today leave $t—and the world connected to it—stronger, cleaner, wiser, and fairer for those who follow us?" },
                { p -> "Constructive habits rarely require dramatic gestures alone. Small, consistent daily actions—repairing instead of discarding, verifying before sharing, listening before judging, and protecting the vulnerable—accumulate into remarkable transformation." },
            ),
            "Innovation, Technology, and Sustainable Design" to listOf(
                { p -> "Technological progress continuously opens new ways to study, improve, or complement $t. Digital tools, renewable energy, smart sensors, and offline educational resources widen access so even remote regions benefit without depending on fragile networks (frontier $p)." },
                { p -> "Yet wise innovation never chases novelty blindly. Designers and engineers should ask whether a new approach to $l genuinely improves durability, safety, affordability, privacy, and environmental sustainability compared with proven traditional methods." },
                { p -> "Long-term resilience grows from diversity of solutions: blending low-tech reliability with carefully tested modern breakthroughs ensures communities thrive even during disruptions." },
            ),
            "Economic and Social Impact" to listOf(
                { p -> "From an economic viewpoint, $t participates in networks of labor, craft, trade, maintenance, and knowledge exchange. Fair value chains ensure that people whose effort sustains $l receive dignity, safety, and equitable reward (analysis $p)." },
                { p -> "Social well-being depends on how equitably benefits are distributed. When education, infrastructure, and thoughtful policy support broad participation around $t, societies experience stronger cohesion and lower conflict." },
                { p -> "Investing patiently in long-term quality rather than disposable short-term profit strengthens both local livelihoods and national stability." },
            ),
            "Frequently Reflected Questions & Key Takeaways" to listOf(
                { p -> "Reflection $p: Why does a seemingly ordinary subject like $t deserve serious writing? Because clarity of thought begins with noticing what surrounds us every day. People who understand small truths thoroughly are far better prepared to navigate complex global challenges." },
                { p -> "Key takeaway A: Appreciate both the visible function and the hidden relationships sustaining $l. Key takeaway B: Verify facts carefully and maintain curiosity. Key takeaway C: Practice responsible habits that respect finite resources and future learners." },
                { p -> "By revisiting $t with fresh questions—what is it made of, how does it change, whom does it serve, and how can we improve its role—every reader becomes an active thinker rather than a passive observer." },
            ),
        )
        return lenses
    }

    private fun countWords(text: String): Int {
        if (text.isBlank()) return 0
        return text.trim().split(Regex("""\s+""")).size
    }

    private fun trimToWordLimit(text: String, maxWords: Int): String {
        val tokens = text.split(Regex("""(?<=\s)|(?=\s)"""))
        var words = 0
        val sb = StringBuilder()
        for (tok in tokens) {
            if (tok.isBlank()) {
                if (words < maxWords) sb.append(tok)
            } else {
                if (words >= maxWords) break
                sb.append(tok)
                words++
            }
        }
        return sb.toString().trim().let {
            if (it.endsWith(".") || it.endsWith("!") || it.endsWith("?")) it else "$it."
        }
    }

    private fun titleCase(s: String): String =
        s.split(" ").joinToString(" ") { w ->
            w.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.US) else it.toString() }
        }
}
