package com.example.data

import com.example.data.SeedKnowledge.SeedItem
import com.example.engine.BotReply
import java.util.Locale

/**
 * Rich, spoken-friendly encyclopedia pack about Nepal — ideal for both reading and
 * voice chat replies ("tell me about Nepal in details", "speak about Nepal", etc.).
 */
object NepalDetailedPack {

    private val detailedOverview = """
Nepal, officially the Federal Democratic Republic of Nepal, is a beautiful landlocked country in South Asia nestled in the heart of the Himalayas between China to the north and India to the south, east, and west. Covering 147,516 square kilometers, it rises dramatically from the lush southern Terai plains up through green middle hills to the highest snow-capped peaks on Earth.

Nepal is home to Mount Everest — known as Sagarmatha in Nepali — which stands 8,848.86 meters tall, along with eight of the world's fourteen highest mountains above 8,000 meters. The country is also the sacred birthplace of Siddhartha Gautama, known as Gautam Buddha, born in Lumbini in Rupandehi District.

Culturally, Nepal is remarkably diverse and peaceful. Over 124 mother tongues and more than 140 ethnic communities live together across 7 provinces and 77 districts. Its capital and largest city is Kathmandu, famous alongside Patan and Bhaktapur for ancient pagoda temples, woodcarving, and Durbar Squares. Major festivals include Dashain, Tihar, Holi, Chhath, Lhosar, Teej, and Udhauli and Ubhauli.

Nepal's national symbols include the Cow as national animal, the Himalayan Monal or Danphe as national bird, the Lali Gurans or Rhododendron as national flower, and the anthem Sayaun Thunga Phool Ka written by Byakul Maila. It is the only country in the world with a non-rectangular double-triangle flag, symbolizing the Himalayas, peace, and resilience. Its currency is the Nepalese Rupee, and its time zone is uniquely UTC plus 5 hours and 45 minutes.

Popular destinations include Pokhara, Chitwan National Park, Rara Lake, Tilicho Lake, Mustang, and Everest Base Camp. Traditional dishes like Dal Bhat Tarkari, Momo, Sel Roti, and Gundruk are beloved across the country.
""".trimIndent()

    private val nepalTopics: List<SeedItem> = listOf(
        SeedItem(
            "about nepal in detail",
            detailedOverview,
            "Nepal",
            "tell me about nepal speak talk say details overview full info nepal",
        ),
        SeedItem(
            "provinces of nepal",
            "Nepal has 7 federal provinces and 77 districts:\n1. Koshi Province (Capital: Biratnagar)\n2. Madhesh Province (Capital: Janakpur)\n3. Bagmati Province (Capital: Hetauda)\n4. Gandaki Province (Capital: Pokhara)\n5. Lumbini Province (Capital: Deukhuri)\n6. Karnali Province (Capital: Birendranagar)\n7. Sudurpashchim Province (Capital: Godawari)",
            "Nepal",
            "7 provinces capitals districts federal nepal",
        ),
        SeedItem(
            "flag of nepal",
            "Nepal has the world's ONLY non-rectangular national flag — formed by two stacked crimson-red triangles edged in deep blue.\n• Crimson red stands for bravery and the rhododendron flower.\n• Blue border stands for peace and harmony.\n• White Moon & Sun symbolize calm resolve and permanence — wishing Nepal endures as long as the sun and moon.",
            "Nepal",
            "nepal flag meaning triangle moon sun color",
        ),
        SeedItem(
            "festivals of nepal",
            "Major Festivals of Nepal:\n• Dashain: Biggest 15-day Hindu festival celebrating victory of good over evil (Tika & Jamara).\n• Tihar (Deepawali): 5-day Festival of Lights honoring crows, dogs, cows, oxen, and brothers-sisters (Bhai Tika).\n• Holi: Joyful spring festival of colors.\n• Chhath: Devotion to the rising and setting Sun in Terai & beyond.\n• Lhosar (Tamu, Sonam, Gyalpo): Himalayan New Year celebrations.\n• Udhauli & Ubhauli: Kirat seasonal harvest & planting festivals with Sakela dance.\n• Teej, Maghe Sankranti, Buddha Jayanti, Eid, Christmas & Indra Jatra.",
            "Nepal",
            "dashain tihar holi lhosar festival nepal culture",
        ),
        SeedItem(
            "rivers and lakes of nepal",
            "Major River Systems: Koshi (Sapta Koshi — largest), Gandaki (Narayani / Sapta Gandaki), and Karnali (longest inside Nepal).\nFamous Lakes:\n• Rara Lake (Mugu): Largest lake in Nepal.\n• Tilicho Lake (Manang): One of the world's highest lakes (4,919 m).\n• Shey Phoksundo Lake (Dolpa): Deepest lake in Nepal, bright turquoise.\n• Phewa Lake (Pokhara): Mirrors the Annapurna range.\n• Gosaikunda (Rasuwa): Sacred alpine pilgrimage lake.",
            "Nepal",
            "rara tilicho phewa koshi karnali gandaki river lake nepal",
        ),
        SeedItem(
            "food of nepal",
            "Beloved Traditional Foods of Nepal:\n• Dal Bhat Tarkari: Steamed rice, lentil soup, spiced vegetables, and pickles (daily staple).\n• Momo: Steamed or fried dumplings served with spicy tomato-sesame achar.\n• Sel Roti: Sweet ring-shaped rice bread made during Tihar and Dashain.\n• Gundruk: Fermented leafy greens, classic soup/pickle.\n• Dhindo: Hearty buckwheat/millet meal.\n• Yomari (Newari), Thukpa (Himalayan noodle soup), and Chiya (spiced milk tea).",
            "Nepal",
            "dal bhat momo sel roti gundruk food cuisine nepal",
        ),
        SeedItem(
            "unesco sites of nepal",
            "Nepal has 10 UNESCO World Heritage properties (8 cultural + 2 natural):\nCultural:\n• Lumbini (Birthplace of Lord Buddha)\n• Kathmandu Valley (7 monument zones: Kathmandu, Patan & Bhaktapur Durbar Squares, Swayambhunath, Boudhanath, Pashupatinath, Changunarayan)\nNatural:\n• Sagarmatha National Park (Mount Everest)\n• Chitwan National Park (One-horned rhino & Bengal tiger)",
            "Nepal",
            "unesco heritage sites lumbini chitwan sagarmatha pashupatinath nepal",
        ),
        SeedItem(
            "geography of nepal",
            "Nepal spans 147,516 km² across 3 ecological belts:\n1. Terai (south): Fertile lowland plains ('granary of Nepal'), home to Lumbini & Chitwan.\n2. Pahad (middle hills): Valleys including Kathmandu & Pokhara, terraced farms.\n3. Himal (north): High Himalayan range containing 8 of the world's 14 peaks above 8,000 m — Everest, Kanchenjunga, Lhotse, Makalu, Cho Oyu, Dhaulagiri, Manaslu, and Annapurna.",
            "Nepal",
            "terai hills himal mountains geography area 8000m nepal",
        ),
        SeedItem(
            "national heroes of nepal",
            "Famous National Luminaries (Rastriya Bibhutis) & Icons of Nepal:\nKing Janaka, Sita, Gautam Buddha, Anshuverma, Araniko, Ram Shah, Prithvi Narayan Shah, Bhimsen Thapa, Amar Singh Thapa, Balbhadra Kunwar, Bhanubhakta Acharya (Adikavi), Motiram Bhatta, King Tribhuvan, Shankhadhar Sakhwa, Bhakti Thapa, Mahaguru Phalgunanda, and Pasang Lhamu Sherpa.",
            "Nepal",
            "bibhuti heroes nepal history icons",
        ),
    )

