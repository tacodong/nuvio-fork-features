package nuvio.forkfeatures.language

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import nuvio.forkfeatures.Fixtures
import nuvio.forkfeatures.bool
import nuvio.forkfeatures.list
import nuvio.forkfeatures.obj
import nuvio.forkfeatures.str
import nuvio.forkfeatures.strOrNull
import nuvio.forkfeatures.strings

class OriginalLanguageFixtureTest {
    private val fixture = Fixtures.read("multi-language", "original-language.json")

    private fun JsonObject.languages(): List<String>? = getValue("languages").takeUnless { it is JsonNull }?.strings()

    @Test
    fun applies() {
        for (case in fixture.list("applies")) {
            val actual = OriginalLanguage.applies(case.languages(), case.strOrNull("originalLanguage"), case.str("locale"))
            assertEquals(case.bool("expected"), actual, case.toString())
        }
    }

    @Test
    fun episodeLocale() {
        for (case in fixture.list("episodeLocale")) {
            val actual = OriginalLanguage.episodeLocale(
                case.languages(), case.strOrNull("originalLanguage"), case.strOrNull("originCountry"), case.str("locale"),
            )
            assertEquals(case.strOrNull("expected"), actual, case.toString())
        }
    }

    @Test
    fun text() {
        for (case in fixture.list("text")) {
            val expected = case.getValue("expected").takeUnless { it is JsonNull }?.let {
                val text = case.obj("expected")
                OriginalText(text.strOrNull("title"), text.strOrNull("overview"))
            }
            val actual = OriginalLanguage.text(
                languages = case.languages(),
                originalLanguage = case.strOrNull("originalLanguage"),
                originalTitle = case.strOrNull("originalTitle"),
                originCountries = case.getValue("originCountries").strings(),
                productionCountries = case.getValue("productionCountries").strings(),
                translations = case.list("translations").map {
                    OriginalTranslation(it.strOrNull("language"), it.strOrNull("region"), it.strOrNull("title"), it.strOrNull("overview"))
                },
                locale = case.str("locale"),
            )
            assertEquals(expected, actual, case.str("note"))
        }
    }

    @Test
    fun logos() {
        for (case in fixture.list("logoLanguages")) {
            assertEquals(case.getValue("expected").strings(), OriginalLanguage.logoLanguages(case.str("originalLanguage")))
        }
        for (case in fixture.list("pickLogo")) {
            val logos = case.list("logos").map {
                OriginalLogo(it.strOrNull("path"), it.strOrNull("language"), it.strOrNull("region"), it.strOrNull("rating")?.toDouble())
            }
            val actual = OriginalLanguage.pickLogo(logos, case.str("originalLanguage"), case.str("locale"))
            assertEquals(case.strOrNull("expected"), actual, case.toString())
        }
    }

    @Test
    fun titleKeys() {
        for (case in fixture.list("titleKey")) {
            assertEquals(case.str("expected"), OriginalLanguage.titleKey(case.str("tmdbId"), case.bool("isSeries")))
        }
    }
}
