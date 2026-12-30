package com.example.data

import com.example.data.SeedKnowledge.SeedItem
import com.example.engine.BotReply
import java.util.Locale

/**
 * Full-detail encyclopedia of famous historical, spiritual, scientific, literary,
 * and freedom-movement figures from around the world (outside Nepal).
 * Includes rich biographies, key dates, teachings/discoveries, quotes, and typo aliases
 * (e.g., "mamtma gandi" -> Mahatma Gandhi, "sai baba" -> Shirdi Sai Baba).
 */
object GlobalFiguresPack {

    data class Figure(
        val id: String,
        val name: String,
        val aliases: List<String>,
        val era: String,
        val region: String,
        val role: String,
        val summary: String,
        val details: String = "",
        val quote: String = "",
    )

    val figures: List<Figure> = listOf(
        Figure(
            id = "shirdi_sai_baba",
            name = "Shirdi Sai Baba",
            aliases = listOf("sai baba", "shirdi sai baba", "saibaba", "shirdi baba", "sainath", "sai"),
            era = "c. 1838 – 15 October 1918",
            region = "Shirdi, Maharashtra, India",
            role = "Revered Spiritual Master & Saint",
            summary = "Shirdi Sai Baba was one of India's most beloved spiritual masters, revered by both Hindus and Muslims alike for teaching love, forgiveness, charity, inner peace, and devotion to one God.",
            details = "• Core Mantra: \"Sabka Malik Ek\" (One God governs all).\n• Two Pillars: Shraddha (Faith) and Saburi (Patience).\n• Home: Lived in the mosque he named Dwarkamai and slept in Chavadi in Shirdi.\n• Teachings: Rejected caste and religious barriers, helped the poor, healed the sick, and urged self-realization.\n• Sacred Text: Shri Sai Satcharitra (compiled by Hemadpant).\n• Note on Sathya Sai Baba (1926–2011): A later spiritual teacher from Puttaparthi, Andhra Pradesh, famed for \"Love All, Serve All\" and free hospitals & schools.",
            quote = "Why fear when I am here?",
        ),
        Figure(
            id = "sathya_sai_baba",
            name = "Sathya Sai Baba",
            aliases = listOf("sathya sai baba", "satya sai", "puttaparthi sai baba"),
            era = "23 November 1926 – 24 April 2011",
            region = "Puttaparthi, Andhra Pradesh, India",
            role = "Spiritual Teacher & Philanthropist",
            summary = "Sathya Sai Baba was an influential Indian spiritual teacher who founded global charitable networks providing free healthcare, drinking water, and education.",
            details = "• Birth name: Sathyanarayana Raju.\n• Five Human Values: Truth (Sathya), Right Conduct (Dharma), Peace (Shanti), Love (Prema), Nonviolence (Ahimsa).\n• Major Service Projects: Super-specialty hospitals (free heart & kidney care), universities, and rural drinking-water projects.",
            quote = "Love All, Serve All; Help Ever, Hurt Never.",
        ),
        Figure(
            id = "mahatma_gandhi",
            name = "Mahatma Gandhi (Mohandas Karamchand Gandhi)",
            aliases = listOf("mahatma gandhi", "mamtma gandi", "mahatama gandhi", "gandhi", "gandi", "bapu", "mohandas gandhi"),
            era = "2 October 1869 – 30 January 1948",
            region = "Porbandar, Gujarat, India",
            role = "Father of the Nation & Leader of Nonviolent Freedom Movement",
            summary = "Mahatma Gandhi led India's independence movement against British colonial rule using Satyagraha (truth-force) and Ahimsa (nonviolence), inspiring civil rights leaders worldwide including Martin Luther King Jr. and Nelson Mandela.",
            details = "• Education: Studied law in London (called to the bar 1891).\n• South Africa (1893–1915): Experienced racial discrimination; pioneered Satyagraha for civil rights.\n• Major Movements: Champaran (1917), Non-Cooperation (1920), Dandi Salt March (1930, 388 km walk), Quit India (1942).\n• Philosophy: Ahimsa (nonviolence), Swaraj (self-rule), Swadeshi (self-reliance), Sarvodaya (welfare of all), Khadi (hand-spun cloth).\n• Autobiography: The Story of My Experiments with Truth.\n• Passing: Assassinated on 30 January 1948 in New Delhi.\n• International Day of Non-Violence: Celebrated every year on 2 October (his birthday).",
            quote = "Be the change that you wish to see in the world.",
        ),
        Figure(
            id = "swami_vivekananda",
            name = "Swami Vivekananda",
            aliases = listOf("swami vivekananda", "vivekananda", "vivekanand", "narendranath datta"),
            era = "12 January 1863 – 4 July 1902",
            region = "Kolkata, India",
            role = "Philosopher, Monk & Youth Icon",
            summary = "Swami Vivekananda introduced Indian philosophies of Vedanta and Yoga to the Western world and revitalized modern India's confidence and education.",
            details = "• Disciple of Sri Ramakrishna Paramahamsa.\n• Historic Speech: 11 September 1893 at the Parliament of the World's Religions, Chicago — opened with \"Sisters and brothers of America!\".\n• Founded the Ramakrishna Mission (1897) for education, disaster relief, and healthcare.\n• National Youth Day in India is celebrated on 12 January.",
            quote = "Arise, awake, and stop not till the goal is reached.",
        ),
        Figure(
            id = "br_ambedkar",
            name = "Dr. B. R. Ambedkar",
            aliases = listOf("ambedkar", "b r ambedkar", "babasaheb ambedkar", "bhimrao ambedkar"),
            era = "14 April 1891 – 6 December 1956",
            region = "Mhow / Mumbai, India",
            role = "Jurist, Economist & Chief Architect of India's Constitution",
            summary = "Dr. Bhimrao Ramji Ambedkar championed social justice, equality, women's rights, and education while serving as Chairman of the Drafting Committee of the Indian Constitution.",
            details = "• Earned doctorates from Columbia University (USA) and London School of Economics (UK).\n• First Law and Justice Minister of independent India.\n• Advocated liberty, equality, fraternity, and constitutional democracy.\n• Awarded Bharat Ratna posthumously in 1990.",
            quote = "Educate, Agitate, Organize.",
        ),
        Figure(
            id = "apj_abdul_kalam",
            name = "Dr. A. P. J. Abdul Kalam",
            aliases = listOf("apj abdul kalam", "abdul kalam", "missile man", "kalam"),
            era = "15 October 1931 – 27 July 2015",
            region = "Rameswaram, Tamil Nadu, India",
            role = "Aerospace Scientist & 11th President of India",
            summary = "Known as the 'Missile Man of India' and the 'People's President', Dr. Kalam led India's satellite launch vehicle (SLV-III) and missile programs while inspiring millions of students.",
            details = "• Key role in ISRO's Rohini satellite (1980) and DRDO's Agni & Prithvi missiles.\n• Served as President of India (2002–2007).\n• Famous books: Wings of Fire, Ignited Minds, India 2020.\n• Awarded Bharat Ratna (1997).",
            quote = "Dream, dream, dream. Dreams transform into thoughts and thoughts result in action.",
        ),
        Figure(
            id = "subhas_chandra_bose",
            name = "Subhas Chandra Bose (Netaji)",
            aliases = listOf("subhas chandra bose", "netaji", "bose", "subhash bose"),
            era = "23 January 1897 – 18 August 1945",
            region = "Cuttack, Odisha, India",
            role = "Freedom Fighter & Leader of Azad Hind Fauj (INA)",
            summary = "Subhas Chandra Bose led the Indian National Army (Azad Hind Fauj) and inspired fierce patriotism across India's independence struggle.",
            details = "• Elected President of the Indian National Congress in 1938 and 1939.\n• Coined the iconic call \"Jai Hind\" and founded Azad Hind Radio.\n• Known respectfully as 'Netaji' (Respected Leader).",
            quote = "Give me blood, and I shall give you freedom.",
        ),
        Figure(
            id = "bhagat_singh",
            name = "Bhagat Singh",
            aliases = listOf("bhagat singh", "shaheed bhagat singh"),
            era = "28 September 1907 – 23 March 1931",
            region = "Banga / Punjab (British India)",
            role = "Revolutionary Freedom Fighter",
            summary = "Bhagat Singh became a legendary symbol of fearless resistance and youth sacrifice against British rule in India, executed at just 23 years old.",
            details = "• Popularized the slogan \"Inquilab Zindabad\" (Long Live the Revolution).\n• Studied political philosophy, history, and economics extensively even in prison.\n• Martyred alongside Rajguru and Sukhdev on 23 March 1931.",
        ),
        Figure(
            id = "rabindranath_tagore",
            name = "Rabindranath Tagore",
            aliases = listOf("rabindranath tagore", "tagore", "gurudev"),
            era = "7 May 1861 – 7 August 1941",
            region = "Kolkata, Bengal, India",
            role = "Poet, Novelist, Composer & First Asian Nobel Laureate",
            summary = "Rabindranath Tagore reshaped Bengali literature and music, winning the 1913 Nobel Prize in Literature for his poetry collection Gitanjali.",
            details = "• Only person to write the national anthems of two nations: India (Jana Gana Mana) and Bangladesh (Amar Shonar Bangla).\n• Founded Visva-Bharati University at Santiniketan.\n• Called 'Gurudev' across South Asia.",
            quote = "You can't cross the sea merely by standing and staring at the water.",
        ),
        Figure(
            id = "guru_nanak",
            name = "Guru Nanak Dev",
            aliases = listOf("guru nanak", "nanak"),
            era = "1469 – 1539",
            region = "Nankana Sahib (Punjab)",
            role = "Founder of Sikhism & First Sikh Guru",
            summary = "Guru Nanak preached devotion to one universal Creator, truthful living, humility, equality of all people, and selfless service (seva).",
            details = "• Core teachings: Kirat Karo (honest work), Naam Japo (remember God), Vand Chakko (share with others).\n• Initiated Langar (free community kitchen open to all regardless of status or faith).\n• Traveled thousands of km on four great journeys (Udasis), including toward Tibet and the Himalayas.",
        ),
        Figure(
            id = "chanakya",
            name = "Chanakya (Kautilya / Vishnugupta)",
            aliases = listOf("chanakya", "kautilya", "vishnugupta"),
            era = "c. 375 – 283 BCE",
            region = "Taxila / Magadha (Ancient India)",
            role = "Statesman, Economist, Strategist & Teacher",
            summary = "Chanakya mentored Chandragupta Maurya to establish the mighty Maurya Empire and wrote the Arthashastra, a pioneering treatise on statecraft, economics, and strategy.",
            details = "• Professor at ancient Takshashila (Taxila) University.\n• Known for pragmatic wisdom compiled in Chanakya Niti.\n• Grandfather of Emperor Ashoka's dynasty.",
        ),
        Figure(
            id = "mother_teresa",
            name = "Mother Teresa (Saint Teresa of Calcutta)",
            aliases = listOf("mother teresa", "teresa", "saint teresa"),
            era = "26 August 1910 – 5 September 1997",
            region = "Born Skopje; served in Kolkata, India",
            role = "Humanitarian & Nobel Peace Laureate",
            summary = "Mother Teresa founded the Missionaries of Charity in 1950, dedicating her life to caring for the poorest, sickest, and abandoned people around the world.",
            details = "• Awarded the 1979 Nobel Peace Prize.\n• Awarded Bharat Ratna (1980).\n• Missionaries of Charity grew to over 4,500 sisters in 130+ countries.",
            quote = "Not all of us can do great things. But we can do small things with great love.",
        ),
        Figure(
            id = "nelson_mandela",
            name = "Nelson Mandela (Madiba)",
            aliases = listOf("nelson mandela", "mandela", "madiba"),
            era = "18 July 1918 – 5 December 2013",
            region = "South Africa",
            role = "Anti-Apartheid Leader & First Black President of South Africa",
            summary = "After spending 27 years in prison fighting racial apartheid, Nelson Mandela led South Africa peacefully toward multiracial democracy and reconciliation.",
            details = "• Nobel Peace Prize winner (1993).\n• President of South Africa (1994–1999).\n• Championed forgiveness over revenge through the Truth and Reconciliation Commission.",
            quote = "Education is the most powerful weapon which you can use to change the world.",
        ),
        Figure(
            id = "martin_luther_king",
            name = "Martin Luther King Jr.",
            aliases = listOf("martin luther king", "mlk", "martin luther king jr"),
            era = "15 January 1929 – 4 April 1968",
            region = "Atlanta, Georgia, USA",
            role = "Civil Rights Leader & Minister",
            summary = "Inspired by Mahatma Gandhi's nonviolent resistance, Dr. Martin Luther King Jr. led the American Civil Rights Movement against racial segregation and injustice.",
            details = "• Delivered the historic \"I Have a Dream\" speech (28 August 1963).\n• Youngest male recipient of the Nobel Peace Prize (1964).\n• Instrumental in passing the Civil Rights Act (1964) and Voting Rights Act (1965).",
            quote = "Darkness cannot drive out darkness; only light can do that.",
        ),
        Figure(
            id = "albert_einstein",
            name = "Albert Einstein",
            aliases = listOf("albert einstein", "einstein", "einstien"),
            era = "14 March 1879 – 18 April 1955",
            region = "Born Germany; lived Switzerland & USA",
            role = "Theoretical Physicist",
            summary = "Einstein revolutionized modern physics with Special and General Relativity and explained the photoelectric effect, reshaping our understanding of space, time, mass, and gravity.",
            details = "• Famous equation: E = mc² (mass–energy equivalence).\n• Won the 1921 Nobel Prize in Physics (photoelectric effect).\n• GPS satellites require Einstein's relativity corrections to stay accurate!",
            quote = "Imagination is more important than knowledge.",
        ),
        Figure(
            id = "isaac_newton",
            name = "Sir Isaac Newton",
            aliases = listOf("isaac newton", "newton", "sir isaac newton"),
            era = "1643 – 1727",
            region = "England",
            role = "Physicist, Mathematician & Astronomer",
            summary = "Newton formulated the three laws of motion, universal gravitation, optics, and co-invented calculus, laying the foundation of classical physics.",
            details = "• Published Principia Mathematica (1687).\n• Built the first practical reflecting telescope.\n• Showed white light splits into a rainbow spectrum through a prism.",
        ),
        Figure(
            id = "nikola_tesla",
            name = "Nikola Tesla",
            aliases = listOf("nikola tesla", "tesla"),
            era = "10 July 1856 – 7 January 1943",
            region = "Born Smiljan (modern Croatia); worked in USA",
            role = "Inventor & Electrical Engineer",
            summary = "Tesla pioneered alternating current (AC) electricity, induction motors, wireless power concepts, and the Tesla coil — powering the modern electrical grid.",
            details = "• Held ~300 patents worldwide.\n• The SI unit of magnetic flux density (tesla, T) is named in his honor.",
        ),
        Figure(
            id = "marie_curie",
            name = "Marie Curie",
            aliases = listOf("marie curie", "curie", "madame curie"),
            era = "7 November 1867 – 4 July 1934",
            region = "Born Poland; worked in France",
            role = "Physicist & Chemist",
            summary = "Marie Curie pioneered research on radioactivity, discovered polonium and radium, and became the first woman to win a Nobel Prize — and the only person to win Nobel Prizes in two different sciences.",
            details = "• Nobel Prize in Physics (1903) & Chemistry (1911).\n• Developed mobile X-ray units ('Little Curies') saving lives in WWI.",
        ),
        Figure(
            id = "leonardo_da_vinci",
            name = "Leonardo da Vinci",
            aliases = listOf("leonardo da vinci", "da vinci", "leonardo"),
            era = "15 April 1452 – 2 May 1519",
            region = "Vinci / Florence, Italy",
            role = "Renaissance Polymath, Painter & Inventor",
            summary = "Leonardo mastered art, anatomy, engineering, optics, and flight concepts — painting the Mona Lisa and The Last Supper.",
            details = "• Kept thousands of pages of mirror-written notebooks sketching flying machines, diving suits, and human anatomy centuries ahead of his time.",
        ),
        Figure(
            id = "srinivasa_ramanujan",
            name = "Srinivasa Ramanujan",
            aliases = listOf("ramanujan", "srinivasa ramanujan"),
            era = "22 December 1887 – 26 April 1920",
            region = "Erode / Kumbakonam, India",
            role = "Mathematician",
            summary = "Largely self-taught, Ramanujan produced nearly 3,900 groundbreaking results in number theory, infinite series, partitions, and continued fractions.",
            details = "• Discovered the famous taxi-cab number 1729 (= 1³+12³ = 9³+10³).\n• His formulas for π are still used in supercomputing algorithms today.",
        ),
        Figure(
            id = "aryabhata",
            name = "Aryabhata",
            aliases = listOf("aryabhata", "aryabhatta"),
            era = "476 – 550 CE",
            region = "Kusumapura (Patna), Ancient India",
            role = "Mathematician & Astronomer",
            summary = "Aryabhata wrote the Aryabhatiya, giving a remarkably accurate value of π (~3.1416), explaining Earth's rotation on its axis, and pioneering place-value math and trigonometry.",
            details = "• Explained solar and lunar eclipses scientifically using shadows.\n• India's first satellite (1975) was named Aryabhata.",
        ),
        Figure(
            id = "william_shakespeare",
            name = "William Shakespeare",
            aliases = listOf("william shakespeare", "shakespeare", "bard of avon"),
            era = "1564 – 23 April 1616",
            region = "Stratford-upon-Avon, England",
            role = "Playwright & Poet",
            summary = "Widely regarded as the greatest writer in the English language, Shakespeare authored ~39 plays (Hamlet, Romeo & Juliet, Macbeth) and 154 sonnets.",
            details = "• Invented or popularized over 1,700 English words and idioms (e.g., lonely, generous, break the ice).",
        ),
        Figure(
            id = "abraham_lincoln",
            name = "Abraham Lincoln",
            aliases = listOf("abraham lincoln", "lincoln"),
            era = "12 February 1809 – 15 April 1865",
            region = "USA",
            role = "16th President of the United States",
            summary = "Abraham Lincoln preserved the United States through the Civil War, issued the Emancipation Proclamation, and abolished slavery via the 13th Amendment.",
            details = "• Self-educated lawyer famous for the Gettysburg Address.\n• Defined democracy as \"government of the people, by the people, for the people.\"",
        ),
        Figure(
            id = "rumi",
            name = "Rumi (Jalal ad-Din Muhammad Rumi)",
            aliases = listOf("rumi", "maulana rumi"),
            era = "1207 – 1273",
            region = "Born Balkh (Afghanistan); lived Konya (Turkey)",
            role = "Poet, Mystic & Philosopher",
            summary = "Rumi's transcendent poetry on love, unity, spirituality, and compassion (Masnavi) remains beloved across cultures nearly 800 years later.",
            quote = "What you seek is seeking you.",
        ),
        Figure(
            id = "alan_turing",
            name = "Alan Turing",
            aliases = listOf("alan turing", "turing"),
            era = "23 June 1912 – 7 June 1954",
            region = "England",
            role = "Father of Computer Science & AI",
            summary = "Alan Turing formalized the concept of the modern computer (Turing Machine), cracked Enigma codes in WWII, and created the Turing Test for artificial intelligence.",
            details = "• The Turing Award is considered the 'Nobel Prize of Computing'.",
        ),
        Figure(
            id = "ada_lovelace",
            name = "Ada Lovelace",
            aliases = listOf("ada lovelace", "lovelace"),
            era = "10 December 1815 – 27 November 1852",
            region = "London, England",
            role = "Mathematician & First Computer Programmer",
            summary = "Ada Lovelace wrote the first published algorithm intended to run on Charles Babbage's Analytical Engine and envisioned computers composing music and processing symbols.",
        ),
        Figure(
            id = "charles_darwin",
            name = "Charles Darwin",
            aliases = listOf("charles darwin", "darwin"),
            era = "12 February 1809 – 19 April 1882",
            region = "England",
            role = "Naturalist & Biologist",
            summary = "Darwin proposed the theory of evolution by natural selection in On the Origin of Species (1859), unifying modern biology.",
        ),
        Figure(
            id = "stephen_hawking",
            name = "Stephen Hawking",
            aliases = listOf("stephen hawking", "hawking"),
            era = "8 January 1942 – 14 March 2018",
            region = "Oxford / Cambridge, England",
            role = "Cosmologist & Theoretical Physicist",
            summary = "Despite living with ALS for over 50 years, Stephen Hawking predicted Hawking radiation from black holes and wrote the bestseller A Brief History of Time.",
            quote = "Look up at the stars and not down at your feet.",
        ),
        Figure(
            id = "helen_keller",
            name = "Helen Keller",
            aliases = listOf("helen keller", "keller"),
            era = "27 June 1880 – 1 June 1968",
            region = "Alabama, USA",
            role = "Author, Activist & Disability Rights Advocate",
            summary = "Deaf and blind from 19 months old, Helen Keller learned to read, write, speak, and became the first deaf-blind person to earn a Bachelor of Arts degree.",
        ),
        Figure(
            id = "malala_yousafzai",
            name = "Malala Yousafzai",
            aliases = listOf("malala", "malala yousafzai"),
            era = "Born 12 July 1997",
            region = "Swat Valley, Pakistan",
            role = "Girls' Education Activist & Youngest Nobel Laureate",
            summary = "After surviving an attack for advocating girls' right to school, Malala became a global champion of education and won the 2014 Nobel Peace Prize at age 17.",
        ),
        Figure(
            id = "jesus_christ",
            name = "Jesus Christ",
            aliases = listOf("jesus", "jesus christ"),
            era = "c. 4 BCE – c. 30–33 CE",
            region = "Judea / Galilee (Bethlehem & Nazareth)",
            role = "Central Figure of Christianity",
            summary = "Jesus preached love of God and neighbor, forgiveness, humility, mercy, and compassion — shaping over two millennia of world history, ethics, art, and charity.",
            details = "• Core teachings: Sermon on the Mount, Golden Rule (\"Love your neighbor as yourself\").\n• Christianity is the world's largest religion (~2.4 billion followers).",
        ),
        Figure(
            id = "prophet_muhammad",
            name = "Prophet Muhammad",
            aliases = listOf("prophet muhammad", "muhammad", "mohammad"),
            era = "c. 570 – 632 CE",
            region = "Mecca & Medina, Arabia",
            role = "Prophet of Islam",
            summary = "Prophet Muhammad united the Arabian Peninsula under Islam, emphasizing monotheism, charity (zakat), honesty, justice, and compassion.",
            details = "• Islam's sacred scripture is the Quran.\n• Islam is the world's second-largest religion (~2 billion followers).",
        ),
        Figure(
            id = "kabir",
            name = "Sant Kabir Das",
            aliases = listOf("kabir", "kabir das", "sant kabir"),
            era = "15th Century (c. 1398–1518)",
            region = "Varanasi, India",
            role = "Mystic Poet & Saint",
            summary = "Kabir was a fearless weaver-poet whose simple two-line couplets (Dohas) taught inner sincerity, unity of God, and equality beyond rituals and divisions.",
        ),
        Figure(
            id = "shivaji",
            name = "Chhatrapati Shivaji Maharaj",
            aliases = listOf("shivaji", "shivaji maharaj", "chhatrapati shivaji"),
            era = "1630 – 1680",
            region = "Maharashtra, India",
            role = "Founder of the Maratha Empire",
            summary = "Shivaji Maharaj was a brilliant strategist and fair administrator who built forts, pioneered naval defense, and promoted religious tolerance and Swarajya.",
        ),
        Figure(
            id = "rani_lakshmibai",
            name = "Rani Lakshmibai (Queen of Jhansi)",
            aliases = listOf("rani lakshmibai", "lakshmibai", "jhansi ki rani"),
            era = "19 November 1828 – 18 June 1858",
            region = "Jhansi, India",
            role = "Queen & Icon of Courage",
            summary = "Rani Lakshmibai led her troops bravely during India's 1857 uprising against the British East India Company, becoming an enduring symbol of valor and patriotism.",
        ),
    )

