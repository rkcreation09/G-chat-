package com.example.data

import com.example.data.SeedKnowledge.SeedItem
import com.example.engine.BotReply
import java.util.Locale
import kotlin.math.abs

/**
 * Compact offline pack covering:
 * - Distances between ALL universe objects (dynamic solar system pair calculator + deep space facts!)
 * - Science & Technology Problems + Practical Solutions
 * - History of Nepal (ancient to modern constitution)
 * - History of the World (ancient civilizations to AI era)
 * - Famous Historical Persons of the World & Nepal
 */
object WorldHistoryAndSciencePack {

    data class DistancePair(
        val a: String,
        val b: String,
        val distance: String,
        val travelNote: String,
    )

    private data class OrbitBody(
        val key: String,
        val display: String,
        val auFromSun: Double,
        val note: String,
    )

    private val solarBodies: List<OrbitBody> = listOf(
        OrbitBody("sun", "Sun", 0.0, "G-type main-sequence star holding 99.86% of the Solar System's mass."),
        OrbitBody("mercury", "Mercury", 0.387, "Smallest planet and innermost rocky world."),
        OrbitBody("venus", "Venus", 0.723, "Hottest planet due to dense CO₂ atmosphere."),
        OrbitBody("earth", "Earth", 1.0, "1 AU = 149,597,870.7 km (92.96 million miles). Perihelion: 147.1M km; Aphelion: 152.1M km."),
        OrbitBody("moon", "Moon", 1.0, "Orbits Earth at avg 384,400 km (perigee 363k km, apogee 405k km)."),
        OrbitBody("mars", "Mars", 1.524, "The Red Planet; rover/spacecraft trip takes ~6–9 months."),
        OrbitBody("ceres", "Ceres (Asteroid Belt)", 2.77, "Largest object / dwarf planet in the main Asteroid Belt between Mars and Jupiter."),
        OrbitBody("asteroid belt", "Asteroid Belt", 2.7, "Rocky region spanning roughly 2.2 to 3.2 AU from the Sun."),
        OrbitBody("jupiter", "Jupiter", 5.204, "Largest planet in our Solar System; gas giant."),
        OrbitBody("saturn", "Saturn", 9.582, "Iconic icy-ringed gas giant."),
        OrbitBody("uranus", "Uranus", 19.201, "Ice giant tilted on its side (~98°)."),
        OrbitBody("neptune", "Neptune", 30.047, "Farthest major planet from the Sun; supersonic winds."),
        OrbitBody("pluto", "Pluto", 39.482, "Dwarf planet in the Kuiper Belt (ranges 29.7–49.3 AU)."),
        OrbitBody("kuiper belt", "Kuiper Belt", 40.0, "Ring of icy bodies stretching ~30–50 AU beyond Neptune."),
        OrbitBody("eris", "Eris", 67.86, "Massive distant dwarf planet in the scattered disc."),
    )

