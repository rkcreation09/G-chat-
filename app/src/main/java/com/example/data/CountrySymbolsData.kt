package com.example.data

import com.example.data.SeedKnowledge.SeedItem
import com.example.engine.BotReply
import java.util.Locale

/**
 * Compact offline table of National Anthems & National Symbols (Animal, Bird, Flower/Tree)
 * for all 195 sovereign nations, with focused intent-aware answers:
 * - "national anthem of nepal" -> JUST the anthem
 * - "national animal of india" -> JUST Bengal Tiger
 * - "national bird of usa" -> JUST Bald Eagle
 * - "national symbols of japan" -> clean full symbol card
 */
object CountrySymbolsData {

    data class SymbolRecord(
        val country: String,
        val anthem: String,
        val animal: String,
        val bird: String,
        val flower: String,
    )

    // Format: Country|National Anthem|Animal|Bird|Flower/Emblem
    private val rawRows = """
Afghanistan|This Is the Home of the Brave|Snow Leopard|Golden Eagle|Tulip
Albania|Himni i Flamurit|Golden Eagle|Golden Eagle|Red Poppy
Algeria|Kassaman|Fennec Fox|Barbara Partridge|Iris
Andorra|El Gran Carlemany|Pyrenean Chamois|Bearded Vulture|Grandalla (Narcissus)
Angola|Angola Avante|Giant Sable Antelope|Red-crested Turaco|Welwitschia
Antigua and Barbuda|Fair Antigua, We Salute Thee|Fallow Deer|Magnificent Frigatebird|Dagger Log
Argentina|Himno Nacional Argentino|Cougar (Puma)|Rufous Hornero|Ceibo
Armenia|Mer Hayrenik|Eagle (emblem)|Golden Eagle|Apricot / Forget-me-not
Australia|Advance Australia Fair|Red Kangaroo|Emu|Golden Wattle
Austria|Land der Berge, Land am Strome|Eagle (emblem)|Barn Swallow|Edelweiss
Azerbaijan|Azərbaycan Marşı|Karabakh Horse|Caucasian Grouse|Khari-bulbul
Bahamas|March On, Bahamaland|Blue Marlin|American Flamingo|Yellow Elder
Bahrain|Bahrainona|Arabian Oryx|White-cheeked Bulbul|Not officially designated
Bangladesh|Amar Shonar Bangla|Royal Bengal Tiger|Oriental Magpie-Robin (Doel)|Water Lily (Shapla)
Barbados|In Plenty and In Time of Need|Green Monkey (cultural)|Brown Pelican|Pride of Barbados
Belarus|My, Belarusy|European Bison (Wisent)|White Stork|Cornflower / Flax
Belgium|La Brabançonne|Lion (heraldic)|Common Kestrel|Red Poppy
Belize|Land of the Free|Baird's Tapir|Keel-billed Toucan|Black Orchid
Benin|L'Aube Nouvelle|Leopard (heraldic)|Not officially designated|Not officially designated
Bhutan|Druk Tsendhen|Takin|Raven|Blue Poppy
Bolivia|Bolivianos, el hado propicio|Llama / Alpaca|Andean Condor|Kantuta
Bosnia and Herzegovina|Državna himna Bosne i Hercegovine|Bosnian Tornjak (cultural)|Not officially designated|Golden Lily
Botswana|Fatshe leno la rona|Plains Zebra|Lilac-breasted Roller|Devil's Claw (cultural)
Brazil|Hino Nacional Brasileiro|Jaguar|Rufous-bellied Thrush|Golden Trumpet Tree (Ipê)
Brunei|Allah Peliharakan Sultan|Not officially designated|Not officially designated|Simpor Flower
Bulgaria|Mila Rodino|Lion|Not officially designated|Damask Rose
Burkina Faso|Une Seule Nuit|White Stallion|Not officially designated|Not officially designated
Burundi|Burundi Bwacu|Lion (heraldic)|Not officially designated|Not officially designated
Cabo Verde|Cântico da Liberdade|Not officially designated|Grey-headed Kingfisher|Not officially designated
Cambodia|Nokor Reach|Kouprey|Giant Ibis|Rumduol
Cameroon|O Cameroon, Cradle of Our Forefathers|Lion (heraldic)|Not officially designated|Not officially designated
Canada|O Canada|North American Beaver|Grey Jay (cultural)|Maple Leaf
Central African Republic|La Renaissance|African Forest Elephant (cultural)|Not officially designated|Not officially designated
Chad|La Tchadienne|Goat & Lion (heraldic)|Not officially designated|Not officially designated
Chile|Himno Nacional de Chile|Huemul (South Andean Deer)|Andean Condor|Copihue
China|March of the Volunteers|Giant Panda|Red-crowned Crane (unofficial)|Peony / Plum Blossom
Colombia|¡Oh, gloria inmarcesible!|Andean Condor|Andean Condor|Mayflower Orchid
Comoros|Udzima wa ya Masiwa|Not officially designated|Not officially designated|Ylang-Ylang (cultural)
Congo|La Congolaise|African Elephant (heraldic)|Not officially designated|Not officially designated
Costa Rica|Noble patria, tu hermosa bandera|White-tailed Deer|Clay-colored Thrush|Guaria Morada Orchid
Côte d'Ivoire|L'Abidjanaise|African Elephant|White-cheeked Turaco|Not officially designated
Croatia|Lijepa naša domovino|Pine Marten (Kuna)|Common Nightingale|Iris croatica
Cuba|El Himno de Bayamo|Not officially designated|Cuban Trogon (Tocororo)|White Mariposa Jasmine
Cyprus|Hymn to Liberty|Cypriot Mouflon|Not officially designated|Cyclamen cyprium
Czechia|Kde domov můj|Double-tailed Lion|Not officially designated|Linden Tree
Democratic Republic of the Congo|Debout Congolais|Okapi|Congo Peafowl|Not officially designated
Denmark|Der er et yndigt land|Red Squirrel (cultural)|Mute Swan|Red Clover / Daisy
Djibouti|Djibouti|Not officially designated|Not officially designated|Not officially designated
Dominica|Isle of Beauty, Isle of Splendour|Sisserou Parrot|Sisserou Parrot|Carib Wood
Dominican Republic|Himno Nacional|Not officially designated|Palmchat|Bayahibe Rose
Ecuador|Salve, Oh Patria|Andean Condor|Andean Condor|Rose (cultural)
Egypt|Bilady, Bilady, Bilady|Steppe Eagle (emblem)|Steppe Eagle|Egyptian Lotus
El Salvador|Himno Nacional de El Salvador|Not officially designated|Turquoise-browed Motmot|Izote
Equatorial Guinea|Caminemos pisando las sendas|Not officially designated|Not officially designated|Silk-cotton Tree
Eritrea|Ertra, Ertra, Ertra|Arabian Camel (emblem)|Not officially designated|Not officially designated
Estonia|Mu isamaa, mu õnn ja rõõm|Grey Wolf|Barn Swallow|Cornflower
Eswatini|Nkulunkulu Mnikati wetibusiso temaSwati|Lion & Elephant (emblem)|Purple-crested Turaco|Not officially designated
Ethiopia|Wodefit Gesgeshi, Widd Innat Ityopp'ya|Lion of Judah / Ethiopian Wolf|Abyssinian Roller (cultural)|Calla Lily
Fiji|Meda Dau Doka|Banded Iguana (cultural)|Collared Lory|Tagimoucia
Finland|Maamme / Vårt land|Brown Bear|Whooper Swan|Lily of the Valley
France|La Marseillaise|Gallic Rooster|Gallic Rooster|Iris / Fleur-de-lis
Gabon|La Concorde|Black Panther (heraldic)|Not officially designated|Not officially designated
Gambia|For The Gambia Our Homeland|Not officially designated|Not officially designated|Not officially designated
Georgia|Tavisupleba|Wolf (cultural)|Golden Pheasant (cultural)|Not officially designated
Germany|Deutschlandlied (3rd stanza)|Federal Eagle (Bundesadler)|Eagle|Oak / Cornflower
Ghana|God Bless Our Homeland Ghana|Tawny Eagle (emblem)|Tawny Eagle|Not officially designated
Greece|Hymn to Liberty|Dolphin (cultural)|Little Owl (Athena)|Bear's Breech / Olive Branch
Grenada|Hail Grenada|Grenada Dove|Grenada Dove|Bougainvillea
Guatemala|Himno Nacional de Guatemala|Not officially designated|Resplendent Quetzal|Monja Blanca Orchid
Guinea|Liberté|African Elephant (emblem)|Not officially designated|Not officially designated
Guinea-Bissau|Esta É a Nossa Pátria Bem Amada|Not officially designated|Not officially designated|Not officially designated
Guyana|Dear Land of Guyana, of Rivers and Plains|Jaguar|Hoatzin (Canje Pheasant)|Victoria Regia Water Lily
Haiti|La Dessalinienne|Not officially designated|Hispaniolan Trogon|Hibiscus
Honduras|Himno Nacional de Honduras|White-tailed Deer|Scarlet Macaw|Orchid (Brassavola digbyana)
Hungary|Himnusz|Turul (mythic bird)|Turul / Great Bustard|Tulip
Iceland|Lofsöngur|Arctic Fox / Falcon (cultural)|Gyrfalcon|Mountain Avens
India|Jana Gana Mana (by Rabindranath Tagore)|Bengal Tiger|Indian Peacock|Lotus
Indonesia|Indonesia Raya|Komodo Dragon|Javan Hawk-Eagle|Moon Orchid & Jasmine
Iran|Soroud-e Melli-ye Jomhouri-ye Eslami-ye Iran|Asiatic Lion (historic)|Common Nightingale|Red Tulip / Damask Rose
Iraq|Mawtini|Chukar Partridge (cultural)|Chukar Partridge|Red Rose
Ireland|Amhrán na bhFiann|Irish Hare / Stag (cultural)|Northern Lapwing|Shamrock
Israel|Hatikvah|Gazelle (cultural)|Hoopoe|Anemone coronaria
Italy|Il Canto degli Italiani|Italian Wolf|Italian Sparrow (cultural)|White Daisy / Strawberry Tree
Jamaica|Jamaica, Land We Love|Not officially designated|Red-billed Streamertail|Lignum Vitae
Japan|Kimigayo|Sika Deer / Koi (cultural)|Green Pheasant|Cherry Blossom (Sakura) & Chrysanthemum
Jordan|As-Salam al-Malaki al-Urduni|Arabian Oryx|Sinai Rosefinch|Black Iris
Kazakhstan|Meniñ Qazaqstanym|Steppe Eagle / Snow Leopard|Steppe Eagle|Lily (cultural)
Kenya|Ee Mungu Nguvu Yetu|African Lion|Lilac-breasted Roller|Tropical Orchid (cultural)
Kiribati|Kunan Kiribati|Not officially designated|Great Frigatebird|Not officially designated
Kuwait|Al-Nasheed Al-Watani|Arabian Camel|Falcon|Arfaj
Kyrgyzstan|Kyrgyz Respublikasynyn Mamlekettik Gimni|Snow Leopard|White Falcon (Ak Shumkar)|Aigul Flower
Laos|Pheng Xat Lao|Asian Elephant|Siamese Fireback|Champa (Plumeria)
Latvia|Dievs, svētī Latviju!|Two-spotted Ladybird (insect)|White Wagtail|Ox-eye Daisy
Lebanon|Kulluna lil-Watan|Striped Hyena|Not officially designated|Lebanon Cedar
Lesotho|Lesotho Fatše La Bo-Ntat'a Rona|Black Rhinoceros (cultural)|Not officially designated|Spiral Aloe
Liberia|All Hail, Liberia, Hail!|Lion (cultural)|Garden Bulbul|Pepper (cultural)
Libya|Libya, Libya, Libya|Arabian Horse (cultural)|Not officially designated|Pomegranate Blossom
Liechtenstein|Oben am jungen Rhein|Not officially designated|Not officially designated|Yellow Lily
Lithuania|Tautiška giesmė|Not officially designated|White Stork|Rue (Rūta)
Luxembourg|Ons Heemecht|Red Lion (heraldic)|Goldcrest|Rose
Madagascar|Ry Tanindrazanay malala ô|Ring-tailed Lemur|Vanga (cultural)|Baobab / Traveller's Palm
Malawi|Mulungu dalitsa Malaŵi|Thomson's Gazelle (cultural)|Bar-tailed Trogon|Lotus
Malaysia|Negaraku|Malayan Tiger|Rhinoceros Hornbill|Hibiscus (Bunga Raya)
Maldives|Gaumii Salaam|Yellowfin Tuna (cultural)|White-breasted Waterhen|Pink Rose
Mali|Le Mali|Not officially designated|Not officially designated|Not officially designated
Malta|L-Innu Malti|Pharaoh Hound (cultural)|Blue Rock Thrush|Widnet il-Baħar
Marshall Islands|Forever Marshall Islands|Not officially designated|Not officially designated|Plumeria
Mauritania|Bilāda l-ubāti l-humāti l-kirāmi|Not officially designated|Not officially designated|Not officially designated
Mauritius|Motherland|Dodo (historic symbol)|Mauritius Kestrel|Trochetia boutoniana
Mexico|Himno Nacional Mexicano|Xoloitzcuintli / Jaguar|Golden Eagle|Dahlia
Micronesia|Patriots of Micronesia|Not officially designated|Not officially designated|Not officially designated
Moldova|Limba noastră|Aurochs (heraldic)|Not officially designated|Not officially designated
Monaco|Hymne Monégasque|European Hedgehog (cultural)|Not officially designated|Carnation
Mongolia|Mongol Ulsyn Töriin Duulal|Przewalski's Horse|Saker Falcon|Not officially designated
Montenegro|Oj, svijetla majska zoro|Golden Eagle (heraldic)|Eagle|Not officially designated
Morocco|Cherifian Hymn|Barbary Lion|Not officially designated|Not officially designated
Mozambique|Pátria Amada|African Elephant|Not officially designated|Not officially designated
Myanmar|Kaba Ma Kyei|Tiger / Green Peafowl|Grey Peacock-Pheasant|Padauk
Namibia|Namibia, Land of the Brave|Gemsbok (Oryx)|African Fish Eagle|Welwitschia
Nauru|Nauru Bwiema|Not officially designated|Great Frigatebird|Calophyllum
Nepal|Sayaun Thunga Phool Ka (words: Byakul Maila, music: Amber Gurung)|Cow (Gai)|Himalayan Monal (Danphe)|Rhododendron (Lali Gurans)
Netherlands|Wilhelmus|Lion (heraldic)|Black-tailed Godwit|Tulip (cultural)
New Zealand|God Defend New Zealand|Kiwi|Kiwi|Silver Fern / Kōwhai
Nicaragua|Salve a ti, Nicaragua|Not officially designated|Turquoise-browed Motmot|Sacuanjoche
Niger|L'Honneur de la Patrie|Dama Gazelle (cultural)|Not officially designated|Not officially designated
Nigeria|Nigeria, We Hail Thee|Eagle (heraldic)|Black Crowned Crane|Costus spectabilis
North Korea|Aegukka|Chollima (mythic winged horse)|Northern Goshawk|Magnolia
North Macedonia|Denes nad Makedonija|Lion (heraldic)|Not officially designated|Not officially designated
Norway|Ja, vi elsker dette landet|Moose / Lion (heraldic)|White-throated Dipper|Heather / Purple Saxifrage
Oman|Nashid as-Salam as-Sultani|Arabian Oryx|Not officially designated|Not officially designated
Pakistan|Qaumi Taranah|Markhor|Chukar Partridge|Jasmine (Chambeli)
Palau|Belau rekid|Saltwater Crocodile (cultural)|Palau Fruit Dove|Not officially designated
Palestine|Fida'i|Mountain Gazelle|Palestine Sunbird|Faqua'a Iris
Panama|Himno Istmeño|Not officially designated|Harpy Eagle|Holy Ghost Orchid
Papua New Guinea|O Arise, All You Sons|Dugong|Raggiana Bird-of-Paradise|Sepik Blue Orchid
Paraguay|Paraguayos, República o Muerte|Pampas Fox (cultural)|Bare-throated Bellbird|Mburucuyá (Passionflower)
Peru|Himno Nacional del Perú|Vicuña|Andean Cock-of-the-rock|Cantua
Philippines|Lupang Hinirang|Carabao (cultural)|Philippine Eagle|Sampaguita Jasmine
Poland|Mazurek Dąbrowskiego|European Bison (Wisent)|White-tailed Eagle|Red Poppy
Portugal|A Portuguesa|Iberian Wolf / Rooster of Barcelos|Not officially designated|Lavender / Olive Tree
Qatar|As Salam al Amiri|Arabian Oryx|Peregrine Falcon|Qataf
Romania|Deșteaptă-te, române!|Eurasian Lynx|Golden Eagle (heraldic)|Dog Rose / Peony
Russia|State Anthem of the Russian Federation|Brown Bear (cultural)|Double-headed Eagle (heraldic)|Chamomile
Rwanda|Rwanda Nziza|Leopard (cultural)|Grey Crowned Crane|Not officially designated
Saint Kitts and Nevis|O Land of Beauty!|Vervet Monkey (cultural)|Brown Pelican|Royal Poinciana
Saint Lucia|Sons and Daughters of Saint Lucia|Saint Lucia Parrot|Saint Lucia Parrot|Rose / Marguerite
Saint Vincent and the Grenadines|Saint Vincent, Land so beautiful|Saint Vincent Amazon|Saint Vincent Amazon|Soufrière Tree
Samoa|The Banner of Freedom|Not officially designated|Tooth-billed Pigeon|Teuila (Red Ginger)
San Marino|Inno Nazionale della Repubblica|Not officially designated|Not officially designated|Cyclamen
São Tomé and Príncipe|Independência total|Not officially designated|Not officially designated|Not officially designated
Saudi Arabia|Aash Al-Malik|Arabian Camel|Peregrine Falcon|Arfaj
Senegal|Pincez tous vos koras, frappez les balafons|Lion|Not officially designated|Baobab Tree
Serbia|Bože pravde|Grey Wolf / Eagle (heraldic)|Eastern Imperial Eagle|Plum / Lily of the Valley
Seychelles|Koste Seselwa|Not officially designated|Seychelles Black Parrot|Tropicbird Orchid
Sierra Leone|High We Exalt Thee, Realm of the Free|Chimpanzee (cultural)|Not officially designated|Not officially designated
Singapore|Majulah Singapura|Lion (Merlion symbol)|Crimson Sunbird|Vanda Miss Joaquim Orchid
Slovakia|Nad Tatrou sa blýska|Not officially designated|Not officially designated|Tilia (Linden)
Slovenia|Zdravljica|Lipizzan Horse / Ibex|Not officially designated|Carnation
Solomon Islands|God Save Our Solomon Islands|Not officially designated|Not officially designated|Hibiscus
Somalia|Qolobaa Calankeed|Leopard (heraldic)|Not officially designated|Not officially designated
South Africa|National Anthem of South Africa|Springbok|Blue Crane|King Protea
South Korea|Aegukga|Siberian Tiger (cultural)|Korean Magpie|Mugunghwa (Rose of Sharon)
South Sudan|South Sudan Oyee!|Not officially designated|African Fish Eagle|Not officially designated
Spain|Marcha Real|Bull (cultural)|Spanish Imperial Eagle|Red Carnation
Sri Lanka|Sri Lanka Matha|Sri Lankan Giant Squirrel|Sri Lankan Junglefowl|Blue Water Lily
Sudan|Nahnu Jund Allah Jund Al-Watan|Secretarybird (emblem)|Secretarybird|Not officially designated
Suriname|God zij met ons Suriname|Not officially designated|Lesser Kiskadee|Faja Lobi
Sweden|Du gamla, Du fria|Elk / Moose (cultural)|Common Blackbird|Linnaea borealis
Switzerland|Swiss Psalm|Not officially designated|Not officially designated|Edelweiss
Syria|Humāt ad-Diyār|Syrian Brown Bear (cultural)|Hawk of Quraish (emblem)|Damask Rose
Tajikistan|Surudi Milli|Marco Polo Sheep|Not officially designated|Not officially designated
Tanzania|Mungu ibariki Afrika|Giraffe|Not officially designated|Not officially designated
Thailand|Phleng Chat Thai|Asian Elephant|Siamese Fireback|Ratchaphruek (Golden Shower)
Timor-Leste|Pátria|Saltwater Crocodile (legend)|Not officially designated|Not officially designated
Togo|Salut à toi, pays de nos aïeux|Lion (heraldic)|Not officially designated|Not officially designated
Tonga|Ko e fasi 'o e tu'i 'o e 'Otu Tonga|Not officially designated|Not officially designated|Heilala
Trinidad and Tobago|Forged from the Love of Liberty|Not officially designated|Scarlet Ibis & Cocrico|Chaconia
Tunisia|Humat al-Hima|Fennec Fox (cultural)|Not officially designated|Jasmine
Turkey|İstiklâl Marşı|Grey Wolf (cultural)|Redwing (cultural)|Tulip
Turkmenistan|Garaşsyz, Bitarap Türkmenistanyň Döwlet Gimni|Akhal-Teke Horse|Not officially designated|Not officially designated
Tuvalu|Tuvalu mo te Atua|Not officially designated|Not officially designated|Not officially designated
Uganda|Oh Uganda, Land of Beauty|Uganda Kob|Grey Crowned Crane|Not officially designated
Ukraine|Shche ne vmerla Ukraina|Not officially designated|White Stork (cultural)|Viburnum (Kalyna) / Sunflower
United Arab Emirates|Ishy Bilady|Arabian Oryx|Peregrine Falcon|Tribulus omanense
United Kingdom|God Save the King|Lion (heraldic)|European Robin (cultural)|Tudor Rose
United States|The Star-Spangled Banner|American Bison|Bald Eagle|Rose
Uruguay|Himno Nacional de Uruguay|Not officially designated|Southern Lapwing|Ceibo
Uzbekistan|Oʻzbekiston Respublikasining Davlat Madhiyasi|Not officially designated|Humo (mythic bird)|Not officially designated
Vanuatu|Yumi, Yumi, Yumi|Not officially designated|Not officially designated|Not officially designated
Vatican City|Inno e Marcia Pontificia|Not officially designated|Not officially designated|White Lily (cultural)
Venezuela|Gloria al Bravo Pueblo|Not officially designated|Venezuelan Troupial|Mayflower Orchid
Vietnam|Tiến Quân Ca|Water Buffalo (cultural)|Not officially designated|Lotus
Yemen|United Republic|Not officially designated|Not officially designated|Coffee Blossom
Zambia|Stand and Sing of Zambia, Proud and Free|Not officially designated|African Fish Eagle|Not officially designated
Zimbabwe|Simudzai Mureza WeZimbabwe|Sable Antelope|Zimbabwe Bird (Fish Eagle)|Flame Lily
""".trimIndent()

