package com.example.data

import com.example.data.SeedKnowledge.SeedItem
import com.example.engine.BotReply
import java.util.Locale

/**
 * Offline encyclopedia of:
 * - English Alphabet (A–Z), Vowels/Consonants, NATO Phonetic, Morse Code (+ live encoder!)
 * - Nepali / Devanagari Alphabet (वर्णमाला: स्वर + व्यञ्जन)
 * - Major World Scripts (Greek α–ω, Cyrillic, Arabic, Hebrew, Hangul, Kana, Hanzi, Braille, etc.)
 * - 55+ Major World & Nepal Languages (family, script, speakers, region, Hello / Thank you)
 */
object AlphabetAndLanguagesPack {

    private val natoMap = mapOf(
        'A' to "Alpha", 'B' to "Bravo", 'C' to "Charlie", 'D' to "Delta", 'E' to "Echo",
        'F' to "Foxtrot", 'G' to "Golf", 'H' to "Hotel", 'I' to "India", 'J' to "Juliett",
        'K' to "Kilo", 'L' to "Lima", 'M' to "Mike", 'N' to "November", 'O' to "Oscar",
        'P' to "Papa", 'Q' to "Quebec", 'R' to "Romeo", 'S' to "Sierra", 'T' to "Tango",
        'U' to "Uniform", 'V' to "Victor", 'W' to "Whiskey", 'X' to "X-ray", 'Y' to "Yankee", 'Z' to "Zulu",
    )

    private val morseMap = mapOf(
        'A' to ".-", 'B' to "-...", 'C' to "-.-.", 'D' to "-..", 'E' to ".",
        'F' to "..-.", 'G' to "--.", 'H' to "....", 'I' to "..", 'J' to ".---",
        'K' to "-.-", 'L' to ".-..", 'M' to "--", 'N' to "-.", 'O' to "---",
        'P' to ".--.", 'Q' to "--.-", 'R' to ".-.", 'S' to "...", 'T' to "-",
        'U' to "..-", 'V' to "...-", 'W' to ".--", 'X' to "-..-", 'Y' to "-.--", 'Z' to "--..",
        '0' to "-----", '1' to ".----", '2' to "..---", '3' to "...--", '4' to "....-",
        '5' to ".....", '6' to "-....", '7' to "--...", '8' to "---..", '9' to "----.",
    )

    data class LangInfo(
        val name: String,
        val native: String,
        val family: String,
        val script: String,
        val speakers: String,
        val region: String,
        val hello: String,
        val thanks: String,
    )

