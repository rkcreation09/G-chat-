package com.example.data

import com.example.data.SeedKnowledge.SeedItem
import com.example.engine.BotReply
import java.util.Locale

/**
 * Comprehensive offline reference pack covering:
 * - Core Physics, Chemistry, Biology & Everyday Definitions ("what is sound", "what is heat", etc.)
 * - Detailed English Grammar (Parts of Speech, All 12 Tenses, Voice, Speech, Clauses, Articles, etc.)
 * - Coding & Web Development (HTML, CSS, JavaScript, Python, Kotlin, Java, C/C++, SQL, Git, APIs, OOP, etc.)
 */
object DefinitionsGrammarAndCodingPack {

    data class DefEntry(
        val key: String,
        val aliases: List<String>,
        val title: String,
        val definition: String,
        val details: String,
        val category: String,
    )

    val definitions: List<DefEntry> = listOf(
        DefEntry("sound", listOf("sound", "acoustic"), "Sound", "Sound is a form of energy produced by vibrating objects that travels through a medium (solid, liquid, or gas) as longitudinal mechanical waves.", "• Speed in dry air (20°C): ~343 m/s | Water: ~1,480 m/s | Steel: ~5,960 m/s\n• Cannot travel through a vacuum (no particles to vibrate!)\n• Human hearing range: 20 Hz to 20,000 Hz (20 kHz)\n• Pitch depends on Frequency (Hz); Loudness depends on Amplitude / Decibels (dB).\n• Echo: reflection of sound off a hard surface (needs ≥17 m gap in air).", "Science"),
        DefEntry("heat", listOf("heat", "thermal energy"), "Heat", "Heat is the transfer of thermal energy from a warmer object to a cooler object due to a temperature difference.", "• SI unit: Joule (J); also measured in calories (1 cal = 4.184 J)\n• 3 modes of transfer:\n  1. Conduction: direct contact (mostly solids, e.g., metal spoon)\n  2. Convection: fluid circulation (liquids & gases, e.g., boiling water, sea breeze)\n  3. Radiation: electromagnetic waves (needs no medium, e.g., sunlight!)\n• Heat ≠ Temperature: Heat is total energy transferred; temperature measures average particle motion.", "Science"),
        DefEntry("temperature", listOf("temperature", "temp"), "Temperature", "Temperature is the measure of the average kinetic energy of particles in a substance — telling us how hot or cold it is.", "• Scales: Celsius (°C), Fahrenheit (°F), Kelvin (K — SI unit)\n• Absolute zero: 0 K = −273.15°C (particles have minimum motion)\n• Water freezes: 0°C (32°F) | Boils: 100°C (212°F)\n• Conversions: F = (9/5)C + 32  |  K = C + 273.15", "Science"),
        DefEntry("light", listOf("light", "optics"), "Light", "Light is a form of electromagnetic radiation visible to the human eye, traveling as transverse waves (and particles called photons).", "• Speed in vacuum (c): 299,792,458 m/s (~300,000 km/s)\n• Travels in straight lines; needs NO medium.\n• Visible spectrum (VIBGYOR): Violet (~380 nm) to Red (~700 nm)\n• Key behaviors: Reflection (mirrors), Refraction (lenses/rainbows), Diffraction, Scattering (why sky is blue!).", "Science"),
        DefEntry("electricity", listOf("electricity", "electric charge"), "Electricity", "Electricity is the flow or presence of electric charge (usually electrons) that powers lights, motors, phones, and computers.", "• Current (I): flow rate of charge, measured in Amperes (A)\n• Voltage (V): electric potential push, measured in Volts (V)\n• Resistance (R): opposition to flow, measured in Ohms (Ω)\n• Ohm's Law: V = I × R  |  Power: P = V × I (Watts)\n• AC (Alternating Current): grid power | DC (Direct Current): batteries & phones.", "Science"),
        DefEntry("magnetism", listOf("magnetism", "magnet"), "Magnetism", "Magnetism is a physical force produced by moving electric charges that causes attraction or repulsion between magnetic materials (like iron, nickel, cobalt).", "• Every magnet has a North and South pole (cannot be separated into one pole).\n• Like poles repel; opposite poles attract.\n• Earth acts like a giant magnet protecting us from solar wind and guiding compasses.", "Science"),
        DefEntry("energy", listOf("energy"), "Energy", "Energy is the capacity to do work or cause change. By the Law of Conservation, energy cannot be created or destroyed — only transformed.", "• SI unit: Joule (J)\n• Kinetic energy (motion): KE = ½mv²\n• Potential energy (position): PE = mgh\n• Forms: thermal, sound, light, electrical, chemical, nuclear, mechanical.", "Science"),
        DefEntry("force", listOf("force"), "Force", "A force is a push or pull acting on an object that can change its speed, direction, or shape.", "• SI unit: Newton (N)\n• Newton's 2nd Law: F = m × a\n• Contact forces: friction, tension, normal, air resistance.\n• Non-contact forces: gravity, magnetic, electrostatic.", "Science"),
        DefEntry("friction", listOf("friction"), "Friction", "Friction is a force that opposes the relative motion between two surfaces touching each other.", "• Types: Static (at rest), Kinetic/Sliding, Rolling, Fluid (drag).\n• Useful for walking, braking cars, writing with a pen.\n• Reduced by oil/lubricants, ball bearings, and smooth surfaces.", "Science"),
        DefEntry("pressure", listOf("pressure"), "Pressure", "Pressure is the force applied perpendicularly per unit area of a surface.", "• Formula: P = F / A  |  SI unit: Pascal (Pa = N/m²)\n• Sharp knives cut easily because tiny area creates high pressure.\n• Fluid pressure increases with depth: P = ρgh\n• Standard atmospheric pressure at sea level: 101.3 kPa (1 atm).", "Science"),
        DefEntry("work", listOf("work in physics", "work"), "Work (Physics)", "In physics, work is done when a force moves an object through a distance in the direction of the force.", "• Formula: W = F × d × cos(θ)  |  SI unit: Joule (J)\n• Holding a heavy box without moving it = 0 J of physics work!", "Science"),
        DefEntry("power", listOf("power in physics", "power"), "Power (Physics)", "Power is the rate at which work is done or energy is transferred.", "• Formula: P = W / t  |  SI unit: Watt (W = J/s)\n• 1 horsepower (hp) ≈ 746 Watts | 1 kW = 1,000 Watts.", "Science"),
        DefEntry("speed", listOf("speed"), "Speed", "Speed is the distance traveled per unit time (a scalar quantity — magnitude only, no direction).", "• Formula: Speed = Distance / Time  |  SI unit: m/s (1 m/s = 3.6 km/h).", "Science"),
        DefEntry("velocity", listOf("velocity"), "Velocity", "Velocity is the rate of change of displacement in a specific direction (a vector quantity).", "• Formula: v = displacement / time  |  SI unit: m/s\n• An object moving in a circle at constant speed still has changing velocity because its direction keeps changing!", "Science"),
        DefEntry("acceleration", listOf("acceleration"), "Acceleration", "Acceleration is the rate at which velocity changes over time.", "• Formula: a = (v − u) / t  |  SI unit: m/s²\n• Deceleration (negative acceleration) means slowing down.", "Science"),
        DefEntry("momentum", listOf("momentum"), "Momentum", "Momentum is the 'quantity of motion' of a moving object, equal to its mass multiplied by its velocity.", "• Formula: p = m × v  |  SI unit: kg·m/s\n• Law of Conservation of Momentum: total momentum stays constant in a closed collision.", "Science"),
        DefEntry("inertia", listOf("inertia"), "Inertia", "Inertia is the tendency of an object to stay at rest or keep moving at constant velocity unless an external force acts on it.", "• Newton's 1st Law is called the Law of Inertia.\n• Greater mass = greater inertia (harder to start or stop a truck than a bicycle).", "Science"),
        DefEntry("mass", listOf("mass"), "Mass", "Mass is the amount of matter inside an object. It stays the same everywhere in the universe.", "• SI unit: kilogram (kg)\n• Measured with a beam balance (unlike weight, which changes with gravity!).", "Science"),
        DefEntry("weight", listOf("weight"), "Weight", "Weight is the gravitational force pulling on an object's mass.", "• Formula: W = m × g  |  SI unit: Newton (N)\n• On the Moon (g ≈ 1.62 m/s²), your weight is ~1/6th of your Earth weight, even though your mass is unchanged!", "Science"),
        DefEntry("density", listOf("density"), "Density", "Density measures how tightly mass is packed inside a given volume.", "• Formula: ρ = m / V  |  SI unit: kg/m³ (or g/cm³)\n• Water density: ~1 g/cm³ (objects denser sink; less dense float — like ice!).", "Science"),
        DefEntry("matter", listOf("matter"), "Matter", "Matter is anything that has mass and takes up space (volume).", "• Main states: Solid (fixed shape & volume), Liquid (fixed volume, flows), Gas (fills container), Plasma (ionized hot gas like stars & lightning).", "Science"),
        DefEntry("atom", listOf("atom"), "Atom", "An atom is the smallest basic unit of a chemical element that retains its chemical properties.", "• Center (Nucleus): Protons (+) and Neutrons (0)\n• Outer shells: Electrons (−)\n• Atoms are over 99.9% empty space!", "Science"),
        DefEntry("molecule", listOf("molecule"), "Molecule", "A molecule is a group of two or more atoms bonded together chemically (e.g., H₂O, O₂, CO₂).", "• Can contain identical atoms (O₂) or different elements (H₂O).", "Science"),
        DefEntry("element", listOf("element"), "Element", "A chemical element is a pure substance made of only one type of atom, defined by its atomic number (proton count).", "• 118 confirmed elements on the Periodic Table (e.g., Hydrogen H, Carbon C, Oxygen O, Gold Au).", "Science"),
        DefEntry("compound", listOf("compound"), "Compound", "A compound is a pure substance formed when two or more different elements bond chemically in a fixed ratio.", "• Examples: Water (H₂O), Salt (NaCl), Carbon dioxide (CO₂).\n• Properties differ completely from its individual elements.", "Science"),
        DefEntry("mixture", listOf("mixture"), "Mixture", "A mixture is a physical combination of two or more substances that keep their own properties and can be separated physically.", "• Homogeneous (uniform, e.g., salt water, air) vs Heterogeneous (uneven, e.g., sand & water, salad).", "Science"),
        DefEntry("acid", listOf("acid", "acids"), "Acid", "An acid is a substance that releases hydrogen ions (H⁺) in water, tastes sour, and has a pH below 7.", "• Turns blue litmus paper RED.\n• Examples: Lemon juice (citric), Vinegar (acetic), Stomach acid (HCl).", "Science"),
        DefEntry("base", listOf("base", "alkali"), "Base", "A base is a substance that accepts H⁺ ions (or releases OH⁻ in water), feels slippery, tastes bitter, and has a pH above 7.", "• Turns red litmus paper BLUE.\n• Examples: Soap, baking soda, ammonia, sodium hydroxide.", "Science"),
        DefEntry("ph", listOf("ph", "ph scale"), "pH Scale", "The pH scale measures how acidic or basic a water-based solution is, ranging from 0 to 14.", "• pH 0–6.9: Acidic | pH 7: Neutral (pure water) | pH 7.1–14: Basic (alkaline)\n• Logarithmic: each step changes acidity 10×!", "Science"),
        DefEntry("cell", listOf("cell", "biology cell"), "Cell", "The cell is the smallest structural and functional unit of all living organisms.", "• Prokaryotic (no nucleus, e.g., bacteria) vs Eukaryotic (has nucleus, e.g., plants, animals).\n• Plant cells add a rigid cell wall, large central vacuole, and chloroplasts for photosynthesis.", "Science"),
        DefEntry("ecosystem", listOf("ecosystem"), "Ecosystem", "An ecosystem is a community of living organisms (biotic) interacting with non-living components like air, water, and soil (abiotic).", "• Roles: Producers (plants) → Consumers (animals) → Decomposers (fungi/bacteria).", "Science"),
        DefEntry("evaporation", listOf("evaporation"), "Evaporation", "Evaporation is the process where liquid turns into vapor/gas at the surface at temperatures BELOW its boiling point.", "• Causes cooling (like sweat cooling your skin!).\n• Faster with heat, wind, low humidity, and large surface area.", "Science"),
        DefEntry("condensation", listOf("condensation"), "Condensation", "Condensation is the change of state from gas (vapor) back into liquid when cooled.", "• Causes morning dew, fog, clouds, and water droplets outside a cold glass.", "Science"),
        DefEntry("sublimation", listOf("sublimation"), "Sublimation", "Sublimation is when a solid turns DIRECTLY into a gas without passing through the liquid state.", "• Examples: Dry ice (solid CO₂), camphor, naphthalene balls (mothballs).", "Science"),
        DefEntry("osmosis", listOf("osmosis"), "Osmosis", "Osmosis is the movement of water molecules through a semi-permeable membrane from high water concentration to low water concentration.", "• How plant roots absorb water from soil and how kidneys balance fluids.", "Science"),
        DefEntry("diffusion", listOf("diffusion"), "Diffusion", "Diffusion is the spontaneous spreading of particles from high concentration to low concentration until evenly distributed.", "• Example: Perfume scent filling a room or oxygen entering your blood in lungs.", "Science"),
        DefEntry("wave", listOf("wave", "waves"), "Wave", "A wave is a repeating disturbance that transfers energy from one place to another without permanently moving matter.", "• Transverse (light, water ripples) vs Longitudinal (sound).\n• Key equation: v = f × λ (speed = frequency × wavelength).", "Science"),
        DefEntry("frequency", listOf("frequency"), "Frequency", "Frequency is the number of complete wave cycles or vibrations occurring per second.", "• Unit: Hertz (Hz = cycles/second)\n• Formula: f = 1 / T (where T is time period).", "Science"),
        DefEntry("reflection", listOf("reflection"), "Reflection", "Reflection is the bouncing back of light, sound, or waves when they hit a smooth barrier.", "• Law of Reflection: Angle of Incidence (i) = Angle of Reflection (r).", "Science"),
        DefEntry("refraction", listOf("refraction"), "Refraction", "Refraction is the bending of light or waves when passing from one medium into another of different density (like air to water).", "• Makes a straw look bent in a glass of water and enables eyeglasses, cameras, and rainbows!", "Science"),
        DefEntry("greenhouse effect", listOf("greenhouse effect", "global warming"), "Greenhouse Effect", "The natural process where gases like CO₂, methane, and water vapor trap outgoing heat in Earth's atmosphere, keeping the planet warm enough for life.", "• Excess human greenhouse gas emissions intensify this warming → Climate Change / Global Warming.", "Science"),
        DefEntry("ozone layer", listOf("ozone layer", "ozone"), "Ozone Layer", "A protective layer of ozone gas (O₃) in the Stratosphere (~15–35 km up) that absorbs most harmful ultraviolet (UV) radiation from the Sun.", "• CFCs damaged it in the 20th century; global action (Montreal Protocol) is helping it recover!", "Science"),
        DefEntry("earthquake", listOf("earthquake"), "Earthquake", "An earthquake is a sudden shaking of Earth's surface caused by energy released when tectonic plates slip along a fault line.", "• Measured by Seismograph using Moment Magnitude / Richter scale.\n• Focus (hypocenter): underground break point; Epicenter: point directly above on the surface.", "Science"),
        DefEntry("volcano", listOf("volcano"), "Volcano", "A volcano is an opening in Earth's crust where molten rock (magma/lava), ash, and hot gases escape from deep inside the planet.", "• Underground = magma | On surface = lava.", "Science"),
        DefEntry("vacuum", listOf("vacuum"), "Vacuum", "A vacuum is a space completely (or nearly) empty of matter and air particles.", "• Light travels easily through a vacuum; sound cannot travel through a vacuum.", "Science"),
        DefEntry("plasma", listOf("plasma"), "Plasma", "Plasma is the 4th state of matter — a superheated ionized gas containing free electrons and positive ions.", "• Makes up >99% of visible matter in the universe (stars, Sun, lightning, neon signs).", "Science"),
        DefEntry("black hole", listOf("black hole"), "Black Hole", "A black hole is a region in space where gravity is so immense that nothing — not even light — can escape past its event horizon.", "• Formed when massive stars collapse; Sagittarius A* sits at the center of our Milky Way.", "Science"),
    )

