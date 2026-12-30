package com.example.data

import com.example.data.local.KnowledgeEntity
import com.example.engine.BotReply
import java.util.Locale

data class CountryRecord(
    val name: String,
    val capital: String,
    val region: String,
    val currency: String,
    val fact: String,
)

/**
 * Compact offline database of all 195 sovereign countries (193 UN members + Vatican City + Palestine).
 * Stored as a dense pipe-delimited string so the entire globe takes only ~17 KB inside the APK.
 */
object WorldCountriesData {
    private val rawRows = """
Afghanistan|Kabul|South Asia|AFN|Mountainous landlocked nation on the historic Silk Road.
Albania|Tirana|Europe|ALL|Adriatic Balkan nation known as the Land of the Eagles.
Algeria|Algiers|Africa|DZD|Largest country in Africa by land area.
Andorra|Andorra la Vella|Europe|EUR|Pyrenean microstate between France and Spain.
Angola|Luanda|Africa|AOA|Southern African nation rich in minerals and coastline.
Antigua and Barbuda|Saint John's|North America|XCD|Twin-island Caribbean state famed for beaches.
Argentina|Buenos Aires|South America|ARS|Home to Patagonia, Andes peaks, and tango.
Armenia|Yerevan|Asia|AMD|Ancient Caucasus country near Mount Ararat.
Australia|Canberra|Oceania|AUD|Both a country and a continent, home to unique marsupials.
Austria|Vienna|Europe|EUR|Alpine nation celebrated for classical music heritage.
Azerbaijan|Baku|Asia|AZN|Caspian Sea nation bridging Eastern Europe and West Asia.
Bahamas|Nassau|North America|BSD|Atlantic archipelago of more than 700 islands.
Bahrain|Manama|Middle East|BHD|Island kingdom in the Persian Gulf.
Bangladesh|Dhaka|South Asia|BDT|Home to the Sundarbans, largest mangrove forest on Earth.
Barbados|Bridgetown|North America|BBD|Eastern Caribbean coral-island nation.
Belarus|Minsk|Europe|BYN|Landlocked Eastern European country known for forests.
Belgium|Brussels|Europe|EUR|Hosts EU headquarters; famous for chocolate and waffles.
Belize|Belmopan|North America|BZD|Home to the Great Blue Hole barrier reef.
Benin|Porto-Novo|Africa|XOF|West African nation with rich Dahomey history.
Bhutan|Thimphu|South Asia|BTN|Himalayan kingdom known for Gross National Happiness.
Bolivia|Sucre / La Paz|South America|BOB|Home to Salar de Uyuni, world's largest salt flat.
Bosnia and Herzegovina|Sarajevo|Europe|BAM|Mountainous Balkan state with historic Ottoman bridges.
Botswana|Gaborone|Africa|BWP|Home to the Okavango Delta and Kalahari Desert.
Brazil|Brasília|South America|BRL|Largest country in South America; hosts most of the Amazon.
Brunei|Bandar Seri Begawan|Southeast Asia|BND|Small wealthy sultanate on Borneo Island.
Bulgaria|Sofia|Europe|BGN|Southeastern European state known for the Rose Valley.
Burkina Faso|Ouagadougou|Africa|XOF|Landlocked West African nation in the Sahel.
Burundi|Gitega|Africa|BIF|Great Lakes nation in East-Central Africa.
Cabo Verde|Praia|Africa|CVE|Volcanic island country off West Africa.
Cambodia|Phnom Penh|Southeast Asia|KHR|Home to the ancient temple complex of Angkor Wat.
Cameroon|Yaoundé|Africa|XAF|Central African country known as Africa in Miniature.
Canada|Ottawa|North America|CAD|Second-largest country by area with the longest coastline.
Central African Republic|Bangui|Africa|XAF|Landlocked country with vast rainforest wildlife.
Chad|N'Djamena|Africa|XAF|Central African country bordered by the Sahara Desert.
Chile|Santiago|South America|CLP|Longest north-south country; home to Atacama Desert.
China|Beijing|East Asia|CNY|Borders 14 countries; home to the Great Wall and pandas.
Colombia|Bogotá|South America|COP|Megadiverse nation with both Pacific and Caribbean coasts.
Comoros|Moroni|Africa|KMF|Volcanic archipelago between Madagascar and Mozambique.
Congo (Republic)|Brazzaville|Africa|XAF|Central African country on the Congo River.
Costa Rica|San José|North America|CRC|Known for biodiversity and running nearly on renewables.
Côte d'Ivoire|Yamoussoukro|Africa|XOF|World's leading producer of cocoa beans.
Croatia|Zagreb|Europe|EUR|Adriatic country famous for Dubrovnik and Plitvice Lakes.
Cuba|Havana|North America|CUP|Largest island nation in the Caribbean.
Cyprus|Nicosia|Europe|EUR|Eastern Mediterranean island with ancient ruins.
Czechia|Prague|Europe|CZK|Central European country with the most castles per area.
Democratic Republic of the Congo|Kinshasa|Africa|CDF|Second-largest country in Africa with massive rainforests.
Denmark|Copenhagen|Europe|DKK|Nordic kingdom famed for design and renewable wind power.
Djibouti|Djibouti|Africa|DJF|Strategic Horn of Africa nation on the Red Sea.
Dominica|Roseau|North America|XCD|Mountainous Caribbean island known as Nature Isle.
Dominican Republic|Santo Domingo|North America|DOP|Shares Hispaniola with Haiti; home to Pico Duarte.
Ecuador|Quito|South America|USD|Named after the Equator; includes the Galápagos Islands.
Egypt|Cairo|Africa|EGP|Home to the Nile River and Great Pyramids of Giza.
El Salvador|San Salvador|North America|USD|Smallest Central American country, known as Land of Volcanoes.
Equatorial Guinea|Malabo|Africa|XAF|Only African country with Spanish as main official language.
Eritrea|Asmara|Africa|ERN|Horn of Africa country along the Red Sea coast.
Estonia|Tallinn|Europe|EUR|Baltic digital pioneer with medieval Tallinn Old Town.
Eswatini|Mbabane / Lobamba|Africa|SZL|Small landlocked kingdom in Southern Africa.
Ethiopia|Addis Ababa|Africa|ETB|Never colonized; considered a cradle of coffee and humanity.
Fiji|Suva|Oceania|FJD|South Pacific archipelago of more than 300 islands.
Finland|Helsinki|Europe|EUR|Land of a Thousand Lakes and saunas.
France|Paris|Europe|EUR|Global hub for art, science, cuisine, and the Eiffel Tower.
Gabon|Libreville|Africa|XAF|Over 85% of Gabon is covered by tropical rainforest.
Gambia|Banjul|Africa|GMD|Smallest country in mainland Africa, along Gambia River.
Georgia|Tbilisi|Asia / Europe|GEL|Caucasus country known for mountains and ancient scripts.
Germany|Berlin|Europe|EUR|Europe's largest industrial economy and engineering hub.
Ghana|Accra|Africa|GHS|West African nation known for rich gold and cocoa heritage.
Greece|Athens|Europe|EUR|Birthplace of democracy, philosophy, and the Olympics.
Grenada|Saint George's|North America|XCD|Caribbean nation known as the Spice Isle.
Guatemala|Guatemala City|North America|GTQ|Heartland of ancient Maya civilization sites like Tikal.
Guinea|Conakry|Africa|GNF|Source of major West African rivers including the Niger.
Guinea-Bissau|Bissau|Africa|XOF|Coastal West African nation with the Bijagós Islands.
Guyana|Georgetown|South America|GYD|Only English-speaking country in South America.
Haiti|Port-au-Prince|North America|HTG|First independent Black republic in modern history (1804).
Honduras|Tegucigalpa|North America|HNL|Home to Copán Maya ruins and coral reefs.
Hungary|Budapest|Europe|HUF|Central European nation famous for thermal baths and Danube.
Iceland|Reykjavik|Europe|ISK|Powered by geothermal energy; land of volcanoes and glaciers.
India|New Delhi|South Asia|INR|Most populous country; famed for Taj Mahal and IT sector.
Indonesia|Jakarta|Southeast Asia|IDR|World's largest archipelago with over 17,000 islands.
Iran|Tehran|Middle East|IRR|Home to ancient Persian civilization and Zagros Mountains.
Iraq|Baghdad|Middle East|IQD|Historic Mesopotamia between the Tigris and Euphrates rivers.
Ireland|Dublin|Europe|EUR|Known as the Emerald Isle for its lush green landscapes.
Israel|Jerusalem|Middle East|ILS|Eastern Mediterranean hub of history and technology.
Italy|Rome|Europe|EUR|Leads the world in UNESCO World Heritage Sites.
Jamaica|Kingston|North America|JMD|Birthplace of reggae music and elite sprinters.
Japan|Tokyo|East Asia|JPY|Famous for Shinkansen bullet trains, robotics, and Mt. Fuji.
Jordan|Amman|Middle East|JOD|Home to the ancient rose-red rock city of Petra.
Kazakhstan|Astana|Central Asia|KZT|World's largest landlocked country.
Kenya|Nairobi|Africa|KES|Renowned for safaris in Maasai Mara and Great Rift Valley.
Kiribati|Tarawa|Oceania|AUD|Pacific island nation spanning all four hemispheres.
Kuwait|Kuwait City|Middle East|KWD|Gulf nation with one of the highest-valued currencies.
Kyrgyzstan|Bishkek|Central Asia|KGS|Rugged Tien Shan mountain republic in Central Asia.
Laos|Vientiane|Southeast Asia|LAK|Only landlocked nation in Southeast Asia.
Latvia|Riga|Europe|EUR|Baltic country known for forests and Art Nouveau capital.
Lebanon|Beirut|Middle East|LBP|Mediterranean country famed for cedar trees and history.
Lesotho|Maseru|Africa|LSL|High-altitude kingdom completely surrounded by South Africa.
Liberia|Monrovia|Africa|LRD|West African coastal nation founded in 1847.
Libya|Tripoli|Africa|LYD|North African nation largely covered by the Sahara.
Liechtenstein|Vaduz|Europe|CHF|Alpine microstate between Switzerland and Austria.
Lithuania|Vilnius|Europe|EUR|Southernmost Baltic nation with baroque old town.
Luxembourg|Luxembourg|Europe|EUR|Prosperous European Grand Duchy and financial center.
Madagascar|Antananarivo|Africa|MGA|Island famous for lemurs and giant baobab trees.
Malawi|Lilongwe|Africa|MWK|Known as the Warm Heart of Africa along Lake Malawi.
Malaysia|Kuala Lumpur|Southeast Asia|MYR|Home to the iconic Petronas Twin Towers.
Maldives|Malé|South Asia|MVR|Lowest-lying country on Earth; coral atolls in Indian Ocean.
Mali|Bamako|Africa|XOF|Historic home of Timbuktu and ancient trade empires.
Malta|Valletta|Europe|EUR|Tiny Mediterranean island nation packed with megaliths.
Marshall Islands|Majuro|Oceania|USD|Pacific atoll nation across 29 coral atolls.
Mauritania|Nouakchott|Africa|MRU|Where the Sahara Desert meets the Atlantic Ocean.
Mauritius|Port Louis|Africa|MUR|Indian Ocean island famed for lagoons and mountains.
Mexico|Mexico City|North America|MXN|Rich Aztec and Maya heritage and iconic cuisine.
Micronesia|Palikir|Oceania|USD|Over 600 small islands across the western Pacific.
Moldova|Chișinău|Europe|MDL|Small Eastern European country known for rolling hills.
Monaco|Monaco|Europe|EUR|Second-smallest country in the world, on the French Riviera.
Mongolia|Ulaanbaatar|East Asia|MNT|World's most sparsely populated sovereign country.
Montenegro|Podgorica|Europe|EUR|Adriatic Balkan nation of dramatic bays and peaks.
Morocco|Rabat|Africa|MAD|North African kingdom known for Atlas Mountains and souks.
Mozambique|Maputo|Africa|MZN|Southeastern African nation with long Indian Ocean coast.
Myanmar|Naypyidaw|Southeast Asia|MMK|Home to thousands of ancient pagodas in Bagan.
Namibia|Windhoek|Africa|NAD|Contains the towering red dunes of the Namib Desert.
Nauru|Yaren (de facto)|Oceania|AUD|World's smallest island country by land area.
Nepal|Kathmandu|South Asia|NPR|Home to Mount Everest (8,848.86 m) and Lumbini.
Netherlands|Amsterdam|Europe|EUR|Famous for canals, tulips, windmills, and cycling.
New Zealand|Wellington|Oceania|NZD|Alpine islands famed for Maori culture and fjords.
Nicaragua|Managua|North America|NIO|Largest Central American country; land of lakes and volcanoes.
Niger|Niamey|Africa|XOF|Sahel nation named after the Niger River.
Nigeria|Abuja|Africa|NGN|Africa's most populous nation and biggest film hub (Nollywood).
North Korea|Pyongyang|East Asia|KPW|Occupies the northern half of the Korean Peninsula.
North Macedonia|Skopje|Europe|MKD|Home to Lake Ohrid, one of Europe's oldest lakes.
Norway|Oslo|Europe|NOK|Nordic country famed for deep fjords and northern lights.
Oman|Muscat|Middle East|OMR|Arabian Peninsula nation with fjords and desert forts.
Pakistan|Islamabad|South Asia|PKR|Home to K2, the second-highest peak on Earth.
Palau|Ngerulmud|Oceania|USD|Western Pacific archipelago noted for marine conservation.
Palestine|East Jerusalem / Ramallah|Middle East|ILS|Historic Levantine territory on the Mediterranean and Jordan Valley.
Panama|Panama City|North America|PAB|Home to the Panama Canal linking Atlantic and Pacific oceans.
Papua New Guinea|Port Moresby|Oceania|PGK|Most linguistically diverse country with 800+ languages.
Paraguay|Asunción|South America|PYG|Landlocked South American country with Guaraní heritage.
Peru|Lima|South America|PEN|Home to Machu Picchu and the Andes Mountains.
Philippines|Manila|Southeast Asia|PHP|Archipelago of over 7,600 tropical islands.
Poland|Warsaw|Europe|PLN|Central European nation with rich history and salt mines.
Portugal|Lisbon|Europe|EUR|Westernmost mainland European country on the Atlantic.
Qatar|Doha|Middle East|QAR|Peninsula Gulf state with major global aviation hub.
Romania|Bucharest|Europe|RON|Home to Transylvania and the Carpathian Mountains.
Russia|Moscow|Europe / Asia|RUB|Largest country in the world by land area.
Rwanda|Kigali|Africa|RWF|Known as the Land of a Thousand Hills.
Saint Kitts and Nevis|Basseterre|North America|XCD|Smallest sovereign state in the Americas.
Saint Lucia|Castries|North America|XCD|Caribbean island famed for the twin Piton peaks.
Saint Vincent and the Grenadines|Kingstown|North America|XCD|Volcanic chain in the Lesser Antilles.
Samoa|Apia|Oceania|WST|Polynesian island nation in the South Pacific.
San Marino|San Marino|Europe|EUR|Oldest surviving republic in the world, inside Italy.
São Tomé and Príncipe|São Tomé|Africa|STN|Twin equatorial volcanic islands in Gulf of Guinea.
Saudi Arabia|Riyadh|Middle East|SAR|Largest country on the Arabian Peninsula.
Senegal|Dakar|Africa|XOF|Westernmost country on the African mainland.
Serbia|Belgrade|Europe|RSD|Balkan country situated on the Danube and Sava rivers.
Seychelles|Victoria|Africa|SCR|115-island Indian Ocean archipelago known for granite beaches.
Sierra Leone|Freetown|Africa|SLE|West African coastal nation with deep natural harbor.
Singapore|Singapore|Southeast Asia|SGD|High-tech garden city-state and global shipping hub.
Slovakia|Bratislava|Europe|EUR|Mountainous Central European nation with hundreds of caves.
Slovenia|Ljubljana|Europe|EUR|Alpine nation home to Lake Bled and Postojna Cave.
Solomon Islands|Honiara|Oceania|SBD|Nearly 1,000 islands in the South Pacific.
Somalia|Mogadishu|Africa|SOS|Has the longest coastline on mainland Africa.
South Africa|Pretoria / Cape Town / Bloemfontein|Africa|ZAR|Only country with three capital cities; famed for Table Mountain.
South Korea|Seoul|East Asia|KRW|Global leader in semiconductors, ships, and pop culture.
South Sudan|Juba|Africa|SSP|World's youngest sovereign nation (independent 2011).
Spain|Madrid|Europe|EUR|Home to Sagrada Família, flamenco, and diverse regions.
Sri Lanka|Sri Jayawardenepura Kotte|South Asia|LKR|Island nation famed for Ceylon tea and ancient cities.
Sudan|Khartoum|Africa|SDG|Where the White Nile and Blue Nile rivers meet.
Suriname|Paramaribo|South America|SRD|Smallest sovereign country in South America.
Sweden|Stockholm|Europe|SEK|Home of the Nobel Prizes and innovation hubs.
Switzerland|Bern|Europe|CHF|Alpine nation with four national languages and direct democracy.
Syria|Damascus|Middle East|SYP|Damascus is among the world's oldest continuously inhabited cities.
Tajikistan|Dushanbe|Central Asia|TJS|Over 90% of this country is covered by high mountains.
Tanzania|Dodoma|Africa|TZS|Home to Mount Kilimanjaro and Serengeti National Park.
Thailand|Bangkok|Southeast Asia|THB|Famed for golden temples, islands, and street food.
Timor-Leste|Dili|Southeast Asia|USD|Young Southeast Asian island nation (independent 2002).
Togo|Lomé|Africa|XOF|Narrow West African country on the Gulf of Guinea.
Tonga|Nukuʻalofa|Oceania|TOP|Polynesian kingdom of over 170 islands.
Trinidad and Tobago|Port of Spain|North America|TTD|Southernmost Caribbean island nation; birthplace of steelpan.
Tunisia|Tunis|Africa|TND|Northernmost country in Africa; home to ancient Carthage.
Turkey|Ankara|Asia / Europe|TRY|Transcontinental nation home to Istanbul and Cappadocia.
Turkmenistan|Ashgabat|Central Asia|TMT|Contains the Karakum Desert and Darvaza gas crater.
Tuvalu|Funafuti|Oceania|AUD|Tiny Polynesian coral-atoll nation in the Pacific.
Uganda|Kampala|Africa|UGX|Source of the White Nile; known as the Pearl of Africa.
Ukraine|Kyiv|Europe|UAH|Largest country entirely within Europe by land area.
United Arab Emirates|Abu Dhabi|Middle East|AED|Includes Dubai, home to the Burj Khalifa (828 m).
United Kingdom|London|Europe|GBP|Union of England, Scotland, Wales, and Northern Ireland.
United States|Washington, D.C.|North America|USD|Federal republic of 50 states spanning sea to sea.
Uruguay|Montevideo|South America|UYU|Compact South American democracy along Río de la Plata.
Uzbekistan|Tashkent|Central Asia|UZS|Home to Silk Road jewel cities Samarkand and Bukhara.
Vanuatu|Port Vila|Oceania|VUV|Y-shaped South Pacific volcanic archipelago.
Vatican City|Vatican City|Europe|EUR|Smallest independent country in the world (0.44 km²).
Venezuela|Caracas|South America|VES|Home to Angel Falls, world's highest uninterrupted waterfall.
Vietnam|Hanoi|Southeast Asia|VND|Famed for Hạ Long Bay, coffee culture, and mountain rice terraces.
Yemen|Sana'a|Middle East|YER|Southern tip of Arabian Peninsula with Socotra Island.
Zambia|Lusaka|Africa|ZMW|Shares Victoria Falls with Zimbabwe.
Zimbabwe|Harare|Africa|ZWL|Home to Great Zimbabwe ruins and Victoria Falls.
""".trimIndent()

