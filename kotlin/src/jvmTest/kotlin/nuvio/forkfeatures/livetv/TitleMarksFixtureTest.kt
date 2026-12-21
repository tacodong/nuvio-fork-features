package nuvio.forkfeatures.livetv

import kotlin.test.Test
import kotlin.test.assertEquals
import nuvio.forkfeatures.Fixtures
import nuvio.forkfeatures.bool
import nuvio.forkfeatures.label
import nuvio.forkfeatures.list
import nuvio.forkfeatures.obj
import nuvio.forkfeatures.str
import nuvio.forkfeatures.strings

class TitleMarksFixtureTest {
    private val fixture = Fixtures.read("tivimate-guide", "title-marks.json")

    @Test
    fun titleMarks() {
        for (case in fixture.list("titleMarks")) {
            val expected = case.obj("expected")
            assertEquals(
                TitleMarks(expected.str("title"), expected.bool("live"), expected.bool("isNew")),
                TitleMarksRules.titleMarks(case.str("input")),
                case.label(),
            )
        }
    }

    @Test
    fun smallWords() {
        for (case in fixture.list("smallWords")) {
            assertEquals(case.getValue("expected").strings(), TitleMarksRules.smallWords(case.str("input")), case.label())
        }
    }

    @Test
    fun withoutSmallMarks() {
        for (case in fixture.list("withoutSmallMarks")) {
            assertEquals(case.str("expected"), TitleMarksRules.withoutSmallMarks(case.str("input")), case.label())
        }
    }

    @Test
    fun smallAndPlainLettersPairUp() {
        assertEquals(TitleMarksRules.SMALL.length, TitleMarksRules.PLAIN.length)
    }
}
