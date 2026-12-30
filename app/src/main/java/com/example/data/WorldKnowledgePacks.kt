package com.example.data

import com.example.data.SeedKnowledge.SeedItem
import com.example.engine.BotReply
import java.util.Locale

/**
 * Compact curated offline encyclopedia covering:
 * - Famous Spots & Wonders of the World
 * - Famous People of the World (science, history, arts, sports, Nepal legends)
 * - Weight / Mass of Objects (microscopic to cosmic)
 * - Main Computer Keyboard Shortcuts (Ctrl+, Alt+, Win+, F1–F12) & Tech Knowledge
 * - Math Shapes & Geometry Types (triangles, quadrilaterals, circle parts, 2D & 3D shapes)
 */
object WorldKnowledgePacks {

    val landmarks: List<SeedItem> = listOf(
        SeedItem("mount everest", "Mount Everest (Sagarmatha) is Earth's highest peak at 8,848.86 m, located on the Nepal–China border in the Himalayas.", "Landmarks", "sagarmatha nepal famous spot wonder"),
        SeedItem("lumbini", "Lumbini in Rupandehi District, Nepal is the UNESCO-listed birthplace of Siddhartha Gautama (Gautam Buddha).", "Landmarks", "nepal buddha temple famous spot"),
        SeedItem("pashupatinath temple", "Pashupatinath Temple in Kathmandu, Nepal is one of the most sacred Hindu temples dedicated to Lord Shiva.", "Landmarks", "nepal kathmandu temple"),
        SeedItem("swayambhunath", "Swayambhunath (Monkey Temple) is an ancient hilltop stupa overlooking Kathmandu Valley, Nepal.", "Landmarks", "nepal stupa kathmandu"),
        SeedItem("boudhanath stupa", "Boudhanath Stupa in Kathmandu is one of the largest spherical Buddhist stupas in the world.", "Landmarks", "nepal kathmandu stupa"),
        SeedItem("taj mahal", "The Taj Mahal in Agra, India is a white marble mausoleum built by Emperor Shah Jahan (completed 1653) — one of the New Seven Wonders.", "Landmarks", "india wonder agra famous spot"),
        SeedItem("great wall of china", "The Great Wall of China stretches over 21,000 km across northern China; built over centuries for defense.", "Landmarks", "china wonder famous spot"),
        SeedItem("eiffel tower", "The Eiffel Tower in Paris, France stands 330 m tall (with antennas), built in 1889 by Gustave Eiffel's company.", "Landmarks", "paris france famous spot"),
        SeedItem("statue of liberty", "The Statue of Liberty in New York Harbor, USA (93 m with pedestal) was gifted by France in 1886.", "Landmarks", "usa new york famous spot"),
        SeedItem("pyramids of giza", "The Great Pyramid of Giza in Egypt is the oldest surviving Ancient Wonder (~4,500 years old) and originally stood 146.6 m tall.", "Landmarks", "egypt wonder cairo"),
        SeedItem("colosseum", "The Colosseum in Rome, Italy is an ancient amphitheater built in 70–80 AD that held ~50,000 spectators.", "Landmarks", "rome italy wonder"),
        SeedItem("machu picchu", "Machu Picchu is a 15th-century Inca citadel perched high in the Andes Mountains of Peru (2,430 m).", "Landmarks", "peru inca wonder"),
        SeedItem("petra", "Petra in Jordan is an ancient Nabataean city carved directly into rose-red sandstone cliffs.", "Landmarks", "jordan wonder rose city"),
        SeedItem("christ the redeemer", "Christ the Redeemer is a 30 m tall Art Deco statue overlooking Rio de Janeiro, Brazil from Mount Corcovado.", "Landmarks", "brazil rio wonder"),
        SeedItem("chichen itza", "Chichén Itzá in Yucatán, Mexico is a grand ancient Maya archaeological site featuring El Castillo pyramid.", "Landmarks", "mexico maya wonder"),
        SeedItem("burj khalifa", "Burj Khalifa in Dubai, UAE is the world's tallest building at 828 m (163 floors).", "Landmarks", "dubai uae tallest building"),
        SeedItem("angkor wat", "Angkor Wat in Cambodia is the largest religious monument in the world by land area (12th century).", "Landmarks", "cambodia temple"),
        SeedItem("niagara falls", "Niagara Falls sits on the border of Canada and the United States, moving millions of liters of water per minute.", "Landmarks", "canada usa waterfall"),
        SeedItem("victoria falls", "Victoria Falls (Mosi-oa-Tunya) on the Zambezi River borders Zambia and Zimbabwe — the world's largest sheet of falling water.", "Landmarks", "africa waterfall zambia zimbabwe"),
        SeedItem("grand canyon", "The Grand Canyon in Arizona, USA is a 446 km long gorge carved by the Colorado River, up to 1.8 km deep.", "Landmarks", "usa canyon"),
        SeedItem("sydney opera house", "The Sydney Opera House in Australia is famous for its iconic sail-like shell roof designed by Jørn Utzon.", "Landmarks", "australia opera"),
        SeedItem("stonehenge", "Stonehenge in Wiltshire, England is a prehistoric ring of massive standing stones dating back ~4,500–5,000 years.", "Landmarks", "uk england prehistoric"),
        SeedItem("acropolis of athens", "The Acropolis of Athens in Greece is crowned by the Parthenon, a 5th-century BC marble temple to Athena.", "Landmarks", "greece parthenon"),
        SeedItem("mount fuji", "Mount Fuji (3,776 m) is Japan's tallest mountain and an iconic active stratovolcano near Tokyo.", "Landmarks", "japan volcano"),
        SeedItem("sagrada familia", "La Sagrada Família in Barcelona, Spain is Antoni Gaudí's monumental basilica begun in 1882.", "Landmarks", "spain barcelona gaudi"),
        SeedItem("big ben", "Big Ben is the nickname of the Great Bell inside the Elizabeth Tower at the Palace of Westminster in London, UK.", "Landmarks", "london uk clock"),
        SeedItem("golden gate bridge", "The Golden Gate Bridge in San Francisco, USA is a famous suspension bridge painted International Orange (opened 1937).", "Landmarks", "usa bridge"),
        SeedItem("great barrier reef", "The Great Barrier Reef off Queensland, Australia is Earth's largest coral reef system, visible from space.", "Landmarks", "australia coral ocean"),
        SeedItem("amazon rainforest", "The Amazon Rainforest in South America is the world's largest tropical rainforest, vital for global biodiversity.", "Landmarks", "brazil nature forest"),
        SeedItem("ha long bay", "Hạ Long Bay in northern Vietnam is famous for emerald waters and over 1,600 towering limestone islands.", "Landmarks", "vietnam bay"),
        SeedItem("angel falls", "Angel Falls in Venezuela is the world's highest uninterrupted waterfall at 979 m.", "Landmarks", "venezuela waterfall"),
        SeedItem("seven wonders of the world", "New Seven Wonders: 1. Great Wall of China, 2. Petra (Jordan), 3. Christ the Redeemer (Brazil), 4. Machu Picchu (Peru), 5. Chichén Itzá (Mexico), 6. Colosseum (Italy), 7. Taj Mahal (India). Honorary: Great Pyramid of Giza.", "Landmarks", "famous spots 7 wonders"),
    )