    val universeDistances: List<DistancePair> = listOf(
        DistancePair(
            "sun",
            "earth",
            "149.6 million km (1 AU / 92.96 million miles) average",
            "Facts:\n• Closest (Perihelion, ~Jan 3): 147.1 million km\n• Farthest (Aphelion, ~Jul 4): 152.1 million km\n• Light travel time: 8 minutes 20 seconds\n• Sunlight speed: 299,792 km/s\n• Airplane (900 km/h): ~19 years nonstop\n• Car (100 km/h): ~171 years nonstop\n• Parker Solar Probe peak speed: ~3.5 weeks\n• Fun fact: 1 AU is the standard ruler for measuring Solar System distances!",
        ),
        DistancePair(
            "earth",
            "moon",
            "384,400 km (238,855 miles) average",
            "Facts:\n• Closest (Perigee): ~363,300 km | Farthest (Apogee): ~405,500 km\n• Light travel time: 1.28 seconds\n• Apollo 11 spacecraft took ~3 days\n• Fun fact: All other Solar System planets could fit side-by-side in the space between Earth and the Moon!\n• The Moon drifts ~3.8 cm farther away from Earth every year.",
        ),
        DistancePair("sun", "mercury", "57.9 million km (0.39 AU / 36 million miles)", "Light takes 3 min 13 sec. Surface swings from −180°C to +430°C."),
        DistancePair("sun", "venus", "108.2 million km (0.72 AU / 67.2 million miles)", "Light takes 6 minutes. Venus spins backward (retrograde)."),
        DistancePair("sun", "mars", "227.9 million km (1.52 AU / 141.6 million miles)", "Light takes 12 min 40 sec. Home to Olympus Mons (tallest volcano)."),
        DistancePair("sun", "jupiter", "778.5 million km (5.20 AU / 483.8 million miles)", "Light takes 43 minutes. More than twice as massive as all other planets combined."),
        DistancePair("sun", "saturn", "1.43 billion km (9.58 AU / 890.8 million miles)", "Light takes 1 hour 20 minutes. Rings span 282,000 km but are mostly <100 m thick."),
        DistancePair("sun", "uranus", "2.87 billion km (19.2 AU / 1.78 billion miles)", "Light takes 2 hours 40 minutes."),
        DistancePair("sun", "neptune", "4.50 billion km (30.1 AU / 2.8 billion miles)", "Light takes 4 hours 10 minutes. First planet found by math before telescope!"),
        DistancePair("sun", "pluto", "5.91 billion km (39.5 AU average)", "Light takes 5 hours 30 minutes. New Horizons took 9.5 years to fly by."),
        DistancePair("sun", "oort cloud", "~2,000 to 100,000 AU (~0.03 to 1.6 light-years)", "Vast spherical shell of icy comets surrounding our Solar System."),
        DistancePair("earth", "mars", "54.6M km (closest) to 401M km (farthest); avg ~225M km", "Light takes 3 to 22 minutes. Typical spacecraft trip: 6–9 months."),
        DistancePair("earth", "venus", "38M km (closest) to 261M km (farthest)", "Closest planetary approach to Earth."),
        DistancePair("earth", "mercury", "77M km (closest) to 222M km (farthest)", "On average over many years, Mercury is actually the closest planet to EVERY planet!"),
        DistancePair("earth", "jupiter", "588M km (closest) to 968M km (farthest)", "Light takes 33 to 54 minutes."),
        DistancePair("earth", "saturn", "1.20 billion km (closest) to 1.67 billion km (farthest)", "Light takes 67 to 93 minutes."),
        DistancePair("earth", "iss", "~408 km above Earth (Low Earth Orbit)", "ISS orbits Earth every ~92 minutes at ~27,600 km/h (16 sunrises/day)."),
        DistancePair("earth", "jwst", "~1.5 million km (Sun–Earth L2 point)", "James Webb Space Telescope orbits L2, 4× farther than the Moon."),
        DistancePair("earth", "geostationary", "35,786 km above the equator", "Satellites match Earth's rotation and appear fixed in the sky."),
        DistancePair("earth", "voyager 1", "~24.9+ billion km (~166+ AU, interstellar space)", "Launched in 1977; farthest human-made object. Radio signals take 23+ hours one way."),
        DistancePair("earth", "voyager 2", "~20.9+ billion km (~140+ AU, interstellar space)", "Only spacecraft to visit all 4 giant planets (Jupiter, Saturn, Uranus, Neptune)."),
        DistancePair("sun", "proxima centauri", "4.24 light-years (~40.1 trillion km / 268,770 AU)", "Closest star to the Sun; Voyager-speed trip would take ~73,000 years."),
        DistancePair("sun", "alpha centauri", "4.37 light-years (~41.3 trillion km)", "Triple-star system (A, B, and Proxima Centauri)."),
        DistancePair("sun", "barnard's star", "5.96 light-years (~56.4 trillion km)", "Has the highest proper motion across Earth's sky of any known star."),
        DistancePair("earth", "sirius", "8.6 light-years (~81.4 trillion km)", "Brightest star in Earth's night sky (Dog Star, Canis Major)."),
        DistancePair("earth", "vega", "25 light-years (~237 trillion km)", "Bright blue-white star in Lyra; will be Earth's North Star in ~12,000 years."),
        DistancePair("earth", "polaris", "~433 light-years (~4.1 quadrillion km)", "Current North Star in Ursa Minor, aligned closely with Earth's rotation axis."),
        DistancePair("earth", "pleiades", "~444 light-years", "Famous Seven Sisters open star cluster in Taurus."),
        DistancePair("earth", "betelgeuse", "~550–650 light-years", "Huge red supergiant in Orion; if placed at the Sun, it would engulf Mars/Jupiter!"),
        DistancePair("earth", "orion nebula", "~1,344 light-years", "Closest massive star-forming nebula visible to the naked eye."),
        DistancePair("earth", "crab nebula", "~6,500 light-years", "Supernova remnant observed on Earth in 1054 CE."),
        DistancePair("sun", "milky way center", "~26,670 light-years (~252 quadrillion km)", "Houses Sagittarius A*, a supermassive black hole (~4 million solar masses)."),
        DistancePair("earth", "sagittarius a*", "~26,670 light-years", "First image of our galaxy's central black hole released in 2022."),
        DistancePair("milky way", "diameter", "~105,700 light-years across", "Contains 100–400 billion stars; Sun takes ~230 million years for one orbit!"),
        DistancePair("milky way", "large magellanic cloud", "~163,000 light-years", "Brightest satellite dwarf galaxy orbiting the Milky Way."),
        DistancePair("milky way", "andromeda", "2.537 million light-years (~24 quintillion km)", "Nearest major spiral galaxy (~1 trillion stars); will merge with Milky Way in ~4.5 billion years."),
        DistancePair("milky way", "triangulum", "~2.73 million light-years", "Third-largest galaxy in our Local Group."),
        DistancePair("earth", "virgo cluster", "~53.8 million light-years", "Heart of the Virgo Supercluster (~1,300+ galaxies)."),
        DistancePair("observable universe", "diameter", "~93 billion light-years across", "Contains an estimated 2 trillion galaxies (age of universe: ~13.8 billion years)."),
        DistancePair("earth", "diameter", "12,742 km (equatorial ~12,756 km)", "Equatorial circumference is ~40,075 km."),
        DistancePair("sun", "diameter", "1,392,700 km (~109× Earth's diameter)", "About 1.3 million Earths could fit inside the Sun."),
        DistancePair("kathmandu", "mount everest", "~160 km straight-line east-northeast", "Flight to Lukla takes ~35 min, followed by an ~8–10 day trek to Base Camp."),
    )