    val languages: List<LangInfo> = listOf(
        LangInfo("English", "English", "Indo-European (Germanic)", "Latin", "~1.5B total", "UK, USA, Canada, Australia, Global", "Hello", "Thank you"),
        LangInfo("Mandarin Chinese", "普通话 (Pǔtōnghuà)", "Sino-Tibetan", "Hanzi (Chinese characters)", "~1.14B", "China, Taiwan, Singapore", "你好 (Nǐ hǎo)", "谢谢 (Xièxie)"),
        LangInfo("Hindi", "हिन्दी", "Indo-European (Indo-Aryan)", "Devanagari", "~609M", "India, Fiji, Nepal", "नमस्ते (Namaste)", "धन्यवाद (Dhanyavad)"),
        LangInfo("Spanish", "Español", "Indo-European (Romance)", "Latin", "~559M", "Spain, Latin America, USA", "Hola", "Gracias"),
        LangInfo("French", "Français", "Indo-European (Romance)", "Latin", "~310M", "France, Canada, Africa, Europe", "Bonjour", "Merci"),
        LangInfo("Arabic", "العربية", "Afro-Asiatic (Semitic)", "Arabic (right-to-left)", "~335M", "Middle East & North Africa", "مرحبا (Marhaba) / Salam", "شكراً (Shukran)"),
        LangInfo("Bengali", "বাংলা", "Indo-European (Indo-Aryan)", "Bengali", "~278M", "Bangladesh, India", "নমস্কার / আসসালামু আলাইকুম", "ধন্যবাদ (Dhonyobad)"),
        LangInfo("Portuguese", "Português", "Indo-European (Romance)", "Latin", "~264M", "Brazil, Portugal, Angola", "Olá", "Obrigado / Obrigada"),
        LangInfo("Russian", "Русский", "Indo-European (Slavic)", "Cyrillic", "~255M", "Russia, Eastern Europe, Central Asia", "Привет (Privet)", "Спасибо (Spasibo)"),
        LangInfo("Urdu", "اردو", "Indo-European (Indo-Aryan)", "Perso-Arabic (Nastaliq)", "~238M", "Pakistan, India, Nepal", "السلام علیکم (Salam)", "شکریہ (Shukriya)"),
        LangInfo("Indonesian", "Bahasa Indonesia", "Austronesian", "Latin", "~199M", "Indonesia", "Halo / Selamat", "Terima kasih"),
        LangInfo("German", "Deutsch", "Indo-European (Germanic)", "Latin", "~135M", "Germany, Austria, Switzerland", "Hallo", "Danke"),
        LangInfo("Japanese", "日本語 (Nihongo)", "Japonic", "Kanji, Hiragana & Katakana", "~123M", "Japan", "こんにちは (Konnichiwa)", "ありがとう (Arigatō)"),
        LangInfo("Swahili", "Kiswahili", "Niger-Congo (Bantu)", "Latin", "~100M+", "East Africa (Kenya, Tanzania)", "Jambo / Habari", "Asante"),
        LangInfo("Marathi", "मराठी", "Indo-European (Indo-Aryan)", "Devanagari", "~99M", "India (Maharashtra)", "नमस्कार (Namaskar)", "धन्यवाद"),
        LangInfo("Telugu", "తెలుగు", "Dravidian", "Telugu", "~96M", "India (Andhra, Telangana)", "నమస్కారం (Namaskaram)", "ధన్యవాదాలు"),
        LangInfo("Turkish", "Türkçe", "Turkic", "Latin", "~90M", "Turkey, Cyprus", "Merhaba", "Teşekkürler"),
        LangInfo("Tamil", "தமிழ்", "Dravidian", "Tamil", "~87M", "India, Sri Lanka, Singapore", "வணக்கம் (Vanakkam)", "நன்றி (Nandri)"),
        LangInfo("Vietnamese", "Tiếng Việt", "Austroasiatic", "Latin (Chữ Quốc ngữ)", "~85M", "Vietnam", "Xin chào", "Cảm ơn"),
        LangInfo("Korean", "한국어 (Hangugeo)", "Koreanic", "Hangul", "~81M", "South & North Korea", "안녕하세요 (Annyeonghaseyo)", "감사합니다 (Gamsahamnida)"),
        LangInfo("Italian", "Italiano", "Indo-European (Romance)", "Latin", "~68M", "Italy, Switzerland", "Ciao / Salve", "Grazie"),
        LangInfo("Thai", "ภาษาไทย", "Kra-Dai", "Thai", "~61M", "Thailand", "สวัสดี (Sawasdee)", "ขอบคุณ (Khob khun)"),
        LangInfo("Persian (Farsi)", "فارسی", "Indo-European (Iranian)", "Persian (Arabic script)", "~77M", "Iran, Afghanistan, Tajikistan", "سلام (Salam)", "ممنون (Mamnoon)"),
        LangInfo("Polish", "Polski", "Indo-European (Slavic)", "Latin", "~45M", "Poland", "Cześć", "Dziękuję"),
        LangInfo("Ukrainian", "Українська", "Indo-European (Slavic)", "Cyrillic", "~45M", "Ukraine", "Привіт (Pryvit)", "Дякую (Diakuiu)"),
        LangInfo("Malayalam", "മലയാളം", "Dravidian", "Malayalam", "~38M", "India (Kerala)", "നമസ്കാരം", "നന്ദി (Nandi)"),
        LangInfo("Kannada", "ಕನ್ನಡ", "Dravidian", "Kannada", "~59M", "India (Karnataka)", "ನಮಸ್ಕಾರ", "ಧನ್ಯವಾದಗಳು"),
        LangInfo("Gujarati", "ગુજરાતી", "Indo-European (Indo-Aryan)", "Gujarati", "~62M", "India (Gujarat)", "નમસ્તે", "આભાર (Aabhar)"),
        LangInfo("Punjabi", "ਪੰਜਾਬੀ / پنجابی", "Indo-European (Indo-Aryan)", "Gurmukhi / Shahmukhi", "~113M", "India, Pakistan", "ਸਤ ਸ੍ਰੀ ਅਕਾਲ", "ਧੰਨਵਾਦ"),
        LangInfo("Dutch", "Nederlands", "Indo-European (Germanic)", "Latin", "~25M", "Netherlands, Belgium", "Hallo", "Dank je"),
        LangInfo("Greek", "Ελληνικά", "Indo-European (Hellenic)", "Greek", "~13.5M", "Greece, Cyprus", "Γεια σου (Yia sou)", "Ευχαριστώ (Efcharisto)"),
        LangInfo("Hebrew", "עברית", "Afro-Asiatic (Semitic)", "Hebrew (right-to-left)", "~9M", "Israel", "שלום (Shalom)", "תודה (Toda)"),
        LangInfo("Swedish", "Svenska", "Indo-European (Germanic)", "Latin", "~13M", "Sweden, Finland", "Hej", "Tack"),
        LangInfo("Tagalog / Filipino", "Filipino", "Austronesian", "Latin", "~82M", "Philippines", "Kumusta", "Salamat"),
        LangInfo("Malay", "Bahasa Melayu", "Austronesian", "Latin", "~290M (w/ Indonesian)", "Malaysia, Brunei, Singapore", "Hai / Apa khabar", "Terima kasih"),
        LangInfo("Burmese", "မြန်မာစာ", "Sino-Tibetan", "Burmese", "~43M", "Myanmar", "မင်္ဂလာပါ (Mingalaba)", "ကျေးဇူးတင်ပါတယ်"),
        LangInfo("Tibetan", "བོད་སྐད", "Sino-Tibetan", "Tibetan", "~6M", "Tibet, Nepal Himalayas, Bhutan", "Tashi Delek", "Thuje che"),
        LangInfo("Dzongkha", "རྫོང་ཁ", "Sino-Tibetan", "Tibetan", "~0.7M", "Bhutan", "Kuzuzangpo la", "Kadrinchey la"),
        LangInfo("Sinhala", "සිංහල", "Indo-European (Indo-Aryan)", "Sinhala", "~17M", "Sri Lanka", "ආයුබෝවන් (Ayubowan)", "ස්තූතියි"),
        // === Major Languages of Nepal ===
        LangInfo("Nepali", "नेपाली", "Indo-European (Indo-Aryan)", "Devanagari", "~32M+ worldwide", "Nepal (national), India, Bhutan", "नमस्ते (Namaste)", "धन्यवाद (Dhanyabad)"),
        LangInfo("Maithili", "मैथिली", "Indo-European (Indo-Aryan)", "Devanagari / Tirhuta", "~34M", "Nepal (Madhesh), India (Bihar)", "प्रणाम / नमस्कार", "धन्यवाद"),
        LangInfo("Bhojpuri", "भोजपुरी", "Indo-European (Indo-Aryan)", "Devanagari", "~52M", "Nepal (Terai), India", "प्रणाम (Pranam)", "धन्यवाद"),
        LangInfo("Tharu", "थारु", "Indo-European (Indo-Aryan)", "Devanagari", "~1.7M+", "Nepal (Terai belt)", "राम राम / नमस्कार", "धन्यवाद"),
        LangInfo("Tamang", "तामाङ", "Sino-Tibetan", "Devanagari / Tamyig", "~1.4M+", "Nepal (hills)", "लासो फ्याफुल्ला (Laso Phyaphulla)", "थुजेछे"),
        LangInfo("Nepal Bhasa (Newari)", "नेपाल भाषा", "Sino-Tibetan", "Devanagari / Ranjana / Prachalit", "~0.9M+", "Kathmandu Valley, Nepal", "ज्वजलपा (Jwalapa)", "सुभाय् (Subhay)"),
        LangInfo("Magar", "मगर", "Sino-Tibetan", "Devanagari / Akkha", "~0.8M+", "Western/Central Nepal", "झोर्ले (Jhorle)", "धन्यवाद"),
        LangInfo("Awadhi", "अवधी", "Indo-European (Indo-Aryan)", "Devanagari", "~38M", "Nepal (Kapilvastu/Rupandehi/Banke), India", "राम राम / नमस्ते", "धन्यवाद"),
        LangInfo("Gurung (Tamu)", "गुरुङ", "Sino-Tibetan", "Devanagari / Khema", "~0.3M+", "Gandaki, Nepal", "छ्याजलो (Chhyajalo)", "धन्यवाद"),
        LangInfo("Limbu (Yakthung)", "लिम्बू / ᤕᤰᤌᤢᤱ", "Sino-Tibetan", "Sirijanga (Kirat)", "~0.4M+", "Eastern Nepal, Sikkim", "सेवारो (Sewaro)", "नोगेन (Nogen)"),
        LangInfo("Sherpa", "शर्पा / ཤར་པ", "Sino-Tibetan", "Tibetan / Devanagari", "~0.15M+", "Solukhumbu / Everest region, Nepal", "तासी देलेक (Tashi Delek)", "थुचेचे"),
        LangInfo("Doteli", "डोटेली", "Indo-European (Indo-Aryan)", "Devanagari", "~0.8M+", "Sudurpashchim, Nepal", "नमस्कार / जोहार", "धन्यवाद"),
        LangInfo("Sanskrit", "संस्कृतम्", "Indo-European (Indo-Aryan)", "Devanagari", "Classical / liturgical", "South Asia heritage", "नमः / नमो नमः", "धन्यवादः"),
        LangInfo("Latin", "Latina", "Indo-European (Italic)", "Latin", "Classical / scientific", "Ancient Rome; root of Romance langs", "Salve", "Gratias"),
        LangInfo("Esperanto", "Esperanto", "Constructed language", "Latin", "~2M learners", "Global international auxiliary lang", "Saluton", "Dankon"),
    )