    val people: List<SeedItem> = listOf(
        SeedItem("albert einstein", "Albert Einstein (1879–1955) was a German-born theoretical physicist famous for Relativity (E = mc²) and winning the 1921 Nobel Prize.", "People", "scientist physics relativity"),
        SeedItem("isaac newton", "Sir Isaac Newton (1643–1727) formulated the laws of motion, universal gravitation, and co-developed calculus.", "People", "scientist gravity physics"),
        SeedItem("nikola tesla", "Nikola Tesla (1856–1943) pioneered alternating current (AC) electricity, induction motors, and wireless power concepts.", "People", "inventor electricity ac"),
        SeedItem("marie curie", "Marie Curie (1867–1934) discovered polonium and radium and became the first person to win Nobel Prizes in two sciences (Physics & Chemistry).", "People", "scientist nobel radiation"),
        SeedItem("stephen hawking", "Stephen Hawking (1942–2018) was a renowned cosmologist known for black hole radiation (Hawking radiation) and A Brief History of Time.", "People", "scientist black hole"),
        SeedItem("galileo galilei", "Galileo Galilei (1564–1642) pioneered telescopic astronomy, discovered Jupiter's four largest moons, and advanced modern physics.", "People", "astronomer physics"),
        SeedItem("charles darwin", "Charles Darwin (1809–1882) introduced the theory of evolution by natural selection in On the Origin of Species (1859).", "People", "biology evolution"),
        SeedItem("gautam buddha", "Siddhartha Gautama (Gautam Buddha), born in Lumbini, Nepal (~563 BCE), founded Buddhism teaching compassion and mindfulness.", "People", "nepal lumbini buddhism"),
        SeedItem("prithvi narayan shah", "Prithvi Narayan Shah (1723–1775) was the King of Gorkha who unified modern Nepal in 1768–1769.", "People", "nepal king unification"),
        SeedItem("laxmi prasad devkota", "Laxmi Prasad Devkota (1909–1959), known as Mahakavi, is Nepal's greatest poet and author of Muna Madan.", "People", "nepal poet literature"),
        SeedItem("bhanubhakta acharya", "Bhanubhakta Acharya (1814–1868), known as Adikavi, translated the Ramayana into Nepali literature.", "People", "nepal poet adikavi"),
        SeedItem("pasang lhamu sherpa", "Pasang Lhamu Sherpa (1961–1993) was the first Nepali woman to summit Mount Everest (22 April 1993).", "People", "nepal everest mountaineer"),
        SeedItem("tenzing norgay", "Tenzing Norgay Sherpa, along with Edmund Hillary, made the first confirmed summit of Mount Everest on 29 May 1953.", "People", "nepal everest"),
        SeedItem("mahatma gandhi", "Mahatma Gandhi (1869–1948) led India's independence movement through nonviolent civil disobedience (Satyagraha).", "People", "india leader freedom"),
        SeedItem("nelson mandela", "Nelson Mandela (1918–2013) fought apartheid in South Africa, spent 27 years imprisoned, and became its first Black president (1994).", "People", "south africa leader nobel"),
        SeedItem("abraham lincoln", "Abraham Lincoln (1809–1865) was the 16th US President who preserved the Union and abolished slavery in the United States.", "People", "usa president history"),
        SeedItem("martin luther king jr", "Dr. Martin Luther King Jr. (1929–1968) led the American Civil Rights Movement and delivered the 'I Have a Dream' speech.", "People", "usa leader civil rights"),
        SeedItem("leonardo da vinci", "Leonardo da Vinci (1452–1519) was an Italian Renaissance polymath who painted the Mona Lisa and The Last Supper.", "People", "artist inventor mona lisa"),
        SeedItem("william shakespeare", "William Shakespeare (1564–1616) was an English playwright famed for Hamlet, Romeo and Juliet, Macbeth, and Othello.", "People", "writer author literature"),
        SeedItem("pablo picasso", "Pablo Picasso (1881–1973) was a Spanish painter and sculptor who co-founded Cubism.", "People", "artist painter"),
        SeedItem("ludwig van beethoven", "Ludwig van Beethoven (1770–1827) was a German composer who wrote some of history's greatest symphonies even after losing his hearing.", "People", "music composer"),
        SeedItem("alan turing", "Alan Turing (1912–1954) laid the foundations of modern computer science and broke the Enigma cipher in WWII.", "People", "computer science ai"),
        SeedItem("ada lovelace", "Ada Lovelace (1815–1852) wrote the first published algorithm intended for a computing machine — the first computer programmer.", "People", "computer science programmer"),
        SeedItem("tim berners-lee", "Sir Tim Berners-Lee invented the World Wide Web (WWW), HTML, and HTTP in 1989 at CERN.", "People", "internet web tech"),
        SeedItem("dennis ritchie", "Dennis Ritchie (1941–2011) created the C programming language and co-developed Unix.", "People", "coding tech c language"),
        SeedItem("linus torvalds", "Linus Torvalds created the Linux operating system kernel (1991) and the Git version control system.", "People", "linux git tech"),
        SeedItem("thomas edison", "Thomas Edison (1847–1931) held 1,093 patents including the phonograph and practical incandescent light bulb.", "People", "inventor light bulb"),
        SeedItem("alexander graham bell", "Alexander Graham Bell (1847–1922) patented the first practical telephone in 1876.", "People", "inventor telephone"),
        SeedItem("wright brothers", "Orville and Wilbur Wright achieved the first powered, controlled, sustained airplane flight on 17 December 1903.", "People", "inventor airplane"),
        SeedItem("srinivasa ramanujan", "Srinivasa Ramanujan (1887–1920) was an extraordinary Indian mathematician who made deep discoveries in number theory and infinite series.", "People", "math india genius"),
        SeedItem("aryabhata", "Aryabhata (476–550 CE) was a pioneering Indian mathematician and astronomer who advanced place-value notation and π approximations.", "People", "math astronomy india"),
        SeedItem("muhammad ali", "Muhammad Ali (1942–2016) was a legendary three-time heavyweight boxing champion and humanitarian.", "People", "sports boxing"),
        SeedItem("lionel messi", "Lionel Messi is an Argentine footballer widely regarded among the greatest players of all time; 2022 World Cup champion.", "People", "sports football"),
        SeedItem("cristiano ronaldo", "Cristiano Ronaldo is a Portuguese footballer famous for record-breaking career goals across top European leagues.", "People", "sports football"),
        SeedItem("pelé", "Pelé (1940–2022) was a Brazilian football icon who won three FIFA World Cups (1958, 1962, 1970).", "People", "sports football brazil"),
        SeedItem("usain bolt", "Usain Bolt is a Jamaican sprinter who set the 100 m world record (9.58 s) and won 8 Olympic gold medals.", "People", "sports running olympics"),
        SeedItem("sachin tendulkar", "Sachin Tendulkar is an Indian cricketing legend who scored 100 international centuries.", "People", "sports cricket india"),
        SeedItem("bill gates", "Bill Gates co-founded Microsoft and leads major global health philanthropy.", "People", "tech microsoft"),
        SeedItem("steve jobs", "Steve Jobs (1955–2011) co-founded Apple and championed the Mac, iPod, iPhone, and iPad.", "People", "tech apple iphone"),
        SeedItem("elon musk", "Elon Musk leads SpaceX, Tesla, and several engineering ventures focused on rocketry and electric vehicles.", "People", "tech spacex tesla"),
        SeedItem("mark zuckerberg", "Mark Zuckerberg co-founded Facebook (Meta) in 2004.", "People", "tech meta facebook"),
        SeedItem("sundar pichai", "Sundar Pichai is the CEO of Alphabet and Google.", "People", "tech google"),
        SeedItem("satya nadella", "Satya Nadella is the Chairman and CEO of Microsoft.", "People", "tech microsoft"),
        SeedItem("apj abdul kalam", "Dr. A. P. J. Abdul Kalam (1931–2015) was India's aerospace scientist ('Missile Man') and 11th President.", "People", "india scientist president"),
    )