    val scienceTechProblems: List<SeedItem> = listOf(
        SeedItem("climate change problem and solution", "Problem: Rising global temperatures, extreme weather, and melting glaciers (including Himalayan glaciers) driven by greenhouse gases (CO₂, methane).\nSolutions: Transition to solar/wind/hydro power, electric vehicles, energy efficiency, reforestation, sustainable agriculture, and carbon capture.", "SciTech", "global warming climate solution cause"),
        SeedItem("air pollution problem and solution", "Problem: Harmful PM2.5/PM10 particles and gases from vehicles, factories, dust, and crop/trash burning damage lungs and visibility.\nSolutions: Clean public electric transit, emission standards, HEPA/indoor filtration, cleaner cooking fuels, dust control, and green urban belts.", "SciTech", "smog pollution solution health"),
        SeedItem("water pollution problem and solution", "Problem: Untreated sewage, industrial chemicals, and plastics contaminate rivers and drinking water, causing waterborne disease.\nSolutions: Wastewater treatment plants, boiling/UV/RO filtration, wetland restoration, safe chemical disposal, and strict industrial monitoring.", "SciTech", "clean water pollution solution"),
        SeedItem("plastic waste problem and solution", "Problem: Single-use plastics persist for centuries, clogging drains and breaking into microplastics in oceans and food.\nSolutions: Reduce & reuse, proper sorting/recycling, biodegradable packaging, refill systems, and plastic-free community policies.", "SciTech", "plastic microplastics recycling solution"),
        SeedItem("deforestation problem and solution", "Problem: Clearing forests causes soil erosion, floods, habitat loss, and extra CO₂ emissions.\nSolutions: Community forestry (a global success in Nepal), reforestation, sustainable timber, clean cooking alternatives, and protected parks.", "SciTech", "forest trees erosion solution"),
        SeedItem("landslide problem and solution", "Problem: Heavy monsoon rain, steep slopes, earthquakes, and unplanned road cutting trigger deadly landslides.\nSolutions: Slope drainage channels, retaining walls, bio-engineering (deep-rooted grasses/bamboo), hazard mapping, and early warning sensors.", "SciTech", "nepal landslide flood solution"),
        SeedItem("earthquake problem and solution", "Problem: Sudden tectonic plate slips collapse weak unreinforced buildings and disrupt lifelines.\nSolutions: Seismic-resistant building codes, retrofitting schools/hospitals, early-warning mobile alerts, open safe zones, and Drop-Cover-Hold On drills.", "SciTech", "seismic safety nepal solution"),
        SeedItem("cybersecurity phishing problem and solution", "Problem: Phishing links, malware, weak passwords, and ransomware steal accounts, money, and private data.\nSolutions: Unique strong passwords + password manager, two-factor authentication (2FA/MFA), software updates, offline backups, and checking links before clicking.", "SciTech", "hacking cyber attack security solution"),
        SeedItem("battery drain and overheating problem and solution", "Problem: Fast aging, swelling, or overheating of lithium-ion phone/laptop batteries.\nSolutions: Keep charge mostly between 20% and 80%, avoid extreme heat, use certified chargers, close background apps, and turn down screen brightness/5G when low.", "SciTech", "phone battery heat tech solution"),
        SeedItem("e-waste problem and solution", "Problem: Discarded phones, batteries, and circuit boards leak heavy metals (lead, mercury) into soil and water.\nSolutions: Right-to-repair, upgrading/donating usable devices, modular hardware, and certified e-waste recycling centers that recover gold/copper safely.", "SciTech", "electronic waste recycling solution"),
        SeedItem("renewable energy storage problem and solution", "Problem: Solar and wind generate variable power (day/night, calm/windy).\nSolutions: Grid-scale batteries (LFP/sodium-ion), pumped-storage hydropower, thermal storage, smart grids, and green hydrogen for heavy industry.", "SciTech", "solar wind battery grid solution"),
        SeedItem("ai bias and deepfake problem and solution", "Problem: AI systems can generate convincing fake media (deepfakes), hallucinations, or biased outcomes.\nSolutions: Diverse training audits, cryptographic content provenance/watermarking, human-in-the-loop verification, and media literacy.", "SciTech", "artificial intelligence misinformation solution"),
        SeedItem("antibiotic resistance problem and solution", "Problem: Overuse or incomplete courses of antibiotics cause bacteria to evolve drug resistance.\nSolutions: Take antibiotics only when prescribed, complete full doses, improve hygiene/vaccines, and develop new antimicrobial therapies.", "SciTech", "medicine health bacteria solution"),
        SeedItem("space debris problem and solution", "Problem: Dead satellites and rocket fragments threaten active spacecraft (Kessler syndrome risk).\nSolutions: Mandatory post-mission de-orbiting, drag sails, robotic capture/laser nudging, and collision-avoidance tracking.", "SciTech", "space junk satellites orbit solution"),
        SeedItem("internet outage and offline access problem and solution", "Problem: Rural mountains, disasters, and weak networks cut users off from cloud apps and knowledge.\nSolutions: Offline-first local apps (like G-Chat with SQLite FTS4), mesh networking, solar Wi-Fi relays, and satellite broadband backups.", "SciTech", "offline connectivity rural tech solution"),
        SeedItem("digital privacy problem and solution", "Problem: Excessive tracking, data brokers, and cloud breaches expose personal messages and location.\nSolutions: End-to-end encryption, local-first storage, minimal app permissions, open audits, and privacy-respecting browsers.", "SciTech", "privacy encryption data solution"),
        SeedItem("urban traffic problem and solution", "Problem: Gridlock wastes fuel, time, and increases emissions in growing cities.\nSolutions: Bus rapid transit/metro rail, dedicated bike/walk lanes, AI-adaptive traffic signals, carpooling, and remote/flexible schedules.", "SciTech", "city transport congestion solution"),
        SeedItem("slow computer or phone problem and solution", "Problem: Lag, freezes, and low storage caused by bloated apps, background tasks, full RAM/disk, or thermal throttling.\nSolutions: Free 15–20% storage, disable unused startup apps, restart regularly, clear stale cache, update OS, and use SSD instead of HDD.", "SciTech", "pc lag speed fix solution"),
    )