    val grammarTopics: List<DefEntry> = listOf(
        DefEntry(
            "english grammar",
            listOf("english grammar", "grammar guide", "grammar rules", "all grammar", "grammar in detail"),
            "English Grammar — Complete Guide",
            "English grammar is the complete rulebook for building clear, accurate sentences using words, phrases, clauses, tenses, and punctuation.",
            "Core Chapters (ask any one for full details & examples!):\n1. Parts of Speech (8): Noun, Pronoun, Verb, Adjective, Adverb, Preposition, Conjunction, Interjection\n2. All 12 Tenses (Past, Present, Future × 4 aspects)\n3. Articles (a, an, the)\n4. Active & Passive Voice\n5. Direct & Indirect (Reported) Speech\n6. Subject-Verb Agreement\n7. Prepositions & Conjunctions\n8. Types of Sentences (Declarative, Interrogative, Imperative, Exclamatory)\n9. Clauses & Phrases\n10. Conditionals (Zero, 1st, 2nd, 3rd)\n11. Modal Verbs (can, could, may, might, must, should, will, would)\n12. Degrees of Comparison (big, bigger, biggest)\n13. Punctuation Rules & Question Tags\n14. Gerund vs Infinitive & Common Mistakes",
            "Grammar",
        ),
        DefEntry(
            "parts of speech",
            listOf("parts of speech", "8 parts of speech", "word classes"),
            "8 Parts of Speech (Detailed)",
            "Every English word belongs to one of 8 functional categories depending on how it acts inside a sentence.",
            "1. Noun — names person, place, thing, idea (Ram, Nepal, pen, honesty).\n2. Pronoun — replaces a noun (he, she, it, they, who, mine).\n3. Verb — action or state of being (run, write, is, seem, think).\n4. Adjective — describes a noun/pronoun (tall, blue, brave, three).\n5. Adverb — modifies verb, adjective, or adverb (quickly, very, yesterday, never).\n6. Preposition — shows position/time/relation (in, on, at, under, between, from).\n7. Conjunction — joins words/clauses (and, but, or, because, although, if).\n8. Interjection — sudden emotion (Wow!, Oh!, Alas!, Hurray!).",
            "Grammar",
        ),
        DefEntry(
            "tenses",
            listOf("tenses", "12 tenses", "all tenses", "english tense", "tense chart", "tense formula"),
            "All 12 English Tenses (Formulas & Examples)",
            "English combines 3 Times (Present, Past, Future) × 4 Aspects (Simple, Continuous, Perfect, Perfect Continuous).",
            "PRESENT:\n• Simple (S + V1/s): She reads books.\n• Continuous (S + am/is/are + V-ing): She is reading.\n• Perfect (S + has/have + V3): She has read.\n• Perf. Cont. (S + has/have been + V-ing): She has been reading for 2 hours.\n\nPAST:\n• Simple (S + V2): She read yesterday.\n• Continuous (S + was/were + V-ing): She was reading.\n• Perfect (S + had + V3): She had read before I arrived.\n• Perf. Cont. (S + had been + V-ing): She had been reading.\n\nFUTURE:\n• Simple (S + will + V1): She will read.\n• Continuous (S + will be + V-ing): She will be reading.\n• Perfect (S + will have + V3): She will have read.\n• Perf. Cont. (S + will have been + V-ing): She will have been reading.",
            "Grammar",
        ),
        DefEntry(
            "articles",
            listOf("articles", "a an the", "use of articles", "use of a an the"),
            "Articles: A, An, The",
            "Articles clarify whether a noun is general (indefinite: a/an) or specific/known (definite: the).",
            "• A — before singular countable nouns starting with a consonant SOUND (a book, a university [yu-sound], a one-rupee coin [w-sound]).\n• AN — before singular countable nouns starting with a vowel SOUND (an apple, an hour [silent h!], an honest man, an MBA [em-sound]).\n• THE — before specific/unique/previously mentioned nouns, rivers, oceans, mountain ranges, superlatives, holy books, musical instruments (the Sun, the Himalayas, the best, the Nile).\n• Zero article — plural/uncountable nouns in general (Water is vital. Dogs are loyal.).",
            "Grammar",
        ),
        DefEntry(
            "voice",
            listOf("active passive", "passive voice rules", "active and passive voice", "voice rules"),
            "Active & Passive Voice (Rules)",
            "In Active voice, the subject DOES the action. In Passive voice, the object RECEIVES the action (focus shifts to the action/result).",
            "General formula: Object + be-verb (matching tense) + V3 (past participle) + by + Subject.\n• Simple Present: Ram eats rice → Rice is eaten by Ram.\n• Present Cont.: She is writing a letter → A letter is being written by her.\n• Present Perfect: He has done it → It has been done by him.\n• Simple Past: They won the match → The match was won by them.\n• Simple Future: I will help you → You will be helped by me.\n• Modal: You must obey rules → Rules must be obeyed by you.",
            "Grammar",
        ),
        DefEntry(
            "direct and indirect speech",
            listOf("direct indirect", "reported speech", "narration", "direct and indirect speech"),
            "Direct & Indirect (Reported) Speech",
            "Direct speech quotes exact words inside quotation marks. Indirect speech reports the meaning without quotes, usually shifting tense back one step.",
            "Tense backshift (when reporting verb is past, e.g., 'said'):\n• am/is/are → was/were\n• Simple Present → Simple Past ('I play' → he said he played)\n• Present Cont. → Past Cont.\n• Simple Past → Past Perfect ('I went' → she said she had gone)\n• will → would | can → could | may → might\nTime/place shifts:\n• today → that day | yesterday → the previous day | tomorrow → the next day | now → then | here → there | this → that.\nException: Universal truths stay present! ('The Sun rises in the east.')",
            "Grammar",
        ),
        DefEntry(
            "subject verb agreement",
            listOf("subject verb agreement", "sva", "verb agreement"),
            "Subject–Verb Agreement Rules",
            "A singular subject takes a singular verb (is, has, plays); a plural subject takes a plural verb (are, have, play).",
            "• He runs. / They run.\n• Subjects joined by 'and' → plural (Ram and Hari are here).\n• 'Either…or' / 'Neither…nor' → verb matches the CLOSER subject.\n• Indefinite pronouns (everyone, each, nobody, someone, either) → SINGULAR! (Everyone is ready.)\n• Collective nouns acting as one unit → singular (The team is winning).\n• News, mathematics, physics → singular (Mathematics is fun).",
            "Grammar",
        ),
        DefEntry(
            "prepositions",
            listOf("preposition", "prepositions", "in on at"),
            "Prepositions (IN, ON, AT & More)",
            "Prepositions link nouns/pronouns to time, place, direction, or relationships.",
            "TIME:\n• AT = exact time (at 7 AM, at night, at noon)\n• ON = days & dates (on Monday, on May 5, on my birthday)\n• IN = months, years, seasons, long periods (in 2026, in June, in winter, in the morning)\nPLACE:\n• AT = exact point/address (at the door, at the bus stop)\n• ON = surface (on the table, on the wall, on the bus)\n• IN = enclosed area/city/country (in Kathmandu, in Nepal, in a box)",
            "Grammar",
        ),
        DefEntry(
            "conditionals",
            listOf("conditional", "conditionals", "if clauses", "zero first second third conditional"),
            "English Conditionals (0, 1st, 2nd, 3rd)",
            "Conditionals express 'if…then' cause-and-effect situations based on how real or imaginary they are.",
            "• Zero (always true): If + Present, Present → If you heat ice, it melts.\n• First (real future): If + Present, will + V1 → If it rains, I will stay home.\n• Second (unreal present): If + Past, would + V1 → If I were a bird, I would fly.\n• Third (past regret): If + had + V3, would have + V3 → If I had studied, I would have passed.",
            "Grammar",
        ),
        DefEntry(
            "modal verbs",
            listOf("modal", "modals", "modal verbs"),
            "Modal Verbs (Helping Verbs)",
            "Modals express ability, permission, possibility, necessity, or advice — always followed by base verb (V1) without 'to'.",
            "• Can / Could: ability & polite request\n• May / Might: permission & possibility\n• Must / Have to: strong obligation\n• Should / Ought to: advice & duty\n• Will / Would: future, willingness & polite offers\nExample: You should study (NOT 'should to study' or 'should studies').",
            "Grammar",
        ),
        DefEntry(
            "punctuation",
            listOf("punctuation", "punctuation marks", "comma semicolon"),
            "Punctuation Marks Guide",
            "Punctuation gives rhythm, pause, and exact meaning to written sentences.",
            "• Period (.) — ends statements.\n• Comma (,) — short pause, lists, clauses.\n• Question mark (?) — direct questions.\n• Exclamation (!) — strong emotion.\n• Colon (:) — introduces a list, quote, or explanation.\n• Semicolon (;) — connects two closely related complete sentences.\n• Apostrophe (') — possession (Ram's book) or contractions (don't = do not).\n• Quotation marks (\" \") — direct speech or titles.",
            "Grammar",
        ),
        DefEntry(
            "degrees of comparison",
            listOf("degrees of comparison", "comparative", "superlative"),
            "Degrees of Comparison",
            "Adjectives and adverbs compare 1, 2, or 3+ things using Positive, Comparative, and Superlative forms.",
            "• Short words: tall → taller → tallest | big → bigger → biggest\n• Long words (2+ syllables): beautiful → more beautiful → most beautiful\n• Irregular: good → better → best | bad → worse → worst | little → less → least | many/much → more → most\nTip: Always use 'than' with comparative (taller than me) and 'the' with superlative (the tallest).",
            "Grammar",
        ),
        DefEntry(
            "question tags",
            listOf("question tag", "question tags", "tag question"),
            "Question Tags Rules",
            "Short mini-questions added at the end of statements to confirm agreement.",
            "Rule: Positive statement → NEGATIVE tag | Negative statement → POSITIVE tag!\n• You are smart, aren't you?\n• She doesn't smoke, does she?\n• I am right, aren't I? (special rule!)\n• Let's go, shall we?\n• Close the door, will you?",
            "Grammar",
        ),
        DefEntry(
            "types of sentences",
            listOf("types of sentences", "kinds of sentences", "sentence types"),
            "Types of Sentences",
            "Classified by purpose (4) and by clause structure (4).",
            "BY PURPOSE:\n1. Declarative (statement): Nepal is beautiful.\n2. Interrogative (question): Where do you live?\n3. Imperative (command/request): Open the book.\n4. Exclamatory (emotion): What a view!\n\nBY STRUCTURE:\n1. Simple (1 independent clause)\n2. Compound (2 independent + FANBOYS: for, and, nor, but, or, yet, so)\n3. Complex (1 independent + 1+ dependent clause)\n4. Compound-Complex (2+ independent + 1+ dependent)",
            "Grammar",
        ),
    )