    val weights: List<SeedItem> = listOf(
        SeedItem("weight of electron", "Mass of an electron ≈ 9.109 × 10⁻³¹ kg (smallest common subatomic mass unit).", "Weights", "mass physics particle"),
        SeedItem("weight of proton", "Mass of a proton ≈ 1.673 × 10⁻²⁷ kg (~1,836× heavier than an electron).", "Weights", "mass physics atom"),
        SeedItem("weight of grain of rice", "A single uncooked grain of rice weighs about 0.02–0.03 grams (20–30 mg).", "Weights", "mass everyday food"),
        SeedItem("weight of coin", "Typical US quarter ≈ 5.67 g; Indian ₹5 coin ≈ 6 g; Nepali Rs. 1 coin ≈ 4–5 g.", "Weights", "mass coin money"),
        SeedItem("weight of egg", "An average large chicken egg weighs about 55–60 grams.", "Weights", "mass food"),
        SeedItem("weight of smartphone", "Most modern smartphones weigh between 165 g and 230 g.", "Weights", "mass phone tech"),
        SeedItem("weight of apple", "A medium apple weighs about 150–200 grams.", "Weights", "mass fruit food"),
        SeedItem("weight of football", "A standard size-5 soccer ball (football) weighs 410–450 grams.", "Weights", "mass ball sports"),
        SeedItem("weight of basketball", "A standard NBA basketball weighs about 624 grams (22 oz).", "Weights", "mass ball sports"),
        SeedItem("weight of cricket ball", "A men's leather cricket ball weighs 155.9–163 grams.", "Weights", "mass ball sports"),
        SeedItem("weight of liter of water", "1 liter of pure water at 4°C weighs almost exactly 1 kg (1,000 g).", "Weights", "mass water kg"),
        SeedItem("weight of laptop", "Average laptops weigh between 1.2 kg (ultrabook) and 2.5 kg (gaming laptop).", "Weights", "mass computer tech"),
        SeedItem("weight of human brain", "An adult human brain weighs about 1.3–1.4 kg (~2% of body weight).", "Weights", "mass anatomy"),
        SeedItem("weight of human heart", "An adult human heart weighs about 250–350 grams.", "Weights", "mass anatomy"),
        SeedItem("weight of gold bar", "A standard Good Delivery gold bar weighs about 12.4 kg (400 troy ounces).", "Weights", "mass gold metal"),
        SeedItem("weight of cat", "An average adult domestic cat weighs about 3.5–5 kg.", "Weights", "mass animal"),
        SeedItem("weight of bicycle", "A typical bicycle weighs 8–15 kg (carbon road bikes ~7–8 kg; mountain bikes ~12–15 kg).", "Weights", "mass bike vehicle"),
        SeedItem("weight of dog", "Dogs vary widely: small breeds 2–7 kg, medium 10–25 kg, large breeds 30–60+ kg.", "Weights", "mass animal"),
        SeedItem("weight of adult human", "Global average adult human body mass is roughly 62–75 kg (varies by region and height).", "Weights", "mass human person"),
        SeedItem("weight of motorcycle", "A standard commuter motorcycle weighs ~110–160 kg; heavy cruisers exceed 250 kg.", "Weights", "mass bike vehicle"),
        SeedItem("weight of lion", "An adult male lion weighs about 170–225 kg; females average 120–150 kg.", "Weights", "mass animal"),
        SeedItem("weight of tiger", "An adult male Bengal or Siberian tiger weighs about 180–300 kg.", "Weights", "mass animal"),
        SeedItem("weight of horse", "Most riding horses weigh between 400 kg and 600 kg (draft horses up to 1,000 kg).", "Weights", "mass animal"),
        SeedItem("weight of cow", "An adult cow typically weighs 450–750 kg depending on breed.", "Weights", "mass animal"),
        SeedItem("weight of car", "An average passenger car weighs roughly 1,200–1,800 kg (1.2–1.8 metric tons); SUVs/EVs ~1,800–2,500 kg.", "Weights", "mass vehicle"),
        SeedItem("weight of bus", "A city transit bus weighs around 10,000–14,000 kg (10–14 metric tons) empty.", "Weights", "mass vehicle"),
        SeedItem("weight of elephant", "An African bush elephant weighs about 4,000–6,000 kg (largest land animal); Asian elephants ~3,000–5,000 kg.", "Weights", "mass animal"),
        SeedItem("weight of t rex", "Tyrannosaurus rex is estimated to have weighed 6,000–9,000 kg (6–9 metric tons).", "Weights", "mass dinosaur"),
        SeedItem("weight of blue whale", "A blue whale weighs up to 150,000–190,000 kg (150–190 metric tons) — heaviest animal known to exist.", "Weights", "mass animal ocean"),
        SeedItem("weight of boeing 747", "A Boeing 747-400 weighs ~180,000 kg empty and up to ~397,000 kg at max takeoff.", "Weights", "mass airplane"),
        SeedItem("weight of space shuttle", "Fully fueled Space Shuttle stack weighed ~2,030,000 kg (~2,030 metric tons) at liftoff.", "Weights", "mass rocket space"),
        SeedItem("weight of eiffel tower", "The wrought-iron structure of the Eiffel Tower weighs about 7,300 metric tons (10,100 tons total with non-metal parts).", "Weights", "mass landmark"),
        SeedItem("weight of titanic", "RMS Titanic had a displacement of about 52,310 metric tons.", "Weights", "mass ship"),
        SeedItem("weight of statue of liberty", "The Statue of Liberty weighs about 204 metric tons (copper + steel frame; pedestal adds ~24,000 tons).", "Weights", "mass landmark"),
        SeedItem("weight of burj khalifa", "Burj Khalifa weighs roughly 500,000 metric tons (concrete & steel).", "Weights", "mass building"),
        SeedItem("weight of great pyramid", "The Great Pyramid of Giza weighs roughly 5.9 million metric tons.", "Weights", "mass pyramid wonder"),
        SeedItem("weight of mount everest", "Mount Everest's mass is estimated around 160–175 billion metric tons (~1.6 × 10¹⁴ kg).", "Weights", "mass mountain nepal"),
        SeedItem("weight of earth atmosphere", "Earth's entire atmosphere weighs about 5.15 × 10¹⁸ kg (5.15 quintillion kg).", "Weights", "mass earth air"),
        SeedItem("weight of earth ocean", "All Earth's oceans together weigh about 1.4 × 10²¹ kg.", "Weights", "mass earth water"),
        SeedItem("weight of moon", "Mass of the Moon ≈ 7.35 × 10²² kg (~1.2% of Earth's mass).", "Weights", "mass space moon"),
        SeedItem("weight of earth", "Mass of Earth ≈ 5.972 × 10²⁴ kg.", "Weights", "mass space planet"),
        SeedItem("weight of jupiter", "Mass of Jupiter ≈ 1.898 × 10²⁷ kg (~318× Earth's mass).", "Weights", "mass space planet"),
        SeedItem("weight of sun", "Mass of the Sun ≈ 1.989 × 10³⁰ kg (~99.86% of the entire Solar System's mass).", "Weights", "mass space star"),
        SeedItem("weight of milky way", "Estimated mass of the Milky Way galaxy (including dark matter) ≈ 1–1.5 trillion solar masses.", "Weights", "mass galaxy space"),
        SeedItem("weight of common objects", "Quick scale: Rice grain 0.025g → Egg 60g → Phone 200g → 1L Water 1kg → Human ~70kg → Car ~1,500kg → Elephant ~5,000kg → Blue Whale ~150t → Eiffel Tower 10,100t → Earth 5.97×10²⁴ kg.", "Weights", "all weights chart list"),
    )

