package nuvio.forkfeatures.livetv

/**
 * LIVE / NEW marks in programme titles: "LIVE: …", "NEW: …", "(NEW)", and the small raised
 * letters some providers add ("Squawk Box ᴸᶦᵛᵉ"). Ported from Brian's Android app
 * (LiveTvComponents.kt `titleMarks`, LiveTvSearch.kt `smallWords`) by way of the Smart TV app
 * (js/livetv/data/titleMarks.js). Shared behaviour: features/tivimate-guide/spec.md, cases:
 * features/tivimate-guide/fixtures/title-marks.json.
 *
 * Pure and uncached: callers that draw the same titles over and over keep their own memo.
 */
data class TitleMarks(val title: String, val live: Boolean, val isNew: Boolean)

object TitleMarksRules {
    /** Superscript and small-capital letters, and the plain letter each one is (same index). */
    const val SMALL: String = "ᴬᴮᴰᴱᴳᴴᴵᴶᴷᴸᴹᴺᴼᴾᴿᵀᵁⱽᵂᵃᵇᶜᵈᵉᶠᵍʰⁱʲᵏˡᵐⁿᵒᵖʳˢᵗᵘᵛʷˣʸᶻᶦᶫᶰᶸᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘʀꜱᴛᴜᴠᴡʏᴢ⁰¹²³⁴⁵⁶⁷⁸⁹⁺"
    const val PLAIN: String = "abdeghijklmnoprtuvwabcdefghijklmnoprstuvwxyzilnuabcdefghijklmnoprstuvwyz0123456789+"

    // JavaScript's \s, spelled out: on the JVM \s is ASCII only, and providers do send
    // no-break and other Unicode spaces.
    internal const val WS = "[\\t\\n\\u000B\\f\\r \\u00A0\\u1680\\u2000-\\u200A\\u2028\\u2029\\u202F\\u205F\\u3000\\uFEFF]"

    private val smallRun = Regex("[$SMALL]+(?:$WS*[$SMALL]+)*")
    private val wsRun = Regex("$WS+")
    private val liveMark = Regex("^$WS*live$WS*[:\\-–|]$WS*", RegexOption.IGNORE_CASE)
    private val newMark = Regex(
        "^$WS*new$WS*[:\\-–|]$WS*|$WS*[(\\[]$WS*new$WS*[)\\]]$WS*",
        RegexOption.IGNORE_CASE,
    )

    private fun hasSmall(text: String): Boolean = text.any { SMALL.indexOf(it) >= 0 }

    private fun plainOf(run: String): String = buildString {
        run.forEach { ch -> val at = SMALL.indexOf(ch); if (at >= 0) append(PLAIN[at]) }
    }

    private fun tidy(text: String): String = text.replace(wsRun, " ").trim()

    /** The small raised words in a title, as plain words ("ᴸᴵⱽᴱ" -> "live"). */
    fun smallWords(raw: String): List<String> =
        if (!hasSmall(raw)) emptyList() else smallRun.findAll(raw).map { plainOf(it.value) }.toList()

    /** The title without any small raised letters. */
    fun withoutSmallMarks(raw: String): String =
        if (!hasSmall(raw)) raw else tidy(raw.replace(smallRun, " "))

    /** The title without the LIVE / NEW marks, plus what they said. */
    fun titleMarks(raw: String): TitleMarks {
        var text = raw
        val small = smallWords(text)
        val smallLive = "live" in small
        val smallNew = "new" in small
        if (smallLive || smallNew) {
            text = tidy(text.replace(smallRun) { run ->
                val word = plainOf(run.value)
                if (word == "live" || word == "new") " " else run.value
            })
        }
        val live = liveMark.containsMatchIn(text) || smallLive
        if (live) text = text.replaceFirst(liveMark, "")
        val isNew = newMark.containsMatchIn(text) || smallNew
        if (isNew) text = tidy(text.replace(newMark, " "))
        return TitleMarks(text.ifEmpty { raw }, live, isNew)
    }
}
