package nuvio.forkfeatures.language

/**
 * Locale-aware date patterns for the few date "skeletons" the apps show ("Mon, Dec 21",
 * "December 2026"), from the Desktop fork's DateSkeletonDisplay.desktop.kt ("Fix locale
 * formatting, recording text and desktop Tab focus"). The platform part (reading the locale's
 * long date pattern, formatting a date) stays in each app; the choice of pattern is here.
 * Cases: features/multi-language/fixtures/date-skeletons.json.
 */
object DateSkeleton {
    /** Which comes first in a locale's long date pattern. */
    data class FieldOrder(val monthFirst: Boolean, val yearFirst: Boolean)

    // Quoted literals, then year, month and day fields.
    private val fields = Regex("'[^']*'|[yYu]+|[ML]+|d+")

    /**
     * Field order from a locale's long date pattern, such as Java's
     * `DateTimeFormatterBuilder.getLocalizedDateTimePattern(FormatStyle.LONG, null, IsoChronology.INSTANCE, locale)`
     * ("MMMM d, y" in en-US, "d. MMMM y" in de, "y年M月d日" in ja).
     */
    fun fieldOrder(localizedLongPattern: String): FieldOrder {
        val order = fields.findAll(localizedLongPattern)
            .filterNot { it.value.startsWith("'") }
            .map { it.value.first() }
            .toList()
        val monthFirst = order.indexOfFirst { it == 'M' || it == 'L' } < order.indexOf('d')
        val yearFirst = order.firstOrNull() in listOf('y', 'Y', 'u')
        return FieldOrder(monthFirst, yearFirst)
    }

    /**
     * The pattern (java.time / ICU letters) for [skeleton] in a locale whose language is
     * [language] ("ja", "de") and whose long date pattern has [order]. Unknown skeletons are
     * returned as they are.
     */
    fun pattern(skeleton: String, language: String, order: FieldOrder): String = when (skeleton) {
        "EEEMMMd" -> if (order.monthFirst) "EEE, MMM d" else "EEE, d MMM"
        "EEEEMMMMd" -> if (order.monthFirst) "EEEE, MMMM d" else "EEEE, d MMMM"
        "MMMMy" -> when (language.lowercase()) {
            "ja", "zh" -> "y'年'M'月'"
            "ko" -> "y'년' M'월'"
            else -> if (order.yearFirst) "y LLLL" else "LLLL y"
        }
        "MMM" -> "LLL"
        else -> skeleton
    }
}
