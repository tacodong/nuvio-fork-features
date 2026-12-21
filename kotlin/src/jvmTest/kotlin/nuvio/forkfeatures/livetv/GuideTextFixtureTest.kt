package nuvio.forkfeatures.livetv

import kotlin.test.Test
import kotlin.test.assertEquals
import nuvio.forkfeatures.Fixtures
import nuvio.forkfeatures.label
import nuvio.forkfeatures.list
import nuvio.forkfeatures.str

class GuideTextFixtureTest {
    @Test
    fun decodesOnlyRealBase64() {
        for (case in Fixtures.read("tivimate-guide", "base64-text.json").list("cases")) {
            assertEquals(case.str("expected"), GuideText.decodeBase64Text(case.str("input")), case.label())
        }
        assertEquals("", GuideText.decodeBase64Text(null))
    }
}