    private val greekLetters = "Αα Alpha | Ββ Beta | Γγ Gamma | Δδ Delta | Εε Epsilon | Ζζ Zeta | Ηη Eta | Θθ Theta | Ιι Iota | Κκ Kappa | Λλ Lambda | Μμ Mu | Νν Nu | Ξξ Xi | Οο Omicron | Ππ Pi | Ρρ Rho | Σσς Sigma | Ττ Tau | Υυ Upsilon | Φφ Phi | Χχ Chi | Ψψ Psi | Ωω Omega"

    private val nepaliVowels = "अ (a) | आ (aa) | इ (i) | ई (ii) | उ (u) | ऊ (uu) | ऋ (ri) | ए (e) | ऐ (ai) | ओ (o) | औ (au) | अं (am) | अः (ah)"
    private val nepaliConsonants = "क (ka) ख (kha) ग (ga) घ (gha) ङ (nga)\nच (cha) छ (chha) ज (ja) झ (jha) ञ (yna)\nट (ta) ठ (tha) ड (da) ढ (dha) ण (na)\nत (ta) थ (tha) द (da) ध (dha) न (na)\nप (pa) फ (pha) ब (ba) भ (bha) म (ma)\nय (ya) र (ra) ल (la) व (wa)\nश (sha) ष (ssha) स (sa) ह (ha)\nक्ष (ksha) त्र (tra) ज्ञ (gya)"