    val nepalHistory: List<SeedItem> = listOf(
        SeedItem("history of nepal", "Major Eras of Nepal's History:\n1. Ancient (Gopal, Mahispal, Kirat & Licchavi ~400–750 CE): Birth of Siddhartha Gautama in Lumbini (~563 BCE); Golden Age of stone/wood art.\n2. Medieval Malla Period (1201–1769): Kathmandu, Patan & Bhaktapur flourished with pagoda architecture.\n3. Unification (1768–1769): Prithvi Narayan Shah unified modern Nepal.\n4. Anglo-Nepalese War (1814–1816): Ended with the Treaty of Sugauli.\n5. Rana Regime (1846–1951): Begun by Jung Bahadur Rana after Kot Massacre.\n6. Democratic Transition (1951–1990): End of Rana rule (2007 BS), Panchayat era, Jana Andolan I (1990).\n7. Civil War & Peace (1996–2006) & Jana Andolan II (2006).\n8. Republic (28 May 2008) & Federal Constitution (20 Sept 2015 / Ashwin 3, 2072 BS).", "Nepal History", "nepal timeline history ancient modern"),
        SeedItem("licchavi period nepal", "The Licchavi Period (~400–750 CE) is called Nepal's Golden Age of art, inscriptions, trade, and early temples including Changunarayan.", "Nepal History", "nepal ancient history golden age"),
        SeedItem("malla period nepal", "During the Malla Period (1201–1769), Kathmandu Valley split into Kathmandu, Patan, and Bhaktapur — creating iconic Durbar Squares, woodcarving, and pagoda temples.", "Nepal History", "nepal medieval durbar square"),
        SeedItem("treaty of sugauli", "Signed in 1816 after the Anglo-Nepalese War (1814–1816) between Nepal and the British East India Company; it defined Nepal's modern eastern, western, and southern borders.", "Nepal History", "1816 war nepal british border"),
        SeedItem("kot massacre nepal", "The Kot Massacre on 14 September 1846 killed dozens of nobles at Hanuman Dhoka, allowing Jung Bahadur Rana to seize power and start 104 years of Rana rule.", "Nepal History", "1846 rana jung bahadur"),
        SeedItem("1951 revolution nepal", "In February 1951 (Falgun 7, 2007 BS), a popular revolution ended 104 years of hereditary Rana rule and restored King Tribhuvan while ushering in Nepal's first democratic era.", "Nepal History", "2007 bs democracy rana end"),
        SeedItem("jana andolan 1990", "The 1990 People's Movement (Jana Andolan I) ended the 30-year party-less Panchayat system and established a multiparty constitutional monarchy.", "Nepal History", "2046 bs democracy movement"),
        SeedItem("constitution of nepal 2015", "Promulgated on 20 September 2015 (Ashwin 3, 2072 BS), defining Nepal as a secular, inclusive, federal democratic republic with 7 provinces.", "Nepal History", "2072 bs nepal constitution federal"),
        SeedItem("2015 nepal earthquake", "On 25 April 2015, a 7.8-magnitude earthquake struck near Gorkha, killing nearly 9,000 people and damaging historic heritage sites across Nepal.", "Nepal History", "gorkha earthquake 2072 disaster"),
        SeedItem("araniko", "Araniko (1245–1306) was a celebrated Nepali architect and artist who led craftsmen to Tibet and Yuan-dynasty China, building the famous White Dagoba in Beijing.", "History People", "nepal architect artist history"),
        SeedItem("bhimsen thapa", "Bhimsen Thapa (1775–1839) was Nepal's first Mukhtiyar / Prime Minister (1806–1837), leading modernization and overseeing the Anglo-Nepalese War era.", "History People", "nepal first prime minister history"),
        SeedItem("amar singh thapa", "General Amar Singh Thapa (1751–1816) was a revered Nepali military commander known as the 'Living Lion' during the Anglo-Nepalese War.", "History People", "nepal hero war history"),
        SeedItem("balbhadra kunwar", "Captain Balbhadra Kunwar commanded the heroic defense of Nalapani Fort (1814) during the Anglo-Nepalese War with far fewer troops.", "History People", "nepal nalapani hero war"),
        SeedItem("king janaka", "King Janaka of Mithila (Janakpur) is a legendary ancient ruler revered for wisdom and as the father of Sita in the Ramayana.", "History People", "nepal janakpur ancient history"),
    )