    private val aliases = mapOf(
        "usa" to "United States",
        "us" to "United States",
        "america" to "United States",
        "uk" to "United Kingdom",
        "britain" to "United Kingdom",
        "england" to "United Kingdom",
        "uae" to "United Arab Emirates",
        "dubai" to "United Arab Emirates",
        "drc" to "Democratic Republic of the Congo",
        "holland" to "Netherlands",
        "czech republic" to "Czechia",
        "burma" to "Myanmar",
        "ivory coast" to "Côte d'Ivoire",
        "cape verde" to "Cabo Verde",
        "swaziland" to "Eswatini",
        "east timor" to "Timor-Leste",
        "korea" to "South Korea",
    )

    val all: List<CountryRecord> by lazy {
        rawRows.lineSequence()
            .filter { it.isNotBlank() }
            .map { line ->
                val p = line.split("|")
                CountryRecord(
                    name = p[0],
                    capital = p[1],
                    region = p[2],
                    currency = p[3],
                    fact = p[4],
                )
            }
            .toList()
    }

    private val byLowerName: Map<String, CountryRecord> by lazy {
        all.associateBy { it.name.lowercase(Locale.US) }
    }

    fun lookup(rawQuery: String): BotReply? {
        val q = rawQuery.trim().lowercase(Locale.US)
            .replace(Regex("""[?.!]+$"""), "")

        // Summary queries: "all countries", "countries in asia", "total countries"
        if (Regex("""\b(all countries|list countries|how many countries|total countries|world countries)\b""").containsMatchIn(q)) {
            val preview = all.take(40).joinToString(", ") { it.name }
            return BotReply(
                title = "All ${all.size} Sovereign Countries",
                body = "G-Chat stores all ${all.size} countries offline! Ask any country name (e.g. 'country japan', 'capital of brazil', 'countries in africa').",
                detailBox = "$preview … (+${all.size - 40} more in Vault)",
                badge = "Countries",
            )
        }

        Regex("""countries\s+(?:in|of)\s+([a-z ]+)""").find(q)?.let { m ->
            val regionKey = m.groupValues[1].trim()
            val matches = all.filter { it.region.lowercase(Locale.US).contains(regionKey) }
            if (matches.isNotEmpty()) {
                val label = regionKey.replaceFirstChar { it.titlecase(Locale.US) }
                return BotReply(
                    title = "Countries in $label (${matches.size})",
                    body = matches.joinToString(", ") { it.name },
                    detailBox = "Ask any country above for its capital, currency & key fact.",
                    badge = "Countries",
                )
            }
        }

        val wantsCapital = Regex("""\b(capital|capital city|rajdhani)\b""").containsMatchIn(q)
        val wantsCurrency = Regex("""\b(currency|money|mudra)\b""").containsMatchIn(q)
        val wantsRegion = Regex("""\b(where is|where's|which continent|which region|located|location of)\b""").containsMatchIn(q)

        val cleaned = q
            .replace(Regex("""^(?:what is|what's|whats|tell me|name|give me|show)\s+(?:the\s+)?"""), "")
            .replace(Regex("""^(?:country|about|capital city of|capital of|currency of|region of|continent of|info on|tell me about|facts about|fact about|location of|where is|where's|which continent is|which region is)\s+(?:the\s+)?"""), "")
            .replace(Regex("""\s+(?:capital city|capital|currency|money|continent|region|in|located)\s*$"""), "")
            .replace(Regex("""^the\s+"""), "")
            .trim()

        val aliased = aliases[cleaned]?.lowercase(Locale.US) ?: cleaned
        val exact = byLowerName[aliased]
        val match = exact ?: run {
            if (wantsCapital || wantsCurrency || q.startsWith("country ")) {
                all.sortedByDescending { it.name.length }
                    .firstOrNull { c -> Regex("""\b${Regex.escape(c.name.lowercase(Locale.US))}\b""").containsMatchIn(q) }
                    ?: aliases.entries.firstOrNull { (k, _) -> Regex("""\b${Regex.escape(k)}\b""").containsMatchIn(q) }
                        ?.let { byLowerName[it.value.lowercase(Locale.US)] }
            } else {
                null
            }
        }

        return match?.let { c ->
            when {
                wantsCapital -> BotReply(
                    title = "Capital of ${c.name}",
                    body = "The capital of ${c.name} is ${c.capital}.",
                    badge = "Capital",
                )
                wantsCurrency -> BotReply(
                    title = "Currency of ${c.name}",
                    body = "The currency of ${c.name} is ${c.currency}.",
                    badge = "Currency",
                )
                wantsRegion && !q.startsWith("country ") && !q.startsWith("about ") -> BotReply(
                    title = "Location of ${c.name}",
                    body = "${c.name} is located in ${c.region}.",
                    badge = "Location",
                )
                else -> BotReply(
                    title = c.name,
                    body = c.fact,
                    detailBox = "Capital: ${c.capital}\nRegion: ${c.region}\nCurrency: ${c.currency}",
                    badge = "Country",
                )
            }
        }
    }

    fun toKnowledgeEntities(): List<KnowledgeEntity> {
        val now = System.currentTimeMillis()
        return all.map { c ->
            val qText = "country ${c.name}"
            KnowledgeEntity(
                question = qText,
                normalizedQuestion = KnowledgeRepository.normalize(qText),
                answer = "${c.name} — Capital: ${c.capital} | Region: ${c.region} | Currency: ${c.currency}. ${c.fact}",
                category = "Countries",
                keywords = "${c.name} ${c.capital} ${c.region} ${c.currency} country capital currency",
                isUserAdded = false,
                updatedAt = now,
            )
        }
    }
}
