package nuvio.forkfeatures.livetv

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonPrimitive
import nuvio.forkfeatures.Fixtures
import nuvio.forkfeatures.bool
import nuvio.forkfeatures.int
import nuvio.forkfeatures.list
import nuvio.forkfeatures.long
import nuvio.forkfeatures.obj
import nuvio.forkfeatures.str

class GuideWindowFixtureTest {
    private val fixture = Fixtures.read("tivimate-guide", "guide-window.json")

    private fun programmes(case: kotlinx.serialization.json.JsonObject) =
        case.list("programmes").map { GuideProgramme(it.long("start"), it.long("end")) }

    @Test
    fun floorHalfHourOnTheLocalClock() {
        for (case in fixture.list("floorHalfHour")) {
            assertEquals(
                case.long("expected"),
                GuideWindow.floorHalfHour(case.long("epochMs"), case.int("utcOffsetMinutes")),
                "${case.str("tz")} ${case.long("epochMs")}",
            )
        }
    }

    @Test
    fun scrolling() {
        for (case in fixture.list("scrollForward")) {
            assertEquals(case.long("expected"), GuideWindow.scrollForward(case.long("windowStart"), case.long("focusTime")), case.toString())
        }
        for (case in fixture.list("scrollBack")) {
            assertEquals(
                case.long("expected"),
                GuideWindow.scrollBack(case.long("windowStart"), case.long("focusTime"), case.long("now"), case.int("utcOffsetMinutes")),
                case.toString(),
            )
        }
    }

    @Test
    fun rowsThatFit() {
        for (case in fixture.list("rowsThatFit")) {
            val room = GuideWindow.rowRoom(case.int("mainHeight"), case.int("heroHeight"))
            assertEquals(case.int("room"), room, case.toString())
            assertEquals(case.int("expected"), GuideWindow.rowsThatFit(room, GuideSize.of(case.str("size"))), case.toString())
        }
    }

    @Test
    fun channelColumn() {
        for (case in fixture.list("channelColumn")) {
            assertEquals(
                case.int("expected"),
                GuideWindow.channelColumnWidth(GuideSize.of(case.str("size")), case.bool("showNumbers"), case.bool("showLogos"), case.bool("showNames")),
                case.toString(),
            )
        }
    }

    @Test
    fun programmeBlocks() {
        for (case in fixture.list("layoutCells")) {
            val expected = case.list("expected").map {
                GuideCell(it.int("index"), it.int("left"), it.int("width"), it.bool("showTitle"), it.bool("past"))
            }
            assertEquals(
                expected,
                GuideWindow.layoutCells(programmes(case), case.long("windowStart"), case.int("areaWidth"), case.long("now")),
                "areaWidth ${case.int("areaWidth")}",
            )
        }
    }

    @Test
    fun focusedProgramme() {
        for (case in fixture.list("focusedProgrammeIndex")) {
            assertEquals(
                case.int("expected"),
                GuideWindow.focusedProgrammeIndex(programmes(case), case.long("time"), case.long("windowStart")),
                case.toString(),
            )
        }
    }

    @Test
    fun timeLeft() {
        for (case in fixture.list("timeLeft")) {
            val expected = case.obj("expected")
            assertEquals(TimeLeft(expected.int("hours"), expected.int("minutes")), GuideWindow.timeLeft(case.long("remainingMs")), case.toString())
        }
    }

    @Test
    fun sizesMatchTheTokens() {
        val sizes = Fixtures.readFeatureFile("tivimate-guide", "tokens.json").obj("size")
        for (size in GuideSize.entries) {
            val token = sizes.obj(size.key)
            fun px(key: String) = token.obj(key).getValue("value").jsonPrimitive.int
            assertEquals(px("rowHeight") + px("rowGap"), size.pitch, "${size.key} pitch")
            assertEquals(px("rowGap"), size.gap, "${size.key} gap")
            assertEquals(px("channelColumn"), size.column, "${size.key} column")
            assertEquals(px("numberWidth"), size.number, "${size.key} number")
            assertEquals(px("logoWidth") + px("logoGap"), size.logo, "${size.key} logo")
        }
        val window = Fixtures.readFeatureFile("tivimate-guide", "tokens.json").obj("timeline")
        assertEquals(GuideWindow.WINDOW_MINUTES, window.obj("windowMinutes").getValue("value").jsonPrimitive.int)
    }
}