    fun allSeedItems(): List<SeedItem> = figures.map { f ->
        val body = buildString {
            append("${f.name} (${f.era}) — ${f.role} | ${f.region}\n")
            append(f.summary)
            if (f.details.isNotBlank()) append("\n\n").append(f.details)
            if (f.quote.isNotBlank()) append("\n\nFamous quote: \"${f.quote}\"")
        }
        SeedItem(
            q = f.name.lowercase(Locale.US),
            a = body,
            category = "Global Figures",
            keywords = (f.aliases + f.role.lowercase(Locale.US) + f.region.lowercase(Locale.US) + "historical famous person biography world").joinToString(" "),
        )
    }

    fun lookupDirect(rawQuery: String): BotReply? {
        val q = rawQuery.trim().lowercase(Locale.US)
            .replace(Regex("""[?.!]+$"""), "")
            .replace("mamtma gandi", "mahatma gandhi")
            .replace("mahatama gandhi", "mahatma gandhi")
            .replace("gandi", "gandhi")
            .replace("vivekanand ", "vivekananda ")

        // Don't hijack essay requests ("write essay on mahatma gandhi")
        if (Regex("""\b(essay|composition|paragraph on|write about)\b""").containsMatchIn(q)) return null

        if (Regex("""\b(global figures|world legends|spiritual leaders|famous world leaders|famous historical persons of world)\b""").containsMatchIn(q)) {
            val list = figures.joinToString("\n") { "• ${it.name} (${it.region.substringAfterLast(",").trim()})" }
            return BotReply(
                title = "Famous Global Figures (${figures.size} Full Biographies)",
                body = "Ask about anyone below for full biography, teachings, discoveries, dates, and quotes:",
                detailBox = list,
                badge = "Global Figures",
            )
        }

        // Exact/longest alias match
        val sortedCandidates = figures.flatMap { f -> f.aliases.map { it to f } }
            .sortedByDescending { it.first.length }

        for ((alias, fig) in sortedCandidates) {
            if (Regex("""\b${Regex.escape(alias)}\b""").containsMatchIn(q)) {
                // Skip if user specifically asked where a country/place is
                val details = buildString {
                    append("Era: ${fig.era}\n")
                    append("Origin: ${fig.region}\n")
                    append("Role: ${fig.role}\n")
                    if (fig.details.isNotBlank()) append("\n").append(fig.details)
                    if (fig.quote.isNotBlank()) append("\n\nQuote: \"${fig.quote}\"")
                }
                return BotReply(
                    title = fig.name,
                    body = fig.summary,
                    detailBox = details,
                    badge = "Global Figures",
                )
            }
        }
        return null
    }
}