    fun allSeedItems(): List<SeedItem> = nepalTopics

    fun lookupDirect(rawNormalized: String): BotReply? {
        val q = rawNormalized.trim().lowercase(Locale.US)
            .replace(Regex("""[?.!]+$"""), "")

        // Don't hijack essay or focused anthem/capital/history/language queries
        if (Regex("""\b(essay|composition|capital|currency|anthem|animal|bird|flower|history|language|languages|alphabet|earthquake|constitution|sugauli|kot massacre)\b""").containsMatchIn(q)) {
            return null
        }

        if (!q.contains("nepal") && !Regex("""\b(rara|tilicho|phewa|dashain|tihar|momo|dal bhat)\b""").containsMatchIn(q)) {
            return null
        }

        return when {
            Regex("""\b(province|provinces|state|states|district|districts)\b""").containsMatchIn(q) ->
                BotReply("7 Provinces of Nepal", nepalTopics[1].a, badge = "Nepal")
            Regex("""\b(flag)\b""").containsMatchIn(q) ->
                BotReply("National Flag of Nepal", nepalTopics[2].a, badge = "Nepal")
            Regex("""\b(festival|festivals|dashain|tihar|holi|lhosar)\b""").containsMatchIn(q) ->
                BotReply("Major Festivals of Nepal", nepalTopics[3].a, badge = "Nepal")
            Regex("""\b(river|rivers|lake|lakes|rara|tilicho|phewa|koshi|karnali|gandaki)\b""").containsMatchIn(q) ->
                BotReply("Rivers & Lakes of Nepal", nepalTopics[4].a, badge = "Nepal")
            Regex("""\b(food|foods|dish|dishes|eat|cuisine|dal bhat|momo|sel roti)\b""").containsMatchIn(q) ->
                BotReply("Traditional Food of Nepal", nepalTopics[5].a, badge = "Nepal")
            Regex("""\b(unesco|heritage)\b""").containsMatchIn(q) ->
                BotReply("UNESCO World Heritage Sites of Nepal", nepalTopics[6].a, badge = "Nepal")
            Regex("""\b(geography|belts|terai|pahad|himal|mountains in nepal|area of nepal)\b""").containsMatchIn(q) ->
                BotReply("Geography of Nepal", nepalTopics[7].a, badge = "Nepal")
            Regex("""\b(hero|heroes|bibhuti|luminaries)\b""").containsMatchIn(q) ->
                BotReply("National Heroes of Nepal", nepalTopics[8].a, badge = "Nepal")
            Regex("""\b(about nepal|tell me about nepal|say about nepal|speak about nepal|talk about nepal|nepal detail|nepal details|info on nepal|describe nepal|explain nepal|what is nepal|nepal in detail|nepal in details)\b""").containsMatchIn(q) || q == "nepal" ->
                BotReply(
                    title = "About Nepal — Full Overview",
                    body = detailedOverview,
                    detailBox = "Ask follow-ups by voice or text:\n• Provinces of Nepal • Flag of Nepal • Festivals of Nepal\n• Rivers & lakes of Nepal • Food of Nepal • UNESCO sites of Nepal\n• National anthem of Nepal • History of Nepal",
                    badge = "Nepal",
                )
            else -> null
        }
    }
}