    fun allSeedItems(): List<SeedItem> {
        val base = listOf(
            SeedItem("english alphabet", "26 letters (A–Z): 5 Vowels (A, E, I, O, U) and 21 Consonants. Sometimes Y acts as a vowel (e.g., sky, happy).", "Languages", "abc alphabet vowels consonants letters"),
            SeedItem("nepali alphabet", "Devanagari script (वर्णमाला) used for Nepali, Hindi, Marathi, Sanskrit.\nVowels (स्वर): $nepaliVowels\nConsonants (व्यञ्जन):\n$nepaliConsonants", "Languages", "devanagari barnamala ka kha ga nepal"),
            SeedItem("greek alphabet", "24 Greek letters used widely in math, physics & science:\n$greekLetters", "Languages", "alpha beta gamma delta pi omega"),
            SeedItem("nato phonetic alphabet", natoMap.entries.joinToString(" | ") { "${it.key}=${it.value}" }, "Languages", "radio phonetic spelling alphabet"),
            SeedItem("how many languages in the world", "Approximately 7,100+ living languages are spoken worldwide (per Ethnologue). Nepal alone has 124+ officially recognized mother tongues! Around 40% of world languages are endangered.", "Languages", "world languages total count nepal"),
            SeedItem("major world scripts", "Major Writing Systems:\n• Latin (English, Spanish, French, Vietnamese)\n• Devanagari (Nepali, Hindi, Marathi, Sanskrit)\n• Hanzi / Chinese Characters (Mandarin, Cantonese)\n• Arabic (Arabic, Persian, Urdu — RTL)\n• Cyrillic (Russian, Ukrainian, Bulgarian)\n• Greek (Greek & math/science symbols)\n• Hangul (Korean — scientific alphabet)\n• Hiragana/Katakana/Kanji (Japanese)\n• Hebrew (RTL), Bengali, Tamil, Telugu, Thai, Tibetan, Georgian, Armenian, Ethiopic, Braille.", "Languages", "writing system script alphabet world"),
        )
        val langSeeds = languages.map { l ->
            SeedItem(
                q = "${l.name.lowercase(Locale.US)} language",
                a = "${l.name} (${l.native})\nFamily: ${l.family} | Script: ${l.script}\nSpeakers: ${l.speakers} | Region: ${l.region}\nHello: ${l.hello} | Thank you: ${l.thanks}",
                category = "Languages",
                keywords = "language speak hello thanks ${l.name.lowercase(Locale.US)} ${l.script.lowercase(Locale.US)} world",
            )
        }
        return base + langSeeds
    }