    val worldHistory: List<SeedItem> = listOf(
        SeedItem("history of world", "Major Eras of World History:\n1. Prehistory & Agriculture (~10,000 BCE): Farming, permanent villages.\n2. Ancient Civilizations (3500–500 BCE): Mesopotamia, Egypt, Indus Valley, China.\n3. Classical Era (500 BCE–500 CE): Greece, Maurya/Ashoka, Rome, Han China.\n4. Medieval Era (500–1500): Silk Road, Islamic Golden Age, European kingdoms.\n5. Early Modern (1450–1789): Printing press, Renaissance, Scientific Revolution.\n6. Industrial & Revolutionary Era (1760–1914): Steam, factories, democracy movements.\n7. Modern Era (1914–1991): WWI, WWII, UN (1945), Decolonization, Space Race, Cold War.\n8. Digital & AI Era (1991–present): Internet, smartphones, renewable tech, AI.", "World History", "world timeline eras history"),
        SeedItem("indus valley civilization", "One of the world's oldest urban civilizations (~3300–1300 BCE) in modern Pakistan/NW India, famed for planned brick cities like Mohenjo-daro and Harappa with drainage systems.", "World History", "ancient india pakistan harappa"),
        SeedItem("ancient mesopotamia", "Located between the Tigris and Euphrates rivers (modern Iraq), Mesopotamia birthed early cities, cuneiform writing, wheel use, and Hammurabi's Law Code.", "World History", "ancient iraq sumer babylon"),
        SeedItem("ancient egypt", "Thrived along the Nile River for ~3,000 years, building the Pyramids of Giza, hieroglyphic writing, and monumental temples under pharaohs.", "World History", "pharaoh nile pyramid"),
        SeedItem("roman empire", "Grew from a republic into a vast Mediterranean empire uniting Europe, North Africa, and the Middle East; Western Rome fell in 476 CE.", "World History", "rome caesar ancient"),
        SeedItem("silk road", "An ancient network of trade routes linking China, Central Asia, South Asia (including Himalayan passes), Persia, and the Mediterranean, spreading goods and ideas.", "World History", "trade china history"),
        SeedItem("islamic golden age", "From the 8th to 13th centuries, scholars in Baghdad, Córdoba, and Cairo preserved classical texts and pioneered algebra (Al-Khwarizmi), optics, and medicine.", "World History", "algebra science medieval"),
        SeedItem("renaissance", "European cultural rebirth (14th–17th centuries) reviving art, architecture, humanism, and science — led by figures like Leonardo da Vinci and Michelangelo.", "World History", "europe art history"),
        SeedItem("industrial revolution", "Began in Britain (~1760), shifting production from hand tools to steam-powered machines, factories, railways, and rapid urban growth.", "World History", "steam factory 1760"),
        SeedItem("french revolution", "Started in 1789 against absolute monarchy and inequality in France, championing liberty, equality, and modern human rights.", "World History", "1789 europe democracy"),
        SeedItem("world war 1", "Global conflict (1914–1918) between the Allies and Central Powers involving trench warfare and over 16 million deaths; reshaped Europe and the Middle East.", "World History", "ww1 1914 1918"),
        SeedItem("world war 2", "Deadliest global war (1939–1945) involving the Allies vs. Axis Powers; ended in 1945 and led to the creation of the United Nations.", "World History", "ww2 1939 1945"),
        SeedItem("united nations founded", "The United Nations (UN) was founded on 24 October 1945 after WWII to maintain international peace, security, and cooperation.", "World History", "1945 un peace"),
        SeedItem("cold war", "Geopolitical rivalry (1947–1991) between the United States and Soviet Union featuring nuclear deterrence, proxy conflicts, and the Space Race.", "World History", "usa ussr 1947 1991"),
        SeedItem("space race", "Cold War competition (1957–1975) sparked by Sputnik 1 (1957) and culminating in NASA's Apollo 11 Moon landing (20 July 1969).", "World History", "moon apollo sputnik nasa"),
    )

