package nuvio.forkfeatures.livetv

import kotlin.math.floor
import kotlin.math.max

/**
 * The TiviMate-style guide's geometry and timeline, from the Smart TV app
 * (js/ui/screens/livetv/liveTvScreen.js, css/livetv.css on codex/live-tv-phase1).
 *
 * Sizes are pixels on the 1920 x 1080 guide canvas (features/tivimate-guide/tokens.json).
 * Each fork scales them to its own units: see features/tivimate-guide/spec.md, "Units".
 * Times are epoch milliseconds. Cases: features/tivimate-guide/fixtures/guide-window.json.
 */
enum class GuideSize(
    val key: String,
    /** Row height plus the gap under it. */
    val pitch: Int,
    /** Gap between rows. */
    val gap: Int,
    /** Channel column width with names shown. */
    val column: Int,
    /** Channel number width. */
    val number: Int,
    /** Logo width plus its right margin. */
    val logo: Int,
) {
    COMPACT("compact", pitch = 66, gap = 6, column = 400, number = 64, logo = 100),
    STANDARD("standard", pitch = 78, gap = 6, column = 440, number = 72, logo = 116),
    LARGE("large", pitch = 96, gap = 8, column = 520, number = 84, logo = 136);

    companion object {
        /** The size for a stored key; unknown keys fall back to [STANDARD]. */
        fun of(key: String?): GuideSize = entries.firstOrNull { it.key == key } ?: STANDARD
    }
}

/** One programme on a channel's row. */
data class GuideProgramme(val start: Long, val end: Long)

/** Where a programme block sits in the programme area, in canvas pixels. */
data class GuideCell(
    /** Index into the channel's programme list. */
    val index: Int,
    val left: Int,
    val width: Int,
    /** Narrow blocks stay blank rather than showing one letter and "…". */
    val showTitle: Boolean,
    /** Over before now: drawn dimmer. */
    val past: Boolean,
)

/** Time left on a programme, as Android's minutesLeftLabel splits it ("42m", "1h 5m", "2h"). */
data class TimeLeft(val hours: Int, val minutes: Int)

object GuideWindow {
    const val MINUTE_MS: Long = 60_000L
    const val HALF_HOUR_MS: Long = 30 * MINUTE_MS

    /** The timeline always shows two hours (Android WINDOW_MS). */
    const val WINDOW_MINUTES: Int = 120
    const val WINDOW_MS: Long = WINDOW_MINUTES * MINUTE_MS

    /** Whole rows assumed on screen before the page is measured. */
    const val DEFAULT_ROWS: Int = 9
    const val MIN_ROWS: Int = 3

    /** Above the rows: top padding, the gap under the header card, the time ruler with its margin. */
    const val GUIDE_TOP: Int = 28
    const val BODY_GAP: Int = 16
    const val RULER_HEIGHT: Int = 60

    /** Each block is inset this much on both sides, leaving a thin gap between blocks. */
    const val CELL_INSET: Int = 3
    const val MIN_CELL_WIDTH: Int = 4
    const val MIN_TITLE_WIDTH: Int = 80

    /** Extra room after the number and logo when channel names are hidden. */
    const val NAMELESS_COLUMN_PADDING: Int = 16

    /** Programme area width assumed before it is measured. */
    const val DEFAULT_AREA_WIDTH: Int = 1200

    /**
     * [epochMs] floored to the half hour on the local clock: the guide's ruler shows :00 and :30
     * local time, so zones such as UTC+5:45 floor differently from plain epoch arithmetic.
     */
    fun floorHalfHour(epochMs: Long, utcOffsetMinutes: Int): Long {
        val offset = utcOffsetMinutes * MINUTE_MS
        val local = epochMs + offset
        return local - local.mod(HALF_HOUR_MS) - offset
    }

