package nuvio.forkfeatures.language

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import nuvio.forkfeatures.Fixtures
import nuvio.forkfeatures.bool
import nuvio.forkfeatures.label
import nuvio.forkfeatures.list
import nuvio.forkfeatures.obj
import nuvio.forkfeatures.str
import nuvio.forkfeatures.strOrNull
import nuvio.forkfeatures.strings

class LanguageFixtureTest {
    private val codes = Fixtures.read("multi-language", "language-codes.json")
    private val tmdb = Fixtures.read("multi-language", "tmdb-language.json")
    private val catalog = Fixtures.read("multi-language", "language-catalog.json")

    private fun options(cases: List<kotlinx.serialization.json.JsonObject>) =
        cases.map { LanguageOption(it.str("code"), it.str("labelKey")) }

    @Test
    fun catalogues() {
        assertEquals(options(catalog.list("player")), LanguageCodes.available)
        assertEquals(options(catalog.obj("tmdbMetadata").list("choices")), TmdbLanguage.metadataChoices)
        assertEquals(options(catalog.obj("tmdbOriginal").list("choices")), TmdbLanguage.originalChoices)
    }

    @Test
    fun everyCatalogueLabelIsAMasterString() {
        val master = java.io.File(System.getProperty("nuvio.featuresRoot"), "../strings/values/strings.xml").readText()
        val keys = (TmdbLanguage.metadataChoices + TmdbLanguage.originalChoices).map { it.labelKey } +
            listOf("settings_tmdb_language_picker_default", "settings_tmdb_language_picker_all")
        for (key in keys.distinct()) assertTrue("<string name=\"$key\"" in master, "$key missing from strings/values/strings.xml")
    }

    @Test
    fun normalize() {
        for (case in codes.list("normalize")) {
            assertEquals(case.strOrNull("expected"), LanguageCodes.normalize(case.strOrNull("input")), case.label())
        }
    }

    @Test
    fun matchesPreference() {
        for (case in codes.list("matchesPreference")) {
            assertEquals(case.bool("expected"), LanguageCodes.matchesPreference(case.strOrNull("track"), case.str("target")), case.toString())
        }
    }

    @Test
    fun labelKeys() {
        for (case in codes.list("labelKeyFor")) {
            assertEquals(case.strOrNull("expected"), LanguageCodes.labelKeyFor(case.strOrNull("input")), case.label())
        }
        LanguageCodes.available.forEach { assertEquals(it.labelKey, LanguageCodes.labelKeyFor(it.code), it.code) }
    }

    @Test
    fun tmdbRequestCodes() {
        for (case in tmdb.list("requestCode")) {
            assertEquals(case.str("expected"), TmdbLanguage.requestCode(case.strOrNull("input")), case.label())
        }
        for (case in tmdb.list("normalizeSetting")) {
            assertEquals(case.str("expected"), TmdbLanguage.normalizeSetting(case.strOrNull("input")), case.label())
        }
    }

    @Test
    fun originalLanguages() {
        for (case in tmdb.list("originalLanguageCodes")) {
            assertEquals(case.getValue("expected").strings(), TmdbLanguage.originalLanguageCodes(case.str("input")), case.label())
        }
    }

    @Test
    fun metadataChoices() {
        for (case in tmdb.list("metadataChoiceFor")) {
            val expected = case.obj("expected")
            assertEquals(
                LanguageChoice(expected.str("code"), expected.strOrNull("labelKey")),
                TmdbLanguage.choiceFor(TmdbLanguage.metadataChoices, case.str("input")),
                case.label(),
            )
        }
    }
}
