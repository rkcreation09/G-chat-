package com.example.data

import com.example.data.local.KnowledgeEntity

object SeedKnowledge {
    data class SeedItem(
        val q: String,
        val a: String,
        val category: String,
        val keywords: String = "",
    )

    val items: List<SeedItem> = listOf(
        // === Original G-Chat: Nepal History & Facts ===
        SeedItem("first prime minister of nepal", "The first Prime Minister of Nepal was Bhimsen Thapa (1806–1837).", "Nepal", "bhimsen thapa pm history"),
        SeedItem("present prime minister of nepal", "Offline note: political offices can change. Check a current official source for today's incumbent Prime Minister of Nepal.", "Nepal", "current pm nepal politics"),
        SeedItem("first president of nepal", "The first President of Nepal was Dr. Ram Baran Yadav (2008–2015).", "Nepal", "ram baran yadav president"),
        SeedItem("first king of nepal", "The first king to unify modern Nepal was Prithvi Narayan Shah.", "Nepal", "prithvi narayan shah king unify"),
        SeedItem("when was nepal unified", "Modern Nepal was unified in 1768–1769 under King Prithvi Narayan Shah.", "Nepal", "unification 1768 1769 history"),
        SeedItem("jung bahadur rana", "Jung Bahadur Rana established the hereditary Rana regime in Nepal in 1846 after the Kot massacre.", "Nepal", "rana regime kot massacre 1846"),
        SeedItem("when did nepal become republic", "Nepal became a federal democratic republic on 28 May 2008.", "Nepal", "republic 2008 constitution"),
        SeedItem("about nepal", "Nepal is a landlocked South Asian country in the Himalayas known for Mount Everest, Lumbini (birthplace of Buddha), rich cultural heritage, and diverse geography.", "Nepal", "country himalaya info"),
        SeedItem("capital of nepal", "The capital city of Nepal is Kathmandu.", "Nepal", "kathmandu city"),
        SeedItem("highest mountain in nepal", "Mount Everest (Sagarmatha / Chomolungma) is the highest mountain in Nepal and the world at 8,848.86 m.", "Nepal", "sagarmatha everest peak height"),
        SeedItem("national flower of nepal", "The national flower of Nepal is Lali Gurans (Rhododendron arboreum).", "Nepal", "lali gurans rhododendron"),
        SeedItem("national bird of nepal", "The national bird of Nepal is the Himalayan Monal (Danphe).", "Nepal", "danphe monal"),
        SeedItem("national animal of nepal", "The national animal of Nepal is the Cow (Gai).", "Nepal", "cow gai"),
        SeedItem("currency of nepal", "The currency of Nepal is the Nepalese Rupee (NPR, Rs.).", "Nepal", "rupee npr money"),
        SeedItem("where was buddha born", "Siddhartha Gautama (Gautam Buddha) was born in Lumbini, Rupandehi District, Nepal.", "Nepal", "lumbini siddhartha gautama"),

        // === Original G-Chat: World History & GK ===
        SeedItem("who discovered america", "Christopher Columbus reached the Americas in 1492 (indigenous peoples already inhabited the continents for millennia).", "GK", "columbus 1492 history"),
        SeedItem("when did world war 2 end", "World War II ended in 1945 (Europe: 8 May 1945; Pacific: 2 September 1945).", "GK", "ww2 war 1945 history"),
        SeedItem("when did world war 1 start", "World War I began on 28 July 1914 and ended on 11 November 1918.", "GK", "ww1 1914 1918 history"),
        SeedItem("who was the first man on moon", "Neil Armstrong became the first human to walk on the Moon on 20 July 1969 (Apollo 11).", "GK", "neil armstrong apollo 11 space"),
        SeedItem("who invented the telephone", "Alexander Graham Bell is credited with patenting the first practical telephone in 1876.", "GK", "bell invention 1876"),
        SeedItem("when was the internet invented", "The modern internet evolved from ARPANET (1969) and the adoption of TCP/IP on 1 January 1983.", "GK", "arpanet tcp ip web"),
        SeedItem("who invented the light bulb", "Thomas Edison developed the first commercially practical incandescent light bulb in 1879, building on earlier inventors' work.", "GK", "edison bulb electricity"),
        SeedItem("how many continents are there", "There are 7 continents: Asia, Africa, North America, South America, Antarctica, Europe, and Australia (Oceania).", "GK", "world geography earth"),
        SeedItem("how many oceans are there", "There are 5 oceans: Pacific, Atlantic, Indian, Southern (Antarctic), and Arctic.", "GK", "water sea earth geography"),
        SeedItem("largest planet in solar system", "Jupiter is the largest planet in our Solar System.", "Science", "jupiter space solar system"),
        SeedItem("smallest planet in solar system", "Mercury is the smallest planet in our Solar System and the closest to the Sun.", "Science", "mercury space"),
        SeedItem("red planet", "Mars is called the Red Planet because of iron oxide (rust) on its surface.", "Science", "mars space"),
        SeedItem("speed of light", "In a vacuum, light travels at 299,792,458 meters per second (about 300,000 km/s).", "Science", "physics c relativity"),
        SeedItem("chemical symbol of water", "The chemical formula of water is H₂O (two hydrogen atoms bonded to one oxygen atom).", "Science", "h2o chemistry"),
        SeedItem("chemical symbol of gold", "The chemical symbol for gold is Au (from Latin aurum).", "Science", "au chemistry periodic table"),
        SeedItem("photosynthesis", "Photosynthesis is how green plants convert sunlight, water (H₂O), and carbon dioxide (CO₂) into glucose and oxygen using chlorophyll.", "Science", "biology plants chlorophyll"),
        SeedItem("what is dna", "DNA (deoxyribonucleic acid) is the molecule that carries genetic instructions for growth, development, and reproduction in living organisms.", "Science", "biology genetics"),
        SeedItem("what is photosynthesis equation", "6CO₂ + 6H₂O + light energy → C₆H₁₂O₆ + 6O₂.", "Science", "equation biology chemistry"),
        SeedItem("human heart chambers", "The human heart has 4 chambers: left atrium, right atrium, left ventricle, and right ventricle.", "Science", "biology anatomy"),
        SeedItem("normal human body temperature", "Average normal human body temperature is about 37°C (98.6°F).", "Science", "health anatomy fever"),
        SeedItem("boiling point of water", "At standard atmospheric pressure (1 atm), pure water boils at 100°C (212°F) and freezes at 0°C (32°F).", "Science", "freezing physics chemistry"),
        SeedItem("what is gravity", "Gravity is a fundamental attractive force between objects with mass. On Earth's surface, gravitational acceleration g ≈ 9.81 m/s².", "Science", "newton physics g"),
        SeedItem("layers of the atmosphere", "From lowest to highest: Troposphere, Stratosphere (ozone layer), Mesosphere, Thermosphere, and Exosphere.", "Science", "earth weather ozone"),
        SeedItem("largest desert in the world", "Antarctica is the largest desert overall (polar desert); the Sahara is the largest hot desert.", "GK", "sahara antarctica geography"),
        SeedItem("longest river in the world", "The Nile (about 6,650 km) and the Amazon (about 6,400–6,992 km depending on source measurement) are the two longest rivers.", "GK", "nile amazon geography"),

        // === Original G-Chat: English Grammar ===
        SeedItem("what is a noun", "A noun names a person, place, thing, or idea. Examples: book, Kathmandu, honesty.", "Grammar", "english parts of speech"),
        SeedItem("what is a pronoun", "A pronoun replaces a noun to avoid repetition. Examples: he, she, it, they, we.", "Grammar", "english parts of speech"),
        SeedItem("what is a verb", "A verb expresses an action or a state of being. Examples: run, is, think, write.", "Grammar", "english parts of speech"),
        SeedItem("what is an adjective", "An adjective describes or modifies a noun. Examples: bright, large, Nepali.", "Grammar", "english parts of speech"),
        SeedItem("what is an adverb", "An adverb modifies a verb, adjective, or another adverb. Examples: quickly, very, well.", "Grammar", "english parts of speech"),
        SeedItem("difference between affect and effect", "Affect is usually a verb (to influence). Effect is usually a noun (the result of an influence).", "Grammar", "english confusing words"),
        SeedItem("difference between their there and they're", "Their = possession, There = place, They're = contraction of 'they are'.", "Grammar", "english confusing words"),
        SeedItem("what is passive voice", "In passive voice, the subject receives the action. Example: The book was read by her.", "Grammar", "english voice"),
        SeedItem("what is active voice", "In active voice, the subject performs the action. Example: She read the book.", "Grammar", "english voice"),
        SeedItem("types of tenses", "English has 3 main times (Past, Present, Future) × 4 aspects (Simple, Continuous, Perfect, Perfect Continuous) = 12 tenses.", "Grammar", "english tense"),

        // === Original G-Chat: Nepali Grammar ===
        SeedItem("नेपाली व्याकरण के हो", "नेपाली व्याकरण भनेको भाषाको नियम र संरचना हो जसले वाक्य बनाउन, शब्द जोड्न र सही अर्थ व्यक्त गर्न मद्दत गर्छ।", "Grammar", "nepali byakaran"),
        SeedItem("कारक भनेको के हो", "कारकले नाम वा सर्वनामको क्रियासँगको सम्बन्ध देखाउँछ। जस्तै: कर्ता, कर्म, करण, सम्प्रदान, अपादान, सम्बन्ध, अधिकरण, सम्बोधन।", "Grammar", "nepali karak"),
        SeedItem("कति वटा वर्ण छन् नेपालीमा", "नेपाली वर्णमालामा ५० वटा वर्ण छन् (१३ स्वर वर्ण + ३७ व्यञ्जन वर्ण)।", "Grammar", "nepali barna letters"),
        SeedItem("नेपालीमा कति वटा लिङ्ग हुन्छन्", "नेपाली व्याकरणमा मुख्यतः तीन लिङ्ग हुन्छन्: पुल्लिङ्ग, स्त्रीलिङ्ग र नपुंसक लिङ्ग।", "Grammar", "nepali linga gender"),
        SeedItem("वचन भनेको के हो", "वचनले शब्दको संख्या (एकवचन वा बहुवचन) जनाउँछ। जस्तै: किताब (एकवचन), किताबहरू (बहुवचन)।", "Grammar", "nepali bachan singular plural"),
        SeedItem("सर्वनाम भनेको के हो", "नामको सट्टामा प्रयोग हुने शब्दलाई सर्वनाम भनिन्छ। जस्तै: म, तिमी, ऊ, हामी, यो, त्यो।", "Grammar", "nepali sarbanam"),

        // === Original G-Chat: EN <-> NP Translations ===
        SeedItem("translate hello to nepali", "Hello → नमस्ते (Namaste)", "Translate", "english nepali greeting"),
        SeedItem("translate thank you to nepali", "Thank you → धन्यवाद (Dhanyabad)", "Translate", "english nepali thanks"),
        SeedItem("translate good morning to nepali", "Good morning → शुभ प्रभात (Shubha Prabhat)", "Translate", "english nepali morning"),
        SeedItem("translate good night to nepali", "Good night → शुभ रात्री (Shubha Ratri)", "Translate", "english nepali night"),
        SeedItem("translate water to nepali", "Water → पानी (Pani)", "Translate", "english nepali pani"),
        SeedItem("translate love to nepali", "Love → माया (Maya)", "Translate", "english nepali maya"),
        SeedItem("translate friend to nepali", "Friend → साथी (Sathi)", "Translate", "english nepali sathi"),
        SeedItem("translate book to nepali", "Book → किताब / पुस्तक (Kitab / Pustak)", "Translate", "english nepali kitab"),
        SeedItem("translate school to nepali", "School → विद्यालय (Vidyalaya)", "Translate", "english nepali"),
        SeedItem("translate food to nepali", "Food → खाना (Khana)", "Translate", "english nepali khana"),
        SeedItem("translate mother to nepali", "Mother → आमा (Aama)", "Translate", "english nepali aama"),
        SeedItem("translate father to nepali", "Father → बुबा / बा (Buba / Ba)", "Translate", "english nepali buba"),
        SeedItem("नमस्ते english ma ke huncha", "नमस्ते → Hello / Greetings", "Translate", "nepali english namaste"),
        SeedItem("धन्यवाद english ma", "धन्यवाद → Thank you", "Translate", "nepali english dhanyabad"),

        // === Original G-Chat: Developer & Identity ===
        SeedItem("who is your developer", "I was developed by Ramesh Khanal — creator of G-Chat.", "About", "creator author ramesh khanal"),
        SeedItem("who developed you", "Ramesh Khanal built me. He is also a Nep-hop rap artist known as King Rk.", "About", "king rk creator ramesh"),
        SeedItem("ramesh khanal", "Ramesh Khanal is the developer of G-Chat and a Nep-hop artist known as King Rk.", "About", "developer creator"),
        SeedItem("who is king rk", "King Rk is an underground Nep-hop artist. Real name: Ramesh Khanal, from Kapilvastu, Nepal.", "About", "rapper nephop kapilvastu"),
        SeedItem("king rk first rap", "His first rap is Madhe Raat, published on his YouTube channel King Rk.", "About", "madhe raat song"),
        SeedItem("who made you", "Ramesh Khanal is my developer.", "About", "creator"),
        SeedItem("what is the full form of g-chat", "G-Chat stands for Global Chat, built by Ramesh Khanal as an ultra-lightweight offline smart chatbot.", "About", "full of g-chat name meaning"),
        SeedItem("what is the full of g-chat", "G-Chat stands for Global Chat, developed by Ramesh Khanal as an offline-capable smart chatbot.", "About", "full form gchat"),
        SeedItem("how does unlimited knowledge work", "Instead of bundling a giant 2–4 GB AI model, G-Chat stores facts in a compressed SQLite FTS4 index. You can teach new facts via 'learn: Q = A' or import unlimited .json, .csv, or .txt knowledge packs from your device — 100% offline.", "About", "unlimited knowledge sqlite fts import"),

        // === Original G-Chat: Casual Greetings & Chat ===
        SeedItem("k xaa", "Thik cha, tapai ko k cha ta?", "Chat", "k cha nepali greeting"),
        SeedItem("k cha", "Thik cha, hajur ko k cha?", "Chat", "k xaa nepali greeting"),
        SeedItem("oii", "Vannus hajur, k sahayog garau?", "Chat", "oy hey nepali"),
        SeedItem("k gardai chau", "Hajur ko prashna ko jawab dina tayar chu!", "Chat", "what doing nepali"),
        SeedItem("good morning", "Good morning ji! Have a productive day ahead.", "Chat", "morning greeting"),
        SeedItem("good night", "Good night! Sleep well and take care.", "Chat", "night greeting"),
        SeedItem("hey", "Heyy! What can I solve or look up for you offline?", "Chat", "hi hello greeting"),
        SeedItem("hi", "Yo! Ready offline — ask math, formulas, dates, or knowledge.", "Chat", "hey hello greeting"),
        SeedItem("hello", "Hello there! Ask anything, calculate math, or teach me something new.", "Chat", "hi hey greeting"),
        SeedItem("how are you", "I'm running fast and 100% offline! How are you doing?", "Chat", "greeting status"),
        SeedItem("namaste", "Namaste! Hajur ko din kasto cha?", "Chat", "greeting nepal"),
        SeedItem("thank you", "You're welcome! Happy to help offline anytime.", "Chat", "thanks dhanyabad"),
        SeedItem("bye", "Take care! Your offline knowledge stays saved right here.", "Chat", "goodbye see you"),

        // === Tech & Computer Basics ===
        SeedItem("what is cpu", "CPU (Central Processing Unit) is the primary processor of a computer that executes instructions and performs calculations.", "Tech", "computer hardware processor"),
        SeedItem("what is ram", "RAM (Random Access Memory) is fast temporary memory used by running apps and the OS; its contents clear when power turns off.", "Tech", "computer memory"),
        SeedItem("what is rom", "ROM (Read-Only Memory) stores permanent firmware instructions such as boot code.", "Tech", "computer memory"),
        SeedItem("what is an algorithm", "An algorithm is a clear, step-by-step procedure for solving a problem or performing a computation.", "Tech", "coding programming cs"),
        SeedItem("what is api", "An API (Application Programming Interface) is a contract allowing software components to communicate with each other.", "Tech", "coding software"),
        SeedItem("what is sql", "SQL (Structured Query Language) is used to create, query, update, and manage relational databases like SQLite.", "Tech", "database sqlite"),
        SeedItem("what is fts4", "FTS4 is SQLite's built-in Full-Text Search engine that indexes words so searching tens of thousands of entries takes milliseconds offline.", "Tech", "sqlite search index g-chat"),
        SeedItem("what is html", "HTML (HyperText Markup Language) defines the structure and content of web pages.", "Tech", "web coding"),
        SeedItem("what is binary", "Binary is a base-2 number system using only digits 0 and 1, representing the electrical off/on states used by digital computers.", "Tech", "cs numbers"),
        SeedItem("full form of pdf", "PDF stands for Portable Document Format.", "Tech", "acronym"),
        SeedItem("full form of usb", "USB stands for Universal Serial Bus.", "Tech", "acronym"),
        SeedItem("full form of url", "URL stands for Uniform Resource Locator.", "Tech", "acronym web"),
        SeedItem("full form of gps", "GPS stands for Global Positioning System.", "Tech", "acronym navigation"),

        // === Health & First Aid Basics (General Reference) ===
        SeedItem("first aid for minor burn", "Cool the burn under cool (not ice-cold) running water for 10–20 minutes, cover loosely with a clean non-stick cloth, and avoid popping blisters. Seek medical care for severe burns.", "Health", "burn safety emergency"),
        SeedItem("first aid for minor cut", "Wash hands, apply gentle pressure with clean gauze to stop bleeding, rinse the wound with clean water, and cover with a sterile bandage.", "Health", "cut bleeding safety"),
        SeedItem("how much water should i drink", "General guidance suggests roughly 2 to 3 liters of fluids daily depending on body size, climate, and physical activity.", "Health", "hydration water daily"),
        SeedItem("benefits of sleep", "Adequate sleep (7–9 hours for most adults) supports memory consolidation, immune function, mood regulation, and physical recovery.", "Health", "sleep rest wellness"),
        SeedItem("bmi categories", "Standard adult BMI ranges: Underweight (<18.5), Normal (18.5–24.9), Overweight (25.0–29.9), Obese (≥30). Try: bmi w=70 h=1.75", "Health", "body mass index weight height"),
    )

    const val CURRENT_SEED_VERSION = 7

    fun toEntities(): List<KnowledgeEntity> {
        val now = System.currentTimeMillis()
        val combined = items +
            WorldKnowledgePacks.allSeedItems() +
            WorldHistoryAndSciencePack.allSeedItems() +
            GlobalFiguresPack.allSeedItems() +
            DefinitionsGrammarAndCodingPack.allSeedItems() +
            CountrySymbolsData.allSeedItems() +
            WorldReligionsPack.allSeedItems() +
            NepalDetailedPack.allSeedItems() +
            com.example.engine.LogicPuzzleEngine.allSeedItems() +
            com.example.engine.NumberTheoryEngine.allSeedItems() +
            AlphabetAndLanguagesPack.allSeedItems()
        val baseEntities = combined.map { item ->
            KnowledgeEntity(
                question = item.q,
                normalizedQuestion = KnowledgeRepository.normalize(item.q),
                answer = item.a,
                category = item.category,
                keywords = item.keywords,
                isUserAdded = false,
                updatedAt = now,
            )
        }
        return baseEntities + WorldCountriesData.toKnowledgeEntities()
    }
}