    val shortcutsAndTech: List<SeedItem> = listOf(
        SeedItem("ctrl + a", "Ctrl + A: Select All text, files, or items in the active window.", "Shortcuts", "ctrl+a select all keyboard"),
        SeedItem("ctrl + b", "Ctrl + B: Toggle Bold formatting on selected text.", "Shortcuts", "ctrl+b bold"),
        SeedItem("ctrl + c", "Ctrl + C: Copy selected text or item to the clipboard.", "Shortcuts", "ctrl+c copy"),
        SeedItem("ctrl + d", "Ctrl + D: Bookmark page (browser), duplicate item, or delete selected item (Windows Explorer).", "Shortcuts", "ctrl+d bookmark duplicate"),
        SeedItem("ctrl + e", "Ctrl + E: Center-align text (Word) or focus search/address bar (browser).", "Shortcuts", "ctrl+e center search"),
        SeedItem("ctrl + f", "Ctrl + F: Find / Search text inside a document or web page.", "Shortcuts", "ctrl+f find search"),
        SeedItem("ctrl + g", "Ctrl + G: Go to specific line/page or jump to next search match.", "Shortcuts", "ctrl+g go to"),
        SeedItem("ctrl + h", "Ctrl + H: Open Find & Replace (editors) or browsing History (browsers).", "Shortcuts", "ctrl+h replace history"),
        SeedItem("ctrl + i", "Ctrl + I: Toggle Italic formatting on selected text.", "Shortcuts", "ctrl+i italic"),
        SeedItem("ctrl + j", "Ctrl + J: Open Downloads (browsers) or Justify paragraph alignment (Word).", "Shortcuts", "ctrl+j downloads justify"),
        SeedItem("ctrl + k", "Ctrl + K: Insert a hyperlink (docs/chat) or jump to command search.", "Shortcuts", "ctrl+k link"),
        SeedItem("ctrl + l", "Ctrl + L: Highlight browser address bar (URL) or left-align text.", "Shortcuts", "ctrl+l address bar"),
        SeedItem("ctrl + m", "Ctrl + M: Indent paragraph (Word) or insert a new slide (PowerPoint).", "Shortcuts", "ctrl+m new slide"),
        SeedItem("ctrl + n", "Ctrl + N: Open a New window, file, or document.", "Shortcuts", "ctrl+n new"),
        SeedItem("ctrl + o", "Ctrl + O: Open an existing file or document.", "Shortcuts", "ctrl+o open"),
        SeedItem("ctrl + p", "Ctrl + P: Print the current document or save as PDF.", "Shortcuts", "ctrl+p print pdf"),
        SeedItem("ctrl + q", "Ctrl + Q: Quit / exit active application (many desktop apps).", "Shortcuts", "ctrl+q quit"),
        SeedItem("ctrl + r", "Ctrl + R: Reload / Refresh web page, or right-align text.", "Shortcuts", "ctrl+r refresh reload"),
        SeedItem("ctrl + s", "Ctrl + S: Save the current file or document.", "Shortcuts", "ctrl+s save"),
        SeedItem("ctrl + t", "Ctrl + T: Open a New Tab in browsers.", "Shortcuts", "ctrl+t new tab"),
        SeedItem("ctrl + u", "Ctrl + U: Toggle Underline text (editors) or View Page Source (browsers).", "Shortcuts", "ctrl+u underline source"),
        SeedItem("ctrl + v", "Ctrl + V: Paste clipboard contents.", "Shortcuts", "ctrl+v paste"),
        SeedItem("ctrl + w", "Ctrl + W: Close the current tab or active window.", "Shortcuts", "ctrl+w close tab"),
        SeedItem("ctrl + x", "Ctrl + X: Cut selected text or item (copy + remove).", "Shortcuts", "ctrl+x cut"),
        SeedItem("ctrl + y", "Ctrl + Y: Redo the last undone action.", "Shortcuts", "ctrl+y redo"),
        SeedItem("ctrl + z", "Ctrl + Z: Undo the last action.", "Shortcuts", "ctrl+z undo"),
        SeedItem("ctrl + shift + t", "Ctrl + Shift + T: Reopen the last closed browser tab.", "Shortcuts", "ctrl+shift+t reopen tab"),
        SeedItem("ctrl + shift + esc", "Ctrl + Shift + Esc: Directly open Windows Task Manager.", "Shortcuts", "task manager"),
        SeedItem("ctrl + shift + n", "Ctrl + Shift + N: Create a new folder (Explorer) or open Incognito window (Chrome).", "Shortcuts", "new folder incognito"),
        SeedItem("ctrl + shift + s", "Ctrl + Shift + S: Save As (new name or location).", "Shortcuts", "save as"),
        SeedItem("ctrl + shift + v", "Ctrl + Shift + V: Paste as plain text (without formatting).", "Shortcuts", "paste plain text"),
        SeedItem("alt + tab", "Alt + Tab: Switch quickly between open applications.", "Shortcuts", "alt+tab switch apps"),
        SeedItem("alt + f4", "Alt + F4: Close the active window or shut down Windows from desktop.", "Shortcuts", "alt+f4 close"),
        SeedItem("win + d", "Win + D: Show or hide the Desktop immediately.", "Shortcuts", "win+d desktop"),
        SeedItem("win + l", "Win + L: Lock your computer immediately.", "Shortcuts", "win+l lock pc"),
        SeedItem("win + e", "Win + E: Open File Explorer.", "Shortcuts", "win+e explorer"),
        SeedItem("win + shift + s", "Win + Shift + S: Take a custom screenshot snip on Windows.", "Shortcuts", "screenshot snip"),
        SeedItem("win + v", "Win + V: Open Clipboard History on Windows 10/11.", "Shortcuts", "clipboard history"),
        SeedItem("f1 to f12 keys", "F1: Help • F2: Rename • F3: Search • F4: Address/Alt+F4 Close • F5: Refresh • F6: Cycle bars • F7: Spell check • F8: Safe mode/Extend • F9: Refresh fields • F10: Menu bar • F11: Fullscreen • F12: Save As / Browser DevTools.", "Shortcuts", "function keys f1 f2 f5 f11 f12"),
        SeedItem("computer shortcuts", "Essential Ctrl Shortcuts:\n• Ctrl+A Select All • Ctrl+C Copy • Ctrl+X Cut • Ctrl+V Paste\n• Ctrl+Z Undo • Ctrl+Y Redo • Ctrl+S Save • Ctrl+P Print\n• Ctrl+F Find • Ctrl+H Replace • Ctrl+N New • Ctrl+O Open\n• Ctrl+T New Tab • Ctrl+W Close Tab • Ctrl+Shift+T Reopen Tab\n• Alt+Tab Switch Apps • Alt+F4 Close • Win+L Lock • Win+Shift+S Screenshot", "Shortcuts", "all ctrl keys main keys keyboard"),
        SeedItem("what is ssd", "SSD (Solid-State Drive) uses flash memory for much faster boot and load times than spinning HDD hard drives.", "Tech", "storage drive computer"),
        SeedItem("what is gpu", "GPU (Graphics Processing Unit) handles parallel rendering of graphics, video, 3D games, and AI matrix calculations.", "Tech", "graphics hardware"),
        SeedItem("what is os", "An Operating System (OS) like Android, Windows, Linux, or macOS manages hardware resources and runs applications.", "Tech", "operating system software"),
        SeedItem("what is dns", "DNS (Domain Name System) translates human-readable domain names (like example.com) into IP addresses.", "Tech", "network internet"),
        SeedItem("what is ip address", "An IP address uniquely identifies a device on a network (IPv4 like 192.168.1.1 or 128-bit IPv6).", "Tech", "network internet"),
        SeedItem("what is http vs https", "HTTPS is the encrypted, secure version of HTTP using TLS/SSL to protect data sent between browser and server.", "Tech", "web security"),
        SeedItem("what is encryption", "Encryption converts readable data into ciphertext using a key so only authorized recipients can decrypt and read it.", "Tech", "security cyber"),
        SeedItem("what is git", "Git is a distributed version-control system that tracks source code history and supports branching and collaboration.", "Tech", "coding software"),
        SeedItem("what is cache", "Cache is ultra-fast temporary storage holding frequently accessed data to reduce latency and reload times.", "Tech", "memory cpu speed"),
    )