    /**
     * The window start after the highlight moves right to [focusTime]: half an hour at a time
     * whenever the highlight gets within a quarter hour of the window's end (Android).
     */
    fun scrollForward(windowStart: Long, focusTime: Long): Long {
        var start = windowStart
        while (focusTime >= start + WINDOW_MS - HALF_HOUR_MS / 2) start += HALF_HOUR_MS
        return start
    }

    /**
     * The window start after the highlight moves left to [focusTime]: back half an hour at a
     * time while the highlight is before the window, never before the current half hour.
     */
    fun scrollBack(windowStart: Long, focusTime: Long, now: Long, utcOffsetMinutes: Int): Long {
        val floor = floorHalfHour(now, utcOffsetMinutes)
        var start = windowStart
        while (start > floor && focusTime < start) start -= HALF_HOUR_MS
        return start
    }

    /** Height left for channel rows under the header card. */
    fun rowRoom(mainHeight: Int, heroHeight: Int): Int =
        mainHeight - GUIDE_TOP - heroHeight - BODY_GAP - RULER_HEIGHT

    /** As many whole rows as fit in [room], and never fewer than [MIN_ROWS]. */
    fun rowsThatFit(room: Int, size: GuideSize): Int =
        max(MIN_ROWS, floorDiv(room + size.gap, size.pitch))

    /** The channel column: the full width with names, else just the number and logo shown. */
    fun channelColumnWidth(size: GuideSize, showNumbers: Boolean, showLogos: Boolean, showNames: Boolean): Int {
        if (showNames) return size.column
        val width = (if (showNumbers) size.number else 0) + (if (showLogos) size.logo else 0)
        return if (width > 0) width + NAMELESS_COLUMN_PADDING else 0
    }

    fun pxPerMinute(areaWidth: Int): Double = areaWidth.toDouble() / WINDOW_MINUTES

    /** Blocks for one channel's programmes in the window starting at [windowStart]. */
    fun layoutCells(programmes: List<GuideProgramme>, windowStart: Long, areaWidth: Int, now: Long): List<GuideCell> {
        val to = windowStart + WINDOW_MS
        val ppm = pxPerMinute(areaWidth)
        fun xOf(time: Long): Double =
            (((time - windowStart).toDouble() / MINUTE_MS) * ppm).coerceIn(0.0, areaWidth.toDouble())
        val cells = ArrayList<GuideCell>()
        programmes.forEachIndexed { index, programme ->
            if (programme.end <= windowStart || programme.start >= to) return@forEachIndexed
            val left = xOf(programme.start)
            val width = jsRound(xOf(programme.end) - left - CELL_INSET * 2)
            if (width < MIN_CELL_WIDTH) return@forEachIndexed
            cells += GuideCell(
                index = index,
                left = jsRound(left + CELL_INSET),
                width = width,
                showTitle = width > MIN_TITLE_WIDTH,
                past = programme.end <= now,
            )
        }
        return cells
    }

    /**
     * The programme the highlight sits on at [time]: the one on air then, else the first that
     * starts later inside the window, else -1.
     */
    fun focusedProgrammeIndex(programmes: List<GuideProgramme>, time: Long, windowStart: Long): Int {
        programmes.forEachIndexed { index, p -> if (p.start <= time && p.end > time) return index }
        programmes.forEachIndexed { index, p ->
            if (p.start > time && p.start < windowStart + WINDOW_MS) return index
        }
        return -1
    }

    /** Time left, rounded to the minute and never under one minute. */
    fun timeLeft(remainingMs: Long): TimeLeft {
        val minutes = max(1, jsRound(remainingMs.toDouble() / MINUTE_MS))
        return if (minutes < 60) TimeLeft(0, minutes) else TimeLeft(minutes / 60, minutes % 60)
    }

    // JavaScript's Math.round (half up), which kotlin.math.round (half even) is not.
    private fun jsRound(value: Double): Int = floor(value + 0.5).toInt()

    private fun floorDiv(a: Int, b: Int): Int = floor(a.toDouble() / b).toInt()
}