    val codingTopics: List<DefEntry> = listOf(
        DefEntry(
            "coding",
            listOf("coding", "programming", "programming languages", "code guide", "learn coding"),
            "Coding & Programming Guide",
            "Coding is writing clear, step-by-step instructions in a programming language so computers, phones, and websites can solve problems.",
            "Popular Languages (ask any one for syntax & code example!):\n• HTML — structure of web pages\n• CSS — styling, colors, layout (Flexbox/Grid)\n• JavaScript (JS) — interactivity on websites & Node.js servers\n• Python — AI, data science, automation, beginner-friendly\n• Kotlin — official modern Android app language (G-Chat uses Kotlin!)\n• Java — enterprise backends & Android\n• C / C++ — fast OS, games, embedded systems\n• SQL — querying databases (like SQLite inside G-Chat!)\n• Core Concepts: variables, data types, loops, conditions, functions, arrays, OOP, Git, REST API.",
            "Coding",
        ),
        DefEntry(
            "html",
            listOf("html", "html5", "html code", "html boilerplate"),
            "HTML (HyperText Markup Language)",
            "HTML builds the skeleton/structure of every website using semantic tags enclosed in angle brackets < >.",
            "Basic Boilerplate:\n<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n  <meta charset=\"UTF-8\">\n  <title>My Page</title>\n</head>\n<body>\n  <h1>Hello World!</h1>\n  <p>Paragraph text here.</p>\n  <a href=\"https://example.com\">Link</a>\n  <img src=\"pic.jpg\" alt=\"Photo\">\n</body>\n</html>\n\nKey tags: <h1>–<h6>, <p>, <div>, <span>, <ul>/<li>, <form>, <input>, <button>, <table>, <header>, <nav>, <main>, <footer>.",
            "Coding",
        ),
        DefEntry(
            "css",
            listOf("css", "css3", "flexbox", "css grid"),
            "CSS (Cascading Style Sheets)",
            "CSS controls how HTML looks — colors, fonts, spacing, borders, animations, and responsive layouts.",
            "Example:\nbody {\n  font-family: sans-serif;\n  background: #0f1014;\n  color: #f5f5f5;\n}\n.card {\n  display: flex;\n  gap: 12px;\n  padding: 16px;\n  border-radius: 12px;\n}\n\nBox Model: Content → Padding → Border → Margin.\nLayouts: Flexbox (1D row/column) & CSS Grid (2D rows + columns).\nResponsive: @media (max-width: 600px) { ... }",
            "Coding",
        ),
        DefEntry(
            "javascript",
            listOf("javascript", "js code", "js syntax", "ecmascript"),
            "JavaScript (JS)",
            "JavaScript is the programming language of the web — bringing interactivity, animations, events, API calls, and server logic (Node.js) to life.",
            "Modern ES6+ Example:\nconst greet = (name) => `Hello, \${name}!`;\nconsole.log(greet(\"Nepal\"));\n\nconst nums = [1, 2, 3, 4];\nconst doubled = nums.map(n => n * 2); // [2, 4, 6, 8]\n\n// DOM event\ndocument.querySelector(\"#btn\").addEventListener(\"click\", () => {\n  alert(\"Clicked!\");\n});\n\nKeywords: let (mutable), const (constant), function, =>, async/await, fetch(), try/catch.\nRule: Always prefer === (strict equality) over ==!",
            "Coding",
        ),
        DefEntry(
            "python",
            listOf("python", "python code", "python syntax"),
            "Python",
            "Python is a clean, readable, beginner-friendly language widely used in AI, machine learning, web backends, automation, and science.",
            "Example:\ndef is_prime(n):\n    if n < 2: return False\n    for i in range(2, int(n**0.5) + 1):\n        if n % i == 0: return False\n    return True\n\nprint([x for x in range(20) if is_prime(x)])\n# [2, 3, 5, 7, 11, 13, 17, 19]\n\nKey traits: indentation defines blocks; dynamic typing; huge library ecosystem (NumPy, Pandas, PyTorch, Flask).",
            "Coding",
        ),
        DefEntry(
            "kotlin",
            listOf("kotlin", "kotlin code", "kotlin syntax"),
            "Kotlin",
            "Kotlin is a modern, null-safe, concise JVM language — Google's preferred language for Android development (and powers G-Chat!).",
            "Example:\ndata class User(val name: String, val age: Int)\n\nfun greet(user: User?): String =\n    \"Namaste, \${user?.name ?: \"Guest\"}!\"\n\nval nums = listOf(1, 2, 3, 4).filter { it % 2 == 0 }\n\nKey features: val (immutable) vs var (mutable), null safety (?, ?:), coroutines, data classes, Jetpack Compose UI.",
            "Coding",
        ),
        DefEntry(
            "java",
            listOf("java", "java code", "java syntax"),
            "Java",
            "Java is a strongly-typed, object-oriented language running on the JVM ('Write Once, Run Anywhere'), powering enterprise systems and Android.",
            "Example:\npublic class Main {\n  public static void main(String[] args) {\n    System.out.println(\"Hello World!\");\n  }\n}\n\nKey concepts: classes, interfaces, inheritance, collections (ArrayList, HashMap), garbage collection.",
            "Coding",
        ),
        DefEntry(
            "c language",
            listOf("c language", "c programming", "c code"),
            "C Programming Language",
            "C is a fast, low-level systems language created by Dennis Ritchie (1972) — foundation of Linux, Windows kernels, compilers, and embedded chips.",
            "Example:\n#include <stdio.h>\nint main() {\n    printf(\"Hello World!\\n\");\n    return 0;\n}\n\nStrengths: manual memory control (pointers), tiny overhead, blazing speed.",
            "Coding",
        ),
        DefEntry(
            "c++",
            listOf("cpp", "c++", "c plus plus"),
            "C++",
            "C++ extends C with Object-Oriented Programming, templates, and the STL — used in 3D game engines (Unreal), browsers, and high-frequency systems.",
            "Example:\n#include <iostream>\nint main() {\n    std::cout << \"Hello C++!\\n\";\n}",
            "Coding",
        ),
        DefEntry(
            "sql",
            listOf("sql", "sqlite", "sql query", "database query"),
            "SQL (Structured Query Language)",
            "SQL creates, reads, updates, and deletes data inside relational databases like SQLite, PostgreSQL, and MySQL.",
            "Core CRUD Commands:\n• CREATE TABLE users (id INT PRIMARY KEY, name TEXT);\n• INSERT INTO users (id, name) VALUES (1, 'Ramesh');\n• SELECT name FROM users WHERE id = 1;\n• UPDATE users SET name = 'King Rk' WHERE id = 1;\n• DELETE FROM users WHERE id = 1;\n\nClauses: WHERE, ORDER BY, GROUP BY, HAVING, JOIN (INNER/LEFT/RIGHT), LIMIT.",
            "Coding",
        ),
        DefEntry(
            "json",
            listOf("json", "json format"),
            "JSON (JavaScript Object Notation)",
            "JSON is a lightweight, human-readable text format for storing and exchanging structured data between apps and servers.",
            "Example:\n{\n  \"app\": \"G-Chat\",\n  \"offline\": true,\n  \"version\": 4,\n  \"features\": [\"math\", \"essays\", \"vault\"]\n}\nRules: double quotes on keys/strings, no trailing commas.",
            "Coding",
        ),
        DefEntry(
            "git",
            listOf("git commands", "github", "git basics"),
            "Git Essential Commands",
            "Git tracks every change in your code and lets teams collaborate safely with branches.",
            "• git init — start repo\n• git status — check changed files\n• git add . — stage changes\n• git commit -m \"msg\" — save snapshot\n• git push / git pull — sync remote\n• git branch / git checkout -b feat — branch safely\n• git merge feat — combine changes",
            "Coding",
        ),
        DefEntry(
            "oop",
            listOf("oop", "object oriented programming", "four pillars of oop"),
            "OOP (Object-Oriented Programming)",
            "OOP organizes code into reusable objects bundling data (fields) and behavior (methods).",
            "4 Pillars:\n1. Encapsulation — hide internal details behind safe methods.\n2. Abstraction — expose only what's essential.\n3. Inheritance — reuse/extend parent class behavior.\n4. Polymorphism — one interface, multiple forms/behaviors.",
            "Coding",
        ),
    )