    val mathShapes: List<SeedItem> = listOf(
        SeedItem("types of triangle", "Triangles by SIDES:\n1. Equilateral: All 3 sides equal, all angles 60°.\n2. Isosceles: 2 equal sides & 2 equal base angles.\n3. Scalene: All 3 sides & angles different.\n\nTriangles by ANGLES:\n1. Acute: All angles < 90°.\n2. Right: One angle = 90° (uses Pythagoras c²=a²+b²).\n3. Obtuse: One angle > 90°.\n\nRule: Sum of interior angles = 180°.", "Geometry", "triangle equilateral isosceles scalene right acute obtuse"),
        SeedItem("equilateral triangle", "All 3 sides equal and each interior angle = 60°. Area = (√3/4)a², Perimeter = 3a.", "Geometry", "triangle type"),
        SeedItem("isosceles triangle", "Two sides equal in length and the two angles opposite them are equal.", "Geometry", "triangle type"),
        SeedItem("scalene triangle", "All three sides and all three angles have different measures.", "Geometry", "triangle type"),
        SeedItem("right triangle", "Contains one 90° angle. Opposite side is the hypotenuse (c): c² = a² + b².", "Geometry", "triangle pythagoras"),
        SeedItem("types of quadrilateral", "Main Quadrilaterals (4 sides, angle sum = 360°):\n• Square: 4 equal sides, 4 right angles (A=s²).\n• Rectangle: Opposite sides equal, 4 right angles (A=l×w).\n• Parallelogram: Opposite sides parallel & equal (A=b×h).\n• Rhombus: 4 equal sides, diagonals bisect at 90° (A=½d₁d₂).\n• Trapezoid / Trapezium: 1 pair of parallel sides (A=½(a+b)h).\n• Kite: 2 pairs of adjacent equal sides (A=½d₁d₂).", "Geometry", "types of rectangle square rhombus trapezoid quadrilateral"),
        SeedItem("properties of rectangle", "A rectangle has 4 sides, opposite sides equal & parallel, 4 right angles (90°), and equal diagonals that bisect each other. Area = l × w, Perimeter = 2(l + w).", "Geometry", "rectangle type geometry"),
        SeedItem("properties of square", "A square is a special rectangle & rhombus: 4 equal sides, 4 right angles (90°), equal diagonals bisecting at 90°. Area = s², Perimeter = 4s.", "Geometry", "square type geometry"),
        SeedItem("circle parts and properties", "Parts of a Circle:\n• Center: Fixed point equidistant from edge.\n• Radius (r): Distance from center to edge.\n• Diameter (d): Longest chord through center (d = 2r).\n• Chord: Segment joining any two points on circle.\n• Arc: Curved portion of circumference.\n• Sector: Slice bounded by 2 radii + arc.\n• Segment: Region between a chord and its arc.\n• Tangent: Line touching circle at exactly 1 point.\n• Secant: Line cutting circle at 2 points.\n• Circumference: C = 2πr  |  Area: A = πr².", "Geometry", "circle radius diameter chord tangent secant sector"),
        SeedItem("2d shapes list", "Common 2D Shapes (flat, Length & Width):\n• Circle: A = πr², C = 2πr\n• Ellipse/Oval: A = πab\n• Triangle (3 sides): A = ½bh\n• Square (4): A = s², P = 4s\n• Rectangle (4): A = lw, P = 2(l+w)\n• Parallelogram (4): A = bh\n• Rhombus (4): A = ½d₁d₂\n• Trapezoid (4): A = ½(a+b)h\n• Pentagon (5 sides): Angle sum 540°\n• Hexagon (6 sides): Angle sum 720°\n• Heptagon (7 sides): Angle sum 900°\n• Octagon (8 sides): Angle sum 1080°\n• Nonagon (9 sides): Angle sum 1260°\n• Decagon (10 sides): Angle sum 1440°\nPolygon angle sum = (n − 2) × 180°.", "Geometry", "2d shape polygon pentagon hexagon octagon"),
        SeedItem("3d shapes list", "Common 3D Shapes / Solids (Length, Width, Height):\n• Cube: 6 faces, 12 edges, 8 vertices • V = s³, SA = 6s²\n• Cuboid: 6 faces, 12 edges, 8 vertices • V = lwh, SA = 2(lw+wh+hl)\n• Sphere: 0 flat faces, 0 edges, 0 vertices • V = ⁴⁄₃πr³, SA = 4πr²\n• Hemisphere: 1 flat face • V = ⅔πr³, TSA = 3πr²\n• Cylinder: 2 circular faces • V = πr²h, SA = 2πr(r+h)\n• Cone: 1 circular face, 1 apex • V = ⅓πr²h, SA = πr(r+l)\n• Square Pyramid: 5 faces, 8 edges, 5 vertices • V = ⅓s²h\n• Triangular Prism: 5 faces, 9 edges, 6 vertices • V = (½bh)×L\n• Tetrahedron: 4 triangular faces, 6 edges, 4 vertices\nEuler's Formula: V − E + F = 2.", "Geometry", "3d shape solid cube cuboid sphere cone cylinder pyramid prism"),
        SeedItem("types of angles", "Angles:\n• Acute: 0° < θ < 90°\n• Right: θ = 90°\n• Obtuse: 90° < θ < 180°\n• Straight: θ = 180°\n• Reflex: 180° < θ < 360°\n• Complete / Full: θ = 360°\n• Complementary pair: sum = 90°\n• Supplementary pair: sum = 180°.", "Geometry", "angle acute right obtuse reflex straight"),
        SeedItem("polygon interior angles", "For an n-sided polygon:\n• Sum of interior angles = (n − 2) × 180°\n• Each angle (regular) = (n − 2) × 180° / n\n• Sum of exterior angles = always 360°.", "Geometry", "polygon angle sum"),
        SeedItem("euler formula 3d", "Euler's Polyhedron Formula: V − E + F = 2 (Vertices − Edges + Faces = 2 for convex 3D solids like cubes and pyramids).", "Geometry", "3d solid faces edges vertices"),
    )

