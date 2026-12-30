package com.example.data

import com.example.data.SeedKnowledge.SeedItem
import com.example.engine.BotReply
import java.util.Locale

/**
 * Offline encyclopedia of major World Religions & Nepal traditions:
 * - Main sacred books / scriptures
 * - Core beliefs, founder/origin, festivals & practices
 * - Classic inspiring moral stories
 * Supports focused lookups: "holy book of islam", "story of buddhism", "hinduism", "all religions".
 */
object WorldReligionsPack {

    data class Religion(
        val name: String,
        val aliases: List<String>,
        val origin: String,
        val followers: String,
        val mainBook: String,
        val coreTeachings: String,
        val storyTitle: String,
        val story: String,
    )

    val religions: List<Religion> = listOf(
        Religion(
            name = "Hinduism (Sanatana Dharma)",
            aliases = listOf("hinduism", "hindu", "sanatana dharma"),
            origin = "Ancient South Asia (oldest major living religion; 4,000+ years)",
            followers = "~1.2 billion (Nepal, India, Bali, Mauritius, worldwide)",
            mainBook = "Vedas (Rig, Yajur, Sama, Atharva), Upanishads, Bhagavad Gita, Ramayana, Mahabharata & Puranas",
            coreTeachings = "• Dharma (righteous duty), Karma (action & consequence), Samsara (cycle of rebirth), Moksha (liberation).\n• Vasudhaiva Kutumbakam: 'The whole world is one family.'\n• Major Festivals: Dashain, Tihar/Diwali, Holi, Shivaratri, Janmashtami.",
            storyTitle = "Savitri and Satyavan",
            story = "Savitri married Prince Satyavan even knowing he was destined to die in one year. When Yama, the lord of death, took Satyavan's soul, Savitri calmly followed him with unwavering devotion and wise words. Impressed by her love, courage, and wisdom, Yama granted her wishes until her final wish restored Satyavan's life — teaching that true devotion, intelligence, and righteousness overcome even despair.",
        ),
        Religion(
            name = "Buddhism",
            aliases = listOf("buddhism", "buddhist"),
            origin = "Lumbini, Nepal / Ancient India (c. 5th–6th century BCE) — Siddhartha Gautama (Gautam Buddha)",
            followers = "~520 million (Nepal, Thailand, Japan, Sri Lanka, Myanmar, Tibet, Bhutan, China)",
            mainBook = "Tripitaka (Pali Canon: Vinaya, Sutta, Abhidhamma) & Dhammapada; Mahayana Sutras (Heart, Lotus)",
            coreTeachings = "• Four Noble Truths: life involves suffering; craving causes it; cessation is possible; the Eightfold Path leads there.\n• Noble Eightfold Path: right view, intention, speech, action, livelihood, effort, mindfulness, concentration.\n• Major Festivals: Buddha Jayanti (Vesak), Lhosar.",
            storyTitle = "Kisa Gotami and the Mustard Seed",
            story = "A grieving mother, Kisa Gotami, begged Buddha to revive her only child. Buddha kindly promised to help if she brought a handful of mustard seeds from any home that had never lost a loved one. Walking door to door, she discovered every family had known grief. Realizing sorrow is shared by all living beings, her clinging melted into deep compassion and peace.",
        ),
        Religion(
            name = "Christianity",
            aliases = listOf("christianity", "christian"),
            origin = "Judea / Galilee (1st century CE) — Teachings of Jesus Christ",
            followers = "~2.4 billion (world's largest religion)",
            mainBook = "The Holy Bible (Old Testament + New Testament, including the 4 Gospels)",
            coreTeachings = "• Love God and love your neighbor as yourself (Golden Rule).\n• Forgiveness, humility, mercy, faith, charity, and eternal hope.\n• Major Festivals: Christmas, Easter.",
            storyTitle = "The Good Samaritan",
            story = "A traveler was beaten and left by the road. Two respected passersby ignored him. Then a Samaritan — from a rival community — stopped, bandaged his wounds, took him to an inn, and paid for his care. Jesus told this parable to teach that your true 'neighbor' is anyone in need, regardless of background.",
        ),
        Religion(
            name = "Islam",
            aliases = listOf("islam", "muslim"),
            origin = "Mecca & Medina, Arabia (7th century CE) — Prophet Muhammad",
            followers = "~2.0 billion (2nd largest religion globally)",
            mainBook = "The Holy Quran (primary scripture) and Hadith (sayings & traditions of the Prophet)",
            coreTeachings = "• Five Pillars: Shahada (faith), Salah (5 daily prayers), Zakat (charity), Sawm (Ramadan fasting), Hajj (pilgrimage).\n• Tawhid (oneness of God), mercy, honesty, justice, and respect for parents & neighbors.\n• Major Festivals: Eid al-Fitr, Eid al-Adha.",
            storyTitle = "The Thirsty Dog",
            story = "A traveler saw a dog panting desperately beside a deep well in the scorching desert. Feeling deep mercy, he climbed down, filled his shoe with water, and climbed back up to let the dog drink. Prophet Muhammad taught that God forgave the man's sins simply because of that sincere act of kindness to a helpless creature.",
        ),
        Religion(
            name = "Sikhism",
            aliases = listOf("sikhism", "sikh"),
            origin = "Punjab, South Asia (15th century CE) — Founded by Guru Nanak Dev",
            followers = "~26–30 million worldwide",
            mainBook = "Guru Granth Sahib (honored as the eternal living Guru)",
            coreTeachings = "• Three Pillars: Kirat Karo (honest work), Naam Japo (remember God), Vand Chakko (share with others).\n• Equality of all people; free community kitchen (Langar) open to everyone.\n• Major Festivals: Gurpurab, Vaisakhi.",
            storyTitle = "Bhai Lalo's Honest Bread",
            story = "A wealthy merchant invited Guru Nanak to a grand feast, but Nanak chose to eat dry millet bread at the humble home of a carpenter named Bhai Lalo. When questioned, Nanak squeezed Lalo's bread and the merchant's rich food — symbolizing that bread earned through honest labor nourishes the soul, while wealth built on exploitation brings bitterness.",
        ),
        Religion(
            name = "Judaism",
            aliases = listOf("judaism", "jewish"),
            origin = "Ancient Levant (~4,000 years ago)",
            followers = "~15 million worldwide",
            mainBook = "The Tanakh (Hebrew Bible, led by the Torah — first 5 books) & the Talmud",
            coreTeachings = "• Ethical monotheism, justice, scholarship, family, Sabbath rest (Shabbat), and Tikkun Olam ('repairing the world').\n• Major Festivals: Passover, Yom Kippur, Hanukkah.",
            storyTitle = "King Solomon's Wisdom",
            story = "Two mothers claimed the same newborn baby. King Solomon calmly offered to cut the child in half to settle the dispute. The false claimant agreed, while the real mother instantly cried out, 'Give the baby to her — just let him live!' Solomon immediately returned the child to the true mother, showing real love chooses sacrifice over pride.",
        ),
        Religion(
            name = "Jainism",
            aliases = listOf("jainism", "jain"),
            origin = "Ancient India (revived by Lord Mahavira, 6th century BCE)",
            followers = "~4–5 million (mostly India & diaspora)",
            mainBook = "Jain Agamas & Tattvartha Sutra",
            coreTeachings = "• Five Great Vows: Ahimsa (nonviolence to all life), Satya (truth), Asteya (non-stealing), Brahmacharya (self-control), Aparigraha (non-attachment).\n• Anekantavada: truth has many sides — listen with humility.",
            storyTitle = "Mahavira and Chandakaushika",
            story = "A fierce cobra named Chandakaushika terrified villagers with its venom. Even when the snake bit Mahavira's foot, Mahavira stayed completely calm and radiated only compassion without anger. Shocked that anger met only peace, the snake let go of its rage — illustrating that nonviolence softens even the fiercest hostility.",
        ),
        Religion(
            name = "Kirat Religion (Mundhum — Nepal)",
            aliases = listOf("kirat", "mundhum", "kirati"),
            origin = "Eastern Himalayan hills of Nepal & Sikkim (ancient indigenous heritage)",
            followers = "~1 million+ (Rai, Limbu, Yakkha, Sunuwar communities in Nepal)",
            mainBook = "Mundhum (sacred oral & written scripture)",
            coreTeachings = "• Reverence for Tagera Ningwaphuma (Supreme Being), Yuma Sammang, ancestors, mountains, rivers, and living nature.\n• Major Festivals: Udhauli (winter harvest) & Ubhauli (spring planting), Chasok Tangnam, Sakela dance.",
            storyTitle = "Harmony of Nature and Ancestors",
            story = "In Mundhum tradition, humans are caretakers rather than owners of the hills, streams, and forests. Twice a year — Ubhauli in spring and Udhauli in autumn — communities dance Sakela mimicking birds, farming, and wind, giving humble thanks to earth and sky for life and harvest.",
        ),
        Religion(
            name = "Taoism (Daoism)",
            aliases = listOf("taoism", "daoism", "taoist"),
            origin = "Ancient China (c. 4th–6th century BCE) — Lao Tzu",
            followers = "Millions of practitioners across East Asia & worldwide",
            mainBook = "Tao Te Ching (Dao De Jing) by Lao Tzu & Zhuangzi",
            coreTeachings = "• Live in harmony with the Tao (the natural Way), Wu Wei (effortless, wise action), humility, and Yin-Yang balance.",
            storyTitle = "Maybe So (The Old Farmer's Horse)",
            story = "An old farmer's horse ran away; neighbors said, 'Bad luck!' He replied, 'Maybe.' It returned leading wild horses; neighbors cheered, 'Good luck!' He replied, 'Maybe.' His son broke a leg riding one — 'Bad luck!' 'Maybe.' Next week soldiers drafted healthy youths for war, skipping the injured son. Life's twists only reveal their meaning over time.",
        ),
        Religion(
            name = "Confucianism",
            aliases = listOf("confucianism", "confucian"),
            origin = "Ancient China (551–479 BCE) — Confucius (Kongzi)",
            followers = "Deeply shapes East Asian ethics, family & education",
            mainBook = "The Analects (Lunyu), Four Books & Five Classics",
            coreTeachings = "• Ren (benevolence/kindness), Li (respect/proper conduct), Filial Piety (honoring parents), lifelong learning, and ethical leadership.",
            storyTitle = "The Power of Gentle Words",
            story = "Confucius taught: 'Do not do to others what you do not want done to yourself.' When asked for one single word to guide a lifetime, he replied: 'Reciprocity' (Shu) — empathy for how our words and deeds feel to someone else.",
        ),
        Religion(
            name = "Shinto",
            aliases = listOf("shinto", "shintoism"),
            origin = "Ancient Japan",
            followers = "Widely practiced in Japan (~100M+ culturally)",
            mainBook = "Kojiki (Records of Ancient Matters) & Nihon Shoki",
            coreTeachings = "• Respect for Kami (spirits present in mountains, waterfalls, trees, and ancestors), purity, gratitude, and seasonal harmony.",
            storyTitle = "Amaterasu and the Sunlight",
            story = "When the sun goddess Amaterasu hid in a cave, the world turned dark. Instead of forcing her out, the gods gathered outside with joyful music, laughter, and a mirror. Curious, she peeked out, saw her own bright reflection, and light returned to the earth.",
        ),
        Religion(
            name = "Zoroastrianism",
            aliases = listOf("zoroastrianism", "parsi", "zoroastrian"),
            origin = "Ancient Persia / Iran (c. 1500–1000 BCE) — Prophet Zarathustra",
            followers = "~100k–200k (Iran, India/Parsis, worldwide)",
            mainBook = "The Avesta (containing the Gathas)",
            coreTeachings = "• Three Golden Principles: Humata (Good Thoughts), Hukhta (Good Words), Hvarshta (Good Deeds).\n• Sacred fire symbolizes purity and divine wisdom.",
            storyTitle = "Sugar in the Milk",
            story = "When Parsi refugees arrived in Gujarat, India, the local king sent a bowl brimming with milk to show there was no room. The Parsi priest gently stirred sugar into the milk without spilling a drop — promising they would blend into the land and make it sweeter.",
        ),
        Religion(
            name = "Bahá'í Faith",
            aliases = listOf("bahai", "bahá'í", "bahá'í faith"),
            origin = "Persia / Iran (19th century CE) — Bahá'u'lláh",
            followers = "~5–8 million worldwide",
            mainBook = "Kitáb-i-Aqdas (The Most Holy Book) & Hidden Words",
            coreTeachings = "• Oneness of God, oneness of religion, and oneness of all humanity.\n• Harmony of science and religion; equality of women and men; universal education.",
            storyTitle = "The Earth Is One Country",
            story = "Bahá'u'lláh taught: 'The earth is but one country, and mankind its citizens' — encouraging people of every faith and nation to work together in peace.",
        ),
    )