    val historicalPeople: List<SeedItem> = listOf(
        SeedItem("ashoka the great", "Emperor Ashoka (304–232 BCE) ruled the Maurya Empire; after the Kalinga war he embraced Buddhism, nonviolence, and erected pillars including at Lumbini, Nepal.", "History People", "india nepal lumbini emperor"),
        SeedItem("alexander the great", "Alexander the Great (356–323 BCE) was King of Macedon who built one of antiquity's largest empires stretching from Greece to Egypt and northwest India.", "History People", "greece macedon conqueror"),
        SeedItem("julius caesar", "Julius Caesar (100–44 BCE) was a Roman general and statesman whose reforms helped transition Rome from Republic to Empire.", "History People", "rome leader history"),
        SeedItem("cleopatra", "Cleopatra VII (69–30 BCE) was the last active pharaoh of Ptolemaic Egypt, known for diplomacy and intellect.", "History People", "egypt queen pharaoh"),
        SeedItem("genghis khan", "Genghis Khan (c. 1162–1227) united nomadic tribes to found the Mongol Empire, the largest contiguous land empire in history.", "History People", "mongol empire asia"),
        SeedItem("qin shi huang", "Qin Shi Huang (259–210 BCE) became the first Emperor of unified China, standardizing writing/measures and commissioning the Terracotta Army.", "History People", "china emperor"),
        SeedItem("emperor akbar", "Akbar the Great (1542–1605) expanded the Mughal Empire across India and championed religious tolerance and arts.", "History People", "india mughal"),
        SeedItem("napoleon bonaparte", "Napoleon Bonaparte (1769–1821) was a French military commander and Emperor who codified the Napoleonic Code legal system.", "History People", "france emperor war"),
        SeedItem("george washington", "George Washington (1732–1799) led the Continental Army and became the first President of the United States.", "History People", "usa first president"),
        SeedItem("socrates", "Socrates (470–399 BCE) was an ancient Greek philosopher famed for the Socratic method of questioning to uncover truth.", "History People", "greece philosophy"),
        SeedItem("plato", "Plato (428–348 BCE), student of Socrates, founded the Academy in Athens and wrote The Republic.", "History People", "greece philosophy"),
        SeedItem("aristotle", "Aristotle (384–322 BCE), student of Plato and tutor of Alexander, shaped logic, biology, ethics, and politics for millennia.", "History People", "greece philosophy science"),
        SeedItem("confucius", "Confucius (551–479 BCE) was an ancient Chinese philosopher whose teachings emphasized ethics, respect, education, and harmony.", "History People", "china philosophy"),
        SeedItem("sun tzu", "Sun Tzu (~544–496 BCE) was a Chinese strategist credited with writing The Art of War.", "History People", "china strategy book"),
        SeedItem("al-khwarizmi", "Muhammad ibn Musa al-Khwarizmi (~780–850) wrote the foundational treatise on algebra — the word 'algorithm' comes from his name.", "History People", "math algebra algorithm"),
        SeedItem("ibn sina", "Ibn Sina / Avicenna (980–1037) was a Persian polymath whose Canon of Medicine served as a leading medical textbook for centuries.", "History People", "medicine science history"),
        SeedItem("johannes gutenberg", "Johannes Gutenberg (~1400–1468) introduced movable-type mechanical printing in Europe (~1440), sparking the information revolution.", "History People", "printing press inventor"),
        SeedItem("florence nightingale", "Florence Nightingale (1820–1910) pioneered modern nursing, hospital sanitation, and statistical data visualization.", "History People", "medicine nurse history"),
        SeedItem("harriet tubman", "Harriet Tubman (~1822–1913) escaped slavery and guided ~70 others to freedom along the Underground Railroad.", "History People", "usa freedom civil rights"),
        SeedItem("rosa parks", "Rosa Parks (1913–2005) ignited the Montgomery Bus Boycott in 1955, becoming an enduring icon of civil rights.", "History People", "usa civil rights"),
        SeedItem("joan of arc", "Joan of Arc (1412–1431) was a French heroine who inspired victories during the Hundred Years' War.", "History People", "france heroine"),
        SeedItem("vasco da gama", "Vasco da Gama (c. 1460–1524) was a Portuguese explorer who reached India by sea around Africa in 1498.", "History People", "explorer sea india"),
        SeedItem("simón bolívar", "Simón Bolívar (1783–1830), 'El Libertador', led independence movements across much of northern South America.", "History People", "south america leader"),
    )