    fun allSeedItems(): List<SeedItem> =
        landmarks + people + weights + shortcutsAndTech + mathShapes

    /**
     * Direct fast-path matching for keyboard shortcuts like "ctrl + c" or "ctrl+shift+t"
     * and high-level category overview queries so users get crisp answers instantly.
     */
    fun lookupDirect(rawQuery: String): BotReply? {
        val q = rawQuery.trim().lowercase(Locale.US)
            .replace("crtl", "ctrl") // handle common typo from user!
            .replace(Regex("""[?.!]+$"""), "")
            .replace(Regex("""\s*\+\s*"""), " + ")

        // Exact shortcut match like "ctrl + c", "alt + tab", "win + d"
        if (q.startsWith("ctrl + ") || q.startsWith("alt + ") || q.startsWith("win + ")) {
            val match = shortcutsAndTech.firstOrNull { it.q == q }
            if (match != null) {
                return BotReply(
                    title = match.q.uppercase(Locale.US),
                    body = match.a,
                    badge = "Shortcut",
                )
            }
        }

        // Exact ACTION -> SINGLE SHORTCUT match ("shortcut of paste", "paste shortcut", "how to copy")
        val actionToShortcut = listOf(
            listOf("paste as plain text", "plain text paste", "paste without formatting") to ("Ctrl + Shift + V" to "Paste as plain text (without formatting)."),
            listOf("clipboard history") to ("Win + V" to "Open Clipboard History on Windows 10/11."),
            listOf("reopen tab", "reopen closed tab", "closed tab") to ("Ctrl + Shift + T" to "Reopen the last closed browser tab."),
            listOf("task manager") to ("Ctrl + Shift + Esc" to "Open Windows Task Manager directly."),
            listOf("save as") to ("Ctrl + Shift + S" to "Save As (choose a new name or location)."),
            listOf("new folder", "incognito", "private window") to ("Ctrl + Shift + N" to "Create a New Folder (Explorer) or open Incognito window (Chrome)."),
            listOf("screenshot", "snip", "screen shot") to ("Win + Shift + S" to "Take a custom screenshot snip on Windows."),
            listOf("select all") to ("Ctrl + A" to "Select All text, files, or items."),
            listOf("find and replace", "replace") to ("Ctrl + H" to "Open Find & Replace (editors) or History (browsers)."),
            listOf("switch app", "switch window", "change window") to ("Alt + Tab" to "Switch quickly between open applications."),
            listOf("close window", "shut down", "shutdown") to ("Alt + F4" to "Close the active window (or open Shut Down dialog on Desktop)."),
            listOf("file explorer", "my computer", "explorer") to ("Win + E" to "Open File Explorer."),
            listOf("lock pc", "lock computer", "lock screen", "lock") to ("Win + L" to "Lock your computer immediately."),
            listOf("show desktop", "desktop") to ("Win + D" to "Show or hide the Desktop."),
            listOf("new tab") to ("Ctrl + T" to "Open a New Tab in browsers."),
            listOf("close tab") to ("Ctrl + W" to "Close the current tab or window."),
            listOf("address bar", "url bar") to ("Ctrl + L" to "Highlight the browser address bar."),
            listOf("devtools", "developer tools", "inspect") to ("F12 (or Ctrl + Shift + I)" to "Open Browser Developer Tools."),
            listOf("fullscreen", "full screen") to ("F11" to "Toggle Fullscreen mode."),
            listOf("spell check", "spelling") to ("F7" to "Run Spell Check (Word/Docs)."),
            listOf("rename") to ("F2" to "Rename the selected file or folder."),
            listOf("bookmark") to ("Ctrl + D" to "Bookmark the current web page."),
            listOf("download", "downloads") to ("Ctrl + J" to "Open Downloads in browsers."),
            listOf("hyperlink", "insert link", "link") to ("Ctrl + K" to "Insert a hyperlink."),
            listOf("center align", "center text", "center") to ("Ctrl + E" to "Center-align selected text."),
            listOf("justify") to ("Ctrl + J" to "Justify paragraph alignment."),
            listOf("underline") to ("Ctrl + U" to "Toggle Underline formatting."),
            listOf("italic") to ("Ctrl + I" to "Toggle Italic formatting."),
            listOf("bold") to ("Ctrl + B" to "Toggle Bold formatting."),
            listOf("paste") to ("Ctrl + V" to "Paste clipboard contents."),
            listOf("copy") to ("Ctrl + C" to "Copy selected text or item."),
            listOf("cut") to ("Ctrl + X" to "Cut selected text or item (copy + remove)."),
            listOf("undo") to ("Ctrl + Z" to "Undo the last action."),
            listOf("redo") to ("Ctrl + Y" to "Redo the last undone action."),
            listOf("save") to ("Ctrl + S" to "Save the current file or document."),
            listOf("print") to ("Ctrl + P" to "Print the current document (or save as PDF)."),
            listOf("find", "search") to ("Ctrl + F" to "Find / Search text in the document or page."),
            listOf("reload", "refresh") to ("Ctrl + R (or F5)" to "Reload / Refresh the current page."),
            listOf("open") to ("Ctrl + O" to "Open an existing file."),
            listOf("quit", "exit") to ("Ctrl + Q" to "Quit the active application."),
            listOf("new file", "new document", "new window") to ("Ctrl + N" to "Open a New file, document, or window."),
        )
        val isShortcutIntent = Regex("""\b(shortcut|short cut|hotkey|hot key|key for|keys for|keyboard key|keybind|how to)\b""").containsMatchIn(q)
        if (isShortcutIntent) {
            val hit = actionToShortcut.firstOrNull { (keys, _) ->
                keys.any { k -> Regex("""\b${Regex.escape(k)}\b""").containsMatchIn(q) }
            }
            if (hit != null) {
                val (combo, desc) = hit.second
                val actionLabel = hit.first.last().replaceFirstChar { it.titlecase(Locale.US) }
                return BotReply(
                    title = "$actionLabel Shortcut: $combo",
                    body = "$combo — $desc",
                    badge = "Shortcut",
                )
            }
        }

        // Broad overview helpers
        return when {
            Regex("""\b(all ctrl|ctrl keys|all shortcuts|keyboard shortcuts|main keys|computer shortcuts)\b""").containsMatchIn(q) -> {
                val overview = shortcutsAndTech.first { it.q == "computer shortcuts" }
                BotReply("Main Computer Shortcuts", overview.a, "Ask any specific shortcut like 'shortcut of paste', 'ctrl + s', 'screenshot shortcut', or 'f1 to f12 keys'.", "Shortcuts")
            }
            Regex("""\b(famous spots|world landmarks|famous places|world wonders)\b""").containsMatchIn(q) -> {
                val list = landmarks.take(18).joinToString(", ") { toTitleCase(it.q) }
                BotReply("Famous World Spots (${landmarks.size})", "Try asking about any landmark like 'Taj Mahal', 'Eiffel Tower', 'Lumbini', 'Machu Picchu', or 'Seven Wonders of the World'.", list, "Landmarks")
            }
            Regex("""\b(famous people|famous person|world legends|famous persons)\b""").containsMatchIn(q) -> {
                val list = people.take(18).joinToString(", ") { toTitleCase(it.q) }
                BotReply("Famous People of the World (${people.size})", "Ask about any legend like 'Albert Einstein', 'Nikola Tesla', 'Gautam Buddha', 'Laxmi Prasad Devkota', or 'Alan Turing'.", list, "People")
            }
            Regex("""\b(object weights|all weights|weight list|weights of objects)\b""").containsMatchIn(q) -> {
                val overview = weights.first { it.q == "weight of common objects" }
                BotReply("Weight of Objects (${weights.size})", overview.a, "Ask e.g. 'weight of car', 'weight of elephant', 'weight of blue whale', 'weight of earth', or 'weight of sun'.", "Weights")
            }
            Regex("""\b(2d shapes|all 2d|flat shapes)\b""").containsMatchIn(q) -> {
                val item = mathShapes.first { it.q == "2d shapes list" }
                BotReply("2D Shapes & Formulas", item.a, badge = "Geometry")
            }
            Regex("""\b(3d shapes|all 3d|3d solids|solid shapes|spade|3d spade)\b""").containsMatchIn(q) -> {
                val item = mathShapes.first { it.q == "3d shapes list" }
                BotReply("3D Shapes (Solids) & Formulas", item.a, badge = "Geometry")
            }
            Regex("""\b(types of triangle|triangle types|kinds of triangle)\b""").containsMatchIn(q) -> {
                val item = mathShapes.first { it.q == "types of triangle" }
                BotReply("Types of Triangles", item.a, badge = "Geometry")
            }
            Regex("""\b(types of rectangle|types of quadrilateral|quadrilateral types)\b""").containsMatchIn(q) -> {
                val item = mathShapes.first { it.q == "types of quadrilateral" }
                BotReply("Types of Quadrilaterals & Rectangles", item.a, badge = "Geometry")
            }
            Regex("""\b(circle parts|parts of circle|about circle|circle terms)\b""").containsMatchIn(q) -> {
                val item = mathShapes.first { it.q == "circle parts and properties" }
                BotReply("Circle Parts & Properties", item.a, badge = "Geometry")
            }
            else -> null
        }
    }

    private fun toTitleCase(text: String): String {
        return text.split(" ").joinToString(" ") { word ->
            word.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.US) else it.toString() }
        }
    }
}
