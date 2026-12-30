package com.example.engine

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

data class NepaliDateSnapshot(
    val bsYear: Int,
    val bsMonthNp: String,
    val bsMonthEn: String,
    val approxDay: Int,
    val dayNameNp: String,
    val dayNameEn: String,
    val nptTime: String,
    val nptDate: String,
    val localTime: String,
    val localDate: String,
    val enMonth: String,
    val enDay: String,
    val enYear: Int,
)

object DateTimeEngine {
    private val nepaliDigits = arrayOf("०", "१", "२", "३", "४", "५", "६", "७", "८", "९")
    private val nepaliMonthsNp = arrayOf(
        "बैशाख", "जेठ", "असार", "श्रावण", "भाद्र", "आश्विन",
        "कार्तिक", "मंसिर", "पौष", "माघ", "फाल्गुन", "चैत्र",
    )
    private val nepaliMonthsEn = arrayOf(
        "Baisakh", "Jestha", "Ashadh", "Shrawan", "Bhadra", "Ashwin",
        "Kartik", "Mangsir", "Poush", "Magh", "Falgun", "Chaitra",
    )
    private val daysEn = arrayOf(
        "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday",
    )
    private val daysNp = arrayOf(
        "आइतबार", "सोमबार", "मंगलबार", "बुधबार", "बिहिबार", "शुक्रबार", "शनिबार",
    )

    private val nepalTz: TimeZone = TimeZone.getTimeZone("Asia/Kathmandu")