    fun allSeedItems(): List<SeedItem> = religions.map { r ->
        SeedItem(
            q = r.name.lowercase(Locale.US),
            a = "Origin: ${r.origin}\nMain Book: ${r.mainBook}\n\nTeachings:\n${r.coreTeachings}\n\nStory (${r.storyTitle}):\n${r.story}",
            category = "Religions",
            keywords = (r.aliases + r.mainBook.lowercase(Locale.US) + "religion holy book story faith").joinToString(" "),
        )
    }

    fun lookupDirect(rawNormalized: String): BotReply? {
        val q = rawNormalized.trim().lowercase(Locale.US)
            .replace(Regex("""[?.!]+$"""), "")

        if (Regex("""\b(essay|composition|paragraph)\b""").containsMatchIn(q)) return null

        // Broad overview: "all religions", "religions of the world", "holy books of all religions"
        if (Regex("""\b(all religions|world religions|religions of the world|religions in world|holy books|all religious books|main books of religions)\b""").containsMatchIn(q)) {
            val list = religions.joinToString("\n") { "• ${it.name.substringBefore(" (")} → ${it.mainBook.substringBefore(" (").substringBefore(" &")}" }
            return BotReply(
                title = "World Religions & Main Holy Books (${religions.size})",
                body = "Ask any religion directly (e.g., 'hinduism', 'buddhism', 'main book of islam', 'story of sikhism', or 'kirat mundhum'):",
                detailBox = list,
                badge = "Religions",
            )
        }

        val wantsBook = Regex("""\b(book|books|scripture|holy book|main book|sacred book|text|grantha)\b""").containsMatchIn(q)
        val wantsStory = Regex("""\b(story|stories|tale|parable|moral story)\b""").containsMatchIn(q)

        val matched = religions
            .flatMap { r -> r.aliases.map { it to r } }
            .sortedByDescending { it.first.length }
            .firstOrNull { (alias, _) -> Regex("""\b${Regex.escape(alias)}\b""").containsMatchIn(q) }
            ?.second
            ?: return null

        return when {
            wantsBook && !wantsStory -> BotReply(
                title = "Main Sacred Book of ${matched.name.substringBefore(" (")}",
                body = matched.mainBook,
                badge = "Holy Book",
            )
            wantsStory && !wantsBook -> BotReply(
                title = "Story: ${matched.storyTitle} (${matched.name.substringBefore(" (")})",
                body = matched.story,
                badge = "Story",
            )
            else -> BotReply(
                title = matched.name,
                body = "Main Book: ${matched.mainBook}\nFollowers: ${matched.followers} | Origin: ${matched.origin}",
                detailBox = "Core Teachings:\n${matched.coreTeachings}\n\nClassic Story — ${matched.storyTitle}:\n${matched.story}",
                badge = "Religion",
            )
        }
    }
}
