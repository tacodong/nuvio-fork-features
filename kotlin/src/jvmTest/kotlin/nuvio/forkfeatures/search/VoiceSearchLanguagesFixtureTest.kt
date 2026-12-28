package nuvio.forkfeatures.search

import kotlin.test.Test
import kotlin.test.assertEquals
import nuvio.forkfeatures.Fixtures
import nuvio.forkfeatures.list
import nuvio.forkfeatures.obj
import nuvio.forkfeatures.str
import nuvio.forkfeatures.strOrNull
import nuvio.forkfeatures.strings

class VoiceSearchLanguagesFixtureTest {
    private val fixture = Fixtures.read("voice-search-languages", "voice-search-languages.json")

    @Test
    fun options() {
        assertEquals(fixture.getValue("options").strings(), VoiceSearchLanguages.options)
    }

    @Test
    fun codes() {
        for (case in fixture.list("codes")) {
            val chosen = case.getValue("chosen").strings()
            val expected = case.obj("expected")
            assertEquals(chosen.filter { it != VoiceSearchLanguages.DEVICE_LANGUAGE }, expected.keys.toList(), case.toString())
            for (tag in expected.keys) {
                assertEquals(expected.str(tag), VoiceSearchLanguages.code(tag, chosen), case.toString())
            }
        }
    }

    @Test
    fun normalizeAndCycle() {
        for (case in fixture.list("normalize")) {
            val actual = VoiceSearchLanguages.normalize(case.getValue("chosen").strings(), case.strOrNull("active"))
            val expected = case.obj("expected")
            assertEquals(expected.getValue("chosen").strings(), actual.chosen, case.toString())
            assertEquals(expected.str("active"), actual.active, case.toString())
            assertEquals(case.str("nextActive"), actual.cycle().active, case.toString())
        }
    }
}