    fun toNepaliDigits(value: Any): String {
        val str = value.toString()
        val sb = StringBuilder(str.length)
        for (ch in str) {
            if (ch in '0'..'9') {
                sb.append(nepaliDigits[ch - '0'])
            } else {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun snapshot(date: Date = Date()): NepaliDateSnapshot {
        val ktCal = Calendar.getInstance(nepalTz).apply { time = date }
        val y = ktCal.get(Calendar.YEAR)
        val m = ktCal.get(Calendar.MONTH) + 1
        val d = ktCal.get(Calendar.DAY_OF_MONTH)
        val dayIdx = (ktCal.get(Calendar.DAY_OF_WEEK) - 1).coerceIn(0, 6)

        val bsYear = if (m > 4 || (m == 4 && d >= 14)) y + 57 else y + 56
        val bsMonthIdx = (m + 8) % 12
        val approxDay = ((d + 16) % 30) + 1

        val timeFmt = SimpleDateFormat("hh:mm:ss a", Locale.US)
        val dateFmt = SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.US)
        val monthFmt = SimpleDateFormat("MMMM", Locale.US)
        val dayFmt = SimpleDateFormat("EEEE", Locale.US)

        val localTime = timeFmt.format(date)
        val localDate = dateFmt.format(date)
        val enMonth = monthFmt.format(date)
        val enDay = dayFmt.format(date)
        val enYear = Calendar.getInstance().apply { time = date }.get(Calendar.YEAR)

        val nptTimeFmt = SimpleDateFormat("hh:mm:ss a", Locale.US).apply { timeZone = nepalTz }
        val nptDateFmt = SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.US).apply { timeZone = nepalTz }

        return NepaliDateSnapshot(
            bsYear = bsYear,
            bsMonthNp = nepaliMonthsNp[bsMonthIdx],
            bsMonthEn = nepaliMonthsEn[bsMonthIdx],
            approxDay = approxDay,
            dayNameNp = daysNp[dayIdx],
            dayNameEn = daysEn[dayIdx],
            nptTime = nptTimeFmt.format(date),
            nptDate = nptDateFmt.format(date),
            localTime = localTime,
            localDate = localDate,
            enMonth = enMonth,
            enDay = enDay,
            enYear = enYear,
        )
    }

    fun isDateTimeQuery(q: String): Boolean {
        return Regex(
            """\b(time|date|today|day|weekday|month|year|clock|nepali date|bs|bikram|sambat|mahina|bar|baar|saal|sal|baje)\b|मिति|समय|बार|महिना|साल|वर्ष|बजे""",
        ).containsMatchIn(q)
    }

    fun reply(q: String): BotReply {
        val s = snapshot()
        val wantsNepali = Regex("""nepali|नेपाली|\bbs\b|bikram|sambat|मिति|समय|बार|महिना|साल|वर्ष|mahina|baar|saal|baje""").containsMatchIn(q)
        val isMonth = Regex("""\b(month|mahina)\b|महिना""").containsMatchIn(q)
        val isDay = Regex("""\b(day|weekday|bar|baar)\b|बार""").containsMatchIn(q) &&
            !Regex("""\b(today'?s date|full date)\b""").containsMatchIn(q)
        val isYear = Regex("""\b(year|saal|sal)\b|साल|वर्ष""").containsMatchIn(q)
        val isTime = Regex("""\b(time|clock|baje)\b|समय|बजे""").containsMatchIn(q)

        return when {
            isMonth -> {
                if (wantsNepali) {
                    BotReply(
                        title = "महिना (अनुमानित वि.सं.)",
                        body = "${s.bsMonthNp} (${s.bsMonthEn})",
                        detailBox = "English month: ${s.enMonth}\nBS Year (approx.): ${toNepaliDigits(s.bsYear)} (${s.bsYear})",
                        badge = "Calendar",
                    )
                } else {
                    BotReply(
                        title = "Current Month",
                        body = s.enMonth,
                        detailBox = "Nepali (approx. BS): ${s.bsMonthEn} (${s.bsMonthNp})",
                        badge = "Calendar",
                    )
                }
            }
            isDay -> {
                if (wantsNepali) {
                    BotReply(
                        title = "आजको बार",
                        body = "${s.dayNameNp} (${s.dayNameEn})",
                        badge = "Calendar",
                    )
                } else {
                    BotReply(
                        title = "Today is ${s.enDay}",
                        body = "Nepal (NPT): ${s.dayNameEn} (${s.dayNameNp})",
                        badge = "Calendar",
                    )
                }
            }
            isYear -> {
                if (wantsNepali) {
                    BotReply(
                        title = "साल / वर्ष (अनुमानित वि.सं.)",
                        body = "${toNepaliDigits(s.bsYear)} (${s.bsYear})",
                        detailBox = "English year: ${s.enYear}",
                        badge = "Calendar",
                    )
                } else {
                    BotReply(
                        title = "Current Year",
                        body = s.enYear.toString(),
                        detailBox = "Nepali (approx. BS): ${s.bsYear} (${toNepaliDigits(s.bsYear)})",
                        badge = "Calendar",
                    )
                }
            }
            isTime -> {
                if (wantsNepali) {
                    BotReply(
                        title = "अहिलेको समय (काठमाडौँ)",
                        body = toNepaliDigits(s.nptTime),
                        detailBox = "NPT: ${s.nptTime}\nLocal: ${s.localTime}",
                        badge = "Clock",
                    )
                } else {
                    BotReply(
                        title = "Current Time",
                        body = "Local: ${s.localTime}\nNepal (NPT): ${s.nptTime}",
                        badge = "Clock",
                    )
                }
            }
            wantsNepali -> {
                BotReply(
                    title = "नेपाली मिति र समय (अनुमानित वि.सं.)",
                    body = "${toNepaliDigits(s.bsYear)} ${s.bsMonthNp} ${toNepaliDigits(s.approxDay)} • ${s.dayNameNp}",
                    detailBox = "समय (काठमाडौँ): ${toNepaliDigits(s.nptTime)} (${s.nptTime})\nGregorian (NPT): ${s.nptDate}",
                    badge = "BS Calendar",
                )
            }
            else -> {
                BotReply(
                    title = "Date & Time",
                    body = "Local: ${s.localDate} — ${s.localTime}",
                    detailBox = "Nepal (NPT): ${s.nptDate} — ${s.nptTime}\nApprox. BS: ${s.bsYear} ${s.bsMonthEn} (${s.bsMonthNp}) ${s.approxDay} — ${s.dayNameNp}",
                    badge = "Calendar",
                )
            }
        }
    }
}