    fun allSeedItems(): List<SeedItem> {
        val distEntities = universeDistances.map { d ->
            SeedItem(
                q = "distance between ${d.a} and ${d.b}",
                a = "${d.distance}\n${d.travelNote}",
                category = "Distances",
                keywords = "fact distance how far ${d.a} ${d.b} universe space km light year miles au",
            )
        }
        return distEntities + scienceTechProblems + nepalHistory + worldHistory + historicalPeople
    }

    /**
     * Direct fast-path matching for:
     * - Mount Everest location intent (never confuse with first climber!)
     * - Any universe distance fact (curated deep-space table + dynamic Solar System calculator!)
     * - Nepal & World history, sci-tech problems & solutions, historical figures list
     */
    fun lookupDirect(rawQuery: String): BotReply? {
        val q = rawQuery.trim().lowercase(Locale.US)
            .replace(Regex("""[?.!]+$"""), "")
            .replace("my everest", "mount everest")
            .replace("mt everest", "mount everest")
            .replace("mt. everest", "mount everest")
            .replace("btw", "between")
            .replace("dist ", "distance ")

        // Direct "where is mount everest" exact geographic answer
        if (Regex("""\b(where|location|located|situated|kaha)\b""").containsMatchIn(q) && q.contains("everest")) {
            return BotReply(
                title = "Location of Mount Everest",
                body = "Mount Everest (Sagarmatha / Chomolungma, 8,848.86 m) is located in the Mahalangur Himal sub-range of the Himalayas, right on the border between Solukhumbu District, Nepal (Sagarmatha National Park) and Tibet, China.",
                detailBox = "Coordinates: 27°59′17″N, 86°55′31″E\nCountry border: Nepal & China (Tibet)\nRegion: Solukhumbu District, Koshi Province, Nepal",
                badge = "Location",
            )
        }

        // Broad universe distance guide
        val mentionsDistance = Regex("""\b(distance|distances|how far|far is|gap between|away from|light[- ]?year|sun earth|earth sun|sun to|earth to|moon to|between .* and )\b""").containsMatchIn(q)
        val mentionsSpaceFact = Regex("""\b(fact|facts|about)\b""").containsMatchIn(q) &&
            Regex("""\b(sun|moon|earth|mars|jupiter|saturn|venus|mercury|uranus|neptune|pluto|andromeda|milky way|sirius|proxima|universe|voyager|polaris|jwst)\b""").containsMatchIn(q)

        if (Regex("""\b(universe distances|all distances|space distances|planet distances|distance of planets|solar system distances)\b""").containsMatchIn(q)) {
            val summary = universeDistances.joinToString("\n") {
                "• ${cap(it.a)} ↔ ${cap(it.b)}: ${it.distance.substringBefore(" (")}"
            }
            return BotReply(
                title = "Universe Distances (${universeDistances.size} curated + all planet pairs!)",
                body = "Ask ANY two objects like 'distance between sun and earth', 'fact of distance between sun and earth', 'mars to jupiter', 'earth to moon', or 'milky way to andromeda'.",
                detailBox = summary,
                badge = "Distances",
            )
        }

        if (mentionsDistance || mentionsSpaceFact) {
            // 1. Exact curated pair match (handles "earth and sun", "sun to earth", etc.)
            val exactPair = universeDistances.firstOrNull { d ->
                hasWord(q, d.a) && hasWord(q, d.b)
            }
            if (exactPair != null && (mentionsDistance || (exactPair.a == "sun" && exactPair.b == "earth") || (exactPair.a == "earth" && exactPair.b == "moon"))) {
                return BotReply(
                    title = "Distance Fact: ${cap(exactPair.a)} ↔ ${cap(exactPair.b)}",
                    body = exactPair.distance,
                    detailBox = exactPair.travelNote,
                    badge = "Universe",
                )
            }

            // 2. Dynamic Solar System orbital distance calculator for ANY two bodies!
            val matchedBodies = solarBodies.filter { hasWord(q, it.key) }.distinctBy { it.display }
            if (matchedBodies.size >= 2 && mentionsDistance) {
                val b1 = matchedBodies[0]
                val b2 = matchedBodies[1]
                val auPerKm = 149_597_870.7
                val minAu = abs(b1.auFromSun - b2.auFromSun)
                val maxAu = b1.auFromSun + b2.auFromSun
                val avgAu = if (b1.auFromSun == 0.0 || b2.auFromSun == 0.0) maxAu else (minAu + maxAu) / 2.0
                val minKm = minAu * auPerKm
                val maxKm = maxAu * auPerKm
                val avgKm = avgAu * auPerKm
                val lightMinMin = minKm / 299_792.458 / 60.0
                val lightMinMax = maxKm / 299_792.458 / 60.0
                val detail = buildString {
                    append("• Closest: ${fmtKm(minKm)} (${fmtAu(minAu)} AU | light: ${fmtMinutes(lightMinMin)})\n")
                    append("• Farthest: ${fmtKm(maxKm)} (${fmtAu(maxAu)} AU | light: ${fmtMinutes(lightMinMax)})\n")
                    append("• Average orbital gap: ~${fmtKm(avgKm)} (~${fmtKm(avgKm * 0.621371)} mi)\n")
                    append("• ${b1.display}: ${b1.note}\n")
                    append("• ${b2.display}: ${b2.note}")
                }
                return BotReply(
                    title = "Distance: ${b1.display} ↔ ${b2.display}",
                    body = "Average separation: ~${fmtKm(avgKm)} (${fmtAu(avgAu)} AU).",
                    detailBox = detail,
                    badge = "Universe",
                )
            }
        }

        // Broad topic guides
        return when {
            Regex("""\b(history of nepal|nepal history|nepal timeline)\b""").containsMatchIn(q) -> {
                val item = nepalHistory.first { it.q == "history of nepal" }
                BotReply("History of Nepal", item.a, "Ask about Licchavi period, Malla period, Treaty of Sugauli, Kot Massacre, Araniko, or Constitution 2015.", "Nepal History")
            }
            Regex("""\b(history of world|world history|world timeline)\b""").containsMatchIn(q) -> {
                val item = worldHistory.first { it.q == "history of world" }
                BotReply("History of the World", item.a, "Ask about Mesopotamia, Indus Valley, Roman Empire, Silk Road, Industrial Revolution, WWI, WWII, or Space Race.", "World History")
            }
            Regex("""\b(science problems|tech problems|problems and solutions|science and technology problems)\b""").containsMatchIn(q) -> {
                val list = scienceTechProblems.joinToString("\n") { "• ${cap(it.q.removeSuffix(" problem and solution"))}" }
                BotReply(
                    title = "Science & Tech Problems & Solutions (${scienceTechProblems.size})",
                    body = "Ask about any topic to see its cause and real-world solution:",
                    detailBox = list,
                    badge = "SciTech",
                )
            }
            Regex("""\b(historical persons|historical people|famous historical|history legends)\b""").containsMatchIn(q) -> {
                val list = historicalPeople.joinToString(", ") { cap(it.q) }
                BotReply("Famous Historical Figures (${historicalPeople.size})", "Ask about any historical figure below (or try 'sai baba', 'mahatma gandhi', 'global figures'):", list, "History People")
            }
            else -> null
        }
    }

    private fun hasWord(q: String, phrase: String): Boolean =
        Regex("""\b${Regex.escape(phrase)}\b""").containsMatchIn(q)

    private fun fmtAu(au: Double): String = String.format(Locale.US, "%.2f", au)

    private fun fmtKm(km: Double): String = when {
        km >= 1_000_000_000.0 -> String.format(Locale.US, "%.2f billion km", km / 1_000_000_000.0)
        km >= 1_000_000.0 -> String.format(Locale.US, "%.1f million km", km / 1_000_000.0)
        else -> String.format(Locale.US, "%,.0f km", km)
    }

    private fun fmtMinutes(min: Double): String = when {
        min < 1.0 -> String.format(Locale.US, "%.0f sec", min * 60.0)
        min >= 60.0 -> {
            val h = (min / 60).toInt()
            val m = (min % 60).toInt()
            "${h}h ${m}m"
        }
        else -> String.format(Locale.US, "%.1f min", min)
    }

    private fun cap(s: String): String =
        s.split(" ").joinToString(" ") { w ->
            w.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.US) else it.toString() }
        }
}