    fun lookupDirect(rawInput: String): BotReply? {
        val q = rawInput.trim().lowercase(Locale.US).trimEnd('?', '!', '.')

        // Live Morse code encoder: "morse code hello" or "morse of sos"
        Regex("""morse\s+(?:code\s+)?(?:of|for|:)?\s*(.+)""", RegexOption.IGNORE_CASE).find(rawInput.trim())?.let { m ->
            val target = m.groupValues[1].trim().trimEnd('?', '!')
            if (target.isNotEmpty() && !target.equals("code", ignoreCase = true) && target.length <= 40) {
                val encoded = target.uppercase(Locale.US).map { ch ->
                    when {
                        ch == ' ' -> "/"
                        else -> morseMap[ch] ?: ch.toString()
                    }
                }.joinToString(" ")
                return BotReply(
                    title = "Morse Code: \"${target.uppercase(Locale.US)}\"",
                    body = encoded,
                    detailBox = "Standard International Morse (dot = ·, dash = −, / = word space).",
                    badge = "Alphabet",
                )
            }
        }

        // Single English letter lookup: "letter A" / "alphabet A"
        Regex("""^(?:letter|alphabet)\s+([a-z])$""").find(q)?.let { m ->
            val ch = m.groupValues[1].uppercase(Locale.US).first()
            val pos = ch - 'A' + 1
            val type = if (ch in "AEIOU") "Vowel" else "Consonant"
            return BotReply(
                title = "Letter $ch (${ch.lowercaseChar()})",
                body = "Position #$pos in the English alphabet ($type).",
                detailBox = "• NATO Phonetic: ${natoMap[ch]}\n• Morse Code: ${morseMap[ch]}\n• ASCII: Uppercase = ${ch.code}, Lowercase = ${ch.lowercaseChar().code}\n• Binary (uppercase): ${ch.code.toString(2).padStart(8, '0')}",
                badge = "Alphabet",
            )
        }

        return when {
            Regex("""\b(nepali alphabet|devanagari alphabet|nepali barnamala|barnamala|ka kha ga|kagaga)\b""").containsMatchIn(q) ->
                BotReply("Nepali / Devanagari Alphabet (वर्णमाला)", "Used for Nepali, Hindi, Marathi, Sanskrit & more (written left-to-right).", "Vowels (स्वर - 13):\n$nepaliVowels\n\nConsonants (व्यञ्जन - 36):\n$nepaliConsonants", "Alphabet")
            Regex("""\b(greek alphabet|greek letters)\b""").containsMatchIn(q) ->
                BotReply("Greek Alphabet (24 Letters)", "Foundation of mathematics, physics, and engineering notation:", greekLetters, "Alphabet")
            Regex("""\b(nato alphabet|phonetic alphabet)\b""").containsMatchIn(q) ->
                BotReply("NATO Phonetic Alphabet", "Used worldwide in aviation, radio, and clarity spelling:", natoMap.entries.joinToString("\n") { "${it.key} — ${it.value}" }, "Alphabet")
            Regex("""\b(morse code|morse alphabet)\b""").containsMatchIn(q) ->
                BotReply("International Morse Code", "Type 'morse code HELLO' to encode any word! Reference:", morseMap.entries.joinToString("  ") { "${it.key}:${it.value}" }, "Alphabet")
            Regex("""\b(vowels|consonants|english alphabet|all alphabets?|abc alphabet)\b""").containsMatchIn(q) ->
                BotReply(
                    title = "English Alphabet (26 Letters) & Scripts",
                    body = "A–Z contains 5 Vowels (A, E, I, O, U) and 21 Consonants (Y acts as a semi-vowel). Try 'letter G', 'nepali alphabet', 'greek alphabet', 'nato alphabet', or 'morse code SOS'!",
                    detailBox = "ABCDEFGHIJKLMNOPQRSTUVWXYZ\nabcdefghijklmnopqrstuvwxyz\n\nMajor World Scripts: Latin, Devanagari, Hanzi, Arabic, Cyrillic, Greek, Hangul, Hiragana/Katakana, Hebrew, Bengali, Tamil, Telugu, Thai, Tibetan, Braille.",
                    badge = "Alphabet",
                )
            Regex("""\b(how many languages|total languages)\b""").containsMatchIn(q) ->
                BotReply("Languages in the World", "There are ~7,100+ living languages spoken across the globe today, and 124+ mother tongues officially recorded in Nepal!", "Most spoken globally:\n1. English (~1.5B)\n2. Mandarin Chinese (~1.14B)\n3. Hindi (~609M)\n4. Spanish (~559M)\n5. Arabic (~335M)\n6. French (~310M)\n7. Bengali (~278M)\n8. Portuguese (~264M)\n9. Russian (~255M)\n10. Urdu (~238M)", "Languages")
            Regex("""\b(languages of nepal|nepal languages|nepali languages)\b""").containsMatchIn(q) -> {
                val np = languages.filter { it.region.contains("Nepal") }
                val text = np.joinToString("\n") { "• ${it.name} (${it.native}) — Hello: ${it.hello}" }
                BotReply("Languages of Nepal (124+ total; major list)", "Nepal is extraordinarily diverse linguistically across Indo-European and Sino-Tibetan families.", text, "Languages")
            }
            Regex("""\b(hello in all languages|greetings in all languages)\b""").containsMatchIn(q) -> {
                val text = languages.take(28).joinToString("\n") { "• ${it.name}: ${it.hello} (Thanks: ${it.thanks})" }
                BotReply("Hello in World Languages", "Greetings across major global & Nepali languages:", text, "Languages")
            }
            Regex("""\b(all languages|world languages|languages in world|languages of world|major languages)\b""").containsMatchIn(q) -> {
                val text = languages.joinToString("\n") { "• ${it.name} (${it.family.substringBefore(" ")}, ${it.speakers}) — ${it.hello}" }
                BotReply("World Languages (${languages.size} Detailed + 7,100+ globally)", "Ask about any language like 'japanese language', 'arabic language', 'nepali language', or 'languages of nepal':", text, "Languages")
            }
            else -> {
                // Specific language query: "japanese language" / "about french language"
                if (q.contains("language")) {
                    val found = languages.firstOrNull { l ->
                        val base = l.name.lowercase(Locale.US).substringBefore(" (")
                        Regex("""\b${Regex.escape(base)}\b""").containsMatchIn(q)
                    }
                    if (found != null) {
                        return BotReply(
                            title = "${found.name} (${found.native})",
                            body = "Spoken by ${found.speakers} speakers across ${found.region}.",
                            detailBox = "• Family: ${found.family}\n• Script: ${found.script}\n• Hello: ${found.hello}\n• Thank you: ${found.thanks}",
                            badge = "Languages",
                        )
                    }
                }
                null
            }
        }
    }
}