    private val aliases = mapOf(
        "usa" to "United States",
        "us" to "United States",
        "america" to "United States",
        "uk" to "United Kingdom",
        "britain" to "United Kingdom",
        "england" to "United Kingdom",
        "uae" to "United Arab Emirates",
        "holland" to "Netherlands",
        "czech republic" to "Czechia",
        "burma" to "Myanmar",
        "korea" to "South Korea",
    )

    val all: List<SymbolRecord> by lazy {
        rawRows.lineSequence()
            .filter { it.isNotBlank() }
            .map { line ->
                val p = line.split("|")
                SymbolRecord(p[0], p[1], p[2], p[3], p[4])
            }
            .toList()
    }

    fun allSeedItems(): List<SeedItem> = all.map { r ->
        SeedItem(
            q = "national symbols of ${r.country.lowercase(Locale.US)}",
            a = "Anthem: ${r.anthem} | Animal: ${r.animal} | Bird: ${r.bird} | Flower/Tree: ${r.flower}",
            category = "National Symbols",
            keywords = "national anthem animal bird flower tree symbol ${r.country.lowercase(Locale.US)} ${r.anthem.lowercase(Locale.US)}",
        )
    }

    fun lookupDirect(rawNormalized: String): BotReply? {
        val q = rawNormalized.trim().lowercase(Locale.US)
            .replace(Regex("""[?.!]+$"""), "")

        val wantsAnthem = Regex("""\b(national anthem|anthem|rashtriya gaan|rastra gaan)\b""").containsMatchIn(q)
        val wantsAnimal = Regex("""\b(national animal|animal of)\b""").containsMatchIn(q)
        val wantsBird = Regex("""\b(national bird|bird of)\b""").containsMatchIn(q)
        val wantsFlower = Regex("""\b(national flower|national tree|national plant|flower of)\b""").containsMatchIn(q)
        val wantsAllSymbols = Regex("""\b(national symbols?|national objects?|national emblems?)\b""").containsMatchIn(q)

        if (!wantsAnthem && !wantsAnimal && !wantsBird && !wantsFlower && !wantsAllSymbols) return null

        // Broad list query: "all national anthems"
        if (Regex("""\b(all|list)\s+national\s+(anthems?|symbols?|animals?|birds?)\b""").containsMatchIn(q)) {
            val preview = all.take(20).joinToString("\n") {
                "• ${it.country}: ${it.anthem}"
            }
            return BotReply(
                title = "National Anthems & Symbols (${all.size} Countries)",
                body = "Ask any country directly, e.g., 'national anthem of Nepal', 'national animal of India', 'national bird of USA', or 'national symbols of Japan'.",
                detailBox = "$preview\n… (+${all.size - 20} more countries available offline!)",
                badge = "National Symbols",
            )
        }

        // Find matching country (longest name first so "South Korea" beats "Korea" & "Dominican Republic" beats "Dominica")
        val record = all.sortedByDescending { it.country.length }
            .firstOrNull { r -> Regex("""\b${Regex.escape(r.country.lowercase(Locale.US))}\b""").containsMatchIn(q) }
            ?: aliases.entries.firstOrNull { (alias, _) -> Regex("""\b${Regex.escape(alias)}\b""").containsMatchIn(q) }
                ?.let { (_, target) -> all.firstOrNull { it.country.equals(target, ignoreCase = true) } }
            ?: return null

        return when {
            wantsAnthem && !wantsAllSymbols && !wantsAnimal && !wantsBird && !wantsFlower ->
                BotReply(
                    title = "National Anthem of ${record.country}",
                    body = record.anthem,
                    badge = "Anthem",
                )
            wantsAnimal && !wantsAllSymbols && !wantsAnthem && !wantsBird && !wantsFlower ->
                BotReply(
                    title = "National Animal of ${record.country}",
                    body = record.animal,
                    badge = "National Symbol",
                )
            wantsBird && !wantsAllSymbols && !wantsAnthem && !wantsAnimal && !wantsFlower ->
                BotReply(
                    title = "National Bird of ${record.country}",
                    body = record.bird,
                    badge = "National Symbol",
                )
            wantsFlower && !wantsAllSymbols && !wantsAnthem && !wantsAnimal && !wantsBird ->
                BotReply(
                    title = "National Flower/Tree of ${record.country}",
                    body = record.flower,
                    badge = "National Symbol",
                )
            else ->
                BotReply(
                    title = "National Symbols of ${record.country}",
                    body = "National Anthem: ${record.anthem}",
                    detailBox = "• National Animal: ${record.animal}\n• National Bird: ${record.bird}\n• National Flower/Tree: ${record.flower}",
                    badge = "National Symbols",
                )
        }
    }
}
