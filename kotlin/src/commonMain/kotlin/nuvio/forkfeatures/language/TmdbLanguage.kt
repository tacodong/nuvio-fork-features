package nuvio.forkfeatures.language

/** A picker entry for a stored code; [labelKey] is null for a code the catalogue lacks. */
data class LanguageChoice(val code: String, val labelKey: String?)

/**
 * TMDB metadata language and original-language settings, from the Desktop fork's TMDB language
 * pickers (PR #50, TmdbLanguageRow.desktop.kt), TmdbSettings.kt, TmdbSettingsRepository.kt and
 * TmdbMetadataService.kt; the Android TV fork's TmdbMetadataService.kt and
 * PlayerSettingsDataStore.kt (AVAILABLE_TMDB_LANGUAGES) hold the same rules.
 * Cases: features/multi-language/fixtures/tmdb-language.json.
 */
object TmdbLanguage {
    /** The regional English choices TMDB offers on top of the player's list (Android TV order). */
    val regionalExtras: List<LanguageOption> = listOf(
        LanguageOption("en-AU", "settings_tmdb_language_picker_english_australia"),
        LanguageOption("en-CA", "settings_tmdb_language_picker_english_canada"),
        LanguageOption("en-GB", "settings_tmdb_language_picker_english_uk"),
    )

    /** The "Language" picker: the player's list plus [regionalExtras]. Empty value = app language. */
    val metadataChoices: List<LanguageOption> = LanguageCodes.available + regionalExtras

    /**
     * The "Original languages" picker: two-letter codes only, Chinese labelled "Chinese and
     * Cantonese" (TMDB files Cantonese titles under zh). Empty value = all languages.
     */
    val originalChoices: List<LanguageOption> = LanguageCodes.available
        .filter { it.code.length == 2 }
        .map { if (it.code == "zh") it.copy(labelKey = "settings_tmdb_language_picker_chinese_cantonese") else it }

    /** The setting as stored: trimmed, "_" as "-", blank as "". */
    fun normalizeSetting(value: String?): String = value?.trim()?.replace('_', '-').orEmpty()

    /**
     * The `language=` parameter for TMDB requests: "en" when unset, region upper-cased
     * ("pt-br" -> "pt-BR"), and "es-419", which TMDB lacks, as "es-MX".
     */
    fun requestCode(language: String?): String {
        val raw = language?.trim()?.takeIf { it.isNotBlank() }?.replace('_', '-') ?: return "en"
        val parts = raw.split("-")
        val normalized = if (parts.size == 2) "${parts[0].lowercase()}-${parts[1].uppercase()}" else raw.lowercase()
        return when (normalized) {
            "es-419" -> "es-MX"
            else -> normalized
        }
    }

    /**
     * Original-language codes as stored: lower-case two-letter codes only, no repeats, sorted.
     * Regional and three-letter codes ("zh-TW", "yue") are dropped.
     */
    fun normalizeOriginalLanguages(languages: Iterable<String>): List<String> = languages
        .map { it.trim().lowercase() }
        .filter { it.length == 2 && it.all { char -> char in 'a'..'z' } }
        .distinct()
        .sorted()

    /** The original-language codes in a comma-separated setting. Blank means all languages. */
    fun originalLanguageCodes(value: String): List<String> = normalizeOriginalLanguages(value.split(','))

    /**
     * The picker entry for a stored [code]: the catalogue entry it names (any case, "_" or "-"),
     * or, for a code the catalogue lacks (typed on mobile or synced in), the code itself so it
     * is kept rather than dropped, with no label key (show the code as its own label).
     */
    fun choiceFor(choices: List<LanguageOption>, code: String): LanguageChoice {
        val normalized = normalizeSetting(code)
        val match = choices.firstOrNull { it.code.equals(normalized, ignoreCase = true) }
        return if (match != null) LanguageChoice(match.code, match.labelKey) else LanguageChoice(code, null)
    }
}