    fun allSeedItems(): List<SeedItem> {
        return (definitions + grammarTopics + codingTopics).map { d ->
            SeedItem(
                q = d.title.lowercase(Locale.US),
                a = "${d.definition}\n\n${d.details}",
                category = d.category,
                keywords = (d.aliases + d.key + d.category.lowercase(Locale.US) + "definition what is rules code example").joinToString(" "),
            )
        }
    }

    fun lookupDirect(rawNormalized: String): BotReply? {
        val q = rawNormalized.trim().lowercase(Locale.US)
            .replace(Regex("""[?.!]+$"""), "")
            .trim()

        // Don't steal essays ("essay on sound")
        if (Regex("""\b(essay|composition|paragraph|write about)\b""").containsMatchIn(q)) return null

        val all = definitions + grammarTopics + codingTopics

        // Strip common framing questions: "what is sound", "define heat", "definition of light", "tell me about html"
        val core = q.replace(
            Regex("""^(?:what is|what's|whats|what are|define|definition of|meaning of|explain|tell me about|about|guide to|learn|how to use|rules of|syntax of|example of|code of|give me)\s+(?:a\s+|an\s+|the\s+)?"""),
            "",
        ).trim()

        // Exact alias / key match on stripped core OR full query (prefer longest match!)
        val exactMatch = all
            .flatMap { e -> (e.aliases + e.key).map { it to e } }
            .sortedByDescending { it.first.length }
            .firstOrNull { (alias, _) ->
                core == alias || q == alias
            }
            ?.second

        if (exactMatch != null) {
            return BotReply(
                title = exactMatch.title,
                body = exactMatch.definition,
                detailBox = exactMatch.details,
                badge = exactMatch.category,
            )
        }

        // Question-framed partial match ONLY when user explicitly asks definition/explanation/code/grammar
        val explicitDefOrGuide = Regex("""\b(what is|define|definition|meaning|explain|rules|tenses|grammar|voice|speech|code|syntax|boilerplate|example|commands)\b""").containsMatchIn(q)
        if (explicitDefOrGuide) {
            val found = all
                .flatMap { e -> e.aliases.map { it to e } }
                .sortedByDescending { it.first.length }
                .firstOrNull { (alias, _) ->
                    alias.length >= 3 && Regex("""\b${Regex.escape(alias)}\b""").containsMatchIn(q)
                }
                ?.second
            if (found != null) {
                return BotReply(
                    title = found.title,
                    body = found.definition,
                    detailBox = found.details,
                    badge = found.category,
                )
            }
        }

        // "all definitions" / "physics definitions"
        if (Regex("""\b(all definitions|science definitions|physics definitions)\b""").containsMatchIn(q)) {
            val list = definitions.joinToString(", ") { it.title }
            return BotReply("Core Science Definitions (${definitions.size})", "Ask 'what is ___' for any topic below:", list, "Science")
        }

        return null
    }
}
