package nuvio.forkfeatures.language

/** One TMDB translation: [title] is the movie's title or the show's name. */
data class OriginalTranslation(
    val language: String?,
    val region: String?,
    val title: String?,
    val overview: String?,
)

/** What to show instead of the display-language text; null parts keep the display-language text. */
data class OriginalText(val title: String?, val overview: String?)

/** One TMDB logo. */
data class OriginalLogo(val path: String?, val language: String?, val region: String?, val rating: Double?)

/**
 * Titles, descriptions, episode text and logos in a title's original language, from Android TV's
 * OriginalLanguageMetadata.kt (branch feat/tmdb-original-language), which Desktop has a copy of.
 *
 * `languages` is the "Original languages" setting after [TmdbLanguage.normalizeOriginalLanguages]:
 * empty means every language, null means the option doesn't apply (off, or this title switched back).
 * `locale` is the metadata language after [TmdbLanguage.requestCode].
 * Cases: features/multi-language/fixtures/original-language.json.
 */
object OriginalLanguage {
    private fun String.isChinese() = this == "zh" || this == "cn"

    /** Whether a title in [originalLanguage] should show in it. Chinese always can, to pick the script. */
    fun applies(languages: List<String>?, originalLanguage: String?, locale: String): Boolean {
        if (languages == null || originalLanguage.isNullOrBlank()) return false
        val original = originalLanguage.lowercase()
        val base = original.substringBefore('-')
        val allowedCode = if (base.isChinese()) "zh" else base
        return (languages.isEmpty() || allowedCode in languages) &&
            (original.isChinese() || original != locale.substringBefore('-').lowercase())
    }

    private fun chineseRegions(original: String, locale: String): List<String> {
        val mainlandFirst = listOf("CN", "SG", "TW", "HK")
        val hongKongFirst = listOf("HK", "TW", "CN")
        if (locale.substringBefore('-').lowercase().isChinese()) {
            when (locale.substringAfter('-', "").uppercase()) {
                "TW" -> return listOf("TW", "HK", "CN", "SG")
                "HK" -> return hongKongFirst
                "CN", "SG" -> return mainlandFirst
            }
        }
        return if (original == "cn") hongKongFirst else mainlandFirst
    }

    /** The `language=` for the extra season request, or null when episodes stay as they are. */
    fun episodeLocale(
        languages: List<String>?,
        originalLanguage: String?,
        originCountry: String?,
        locale: String,
    ): String? {
        val original = originalLanguage?.lowercase() ?: return null
        if (!applies(languages, original, locale)) return null
        if (original.isChinese()) return "zh-${chineseRegions(original, locale).first()}"
        return originCountry?.takeIf { it.isNotBlank() }?.let { "$original-${it.uppercase()}" } ?: original
    }

    /** The title and description to show, or null when the option doesn't apply to this title. */
    fun text(
        languages: List<String>?,
        originalLanguage: String?,
        originalTitle: String?,
        originCountries: List<String>,
        productionCountries: List<String>,
        translations: List<OriginalTranslation>,
        locale: String,
    ): OriginalText? {
        val original = originalLanguage?.lowercase() ?: return null
        if (!applies(languages, original, locale)) return null
        val translation = if (original.isChinese()) {
            val alternate = if (original == "zh") "cn" else "zh"
            chineseRegions(original, locale).firstNotNullOfOrNull { region ->
                translations.firstOrNull { it.language == original && it.region == region }
                    ?: translations.firstOrNull { it.language == alternate && it.region == region }
            }
        } else {
            val country = originCountries.firstOrNull()?.takeIf { it.isNotEmpty() }
                ?: productionCountries.firstOrNull()
            translations.firstOrNull { it.language == original && it.region == country }
                ?: translations.firstOrNull { it.language == original }
        }
        return OriginalText(
            title = translation?.title?.takeIf { it.isNotBlank() } ?: originalTitle?.takeIf { it.isNotBlank() },
            overview = translation?.overview?.takeIf { it.isNotBlank() },
        )
    }

    /** The logo languages to ask TMDB for as well as the display language's. */
    fun logoLanguages(originalLanguage: String): List<String> {
        val original = originalLanguage.lowercase()
        return if (original.isChinese()) listOf("zh", "cn") else listOf(original)
    }

    /** The best original-language logo: Chinese by region first, then by rating; the first one wins a tie. */
    fun pickLogo(logos: List<OriginalLogo>, originalLanguage: String, locale: String): String? {
        val original = originalLanguage.lowercase()
        val languages = logoLanguages(original)
        val regions = if (original.isChinese()) chineseRegions(original, locale) else emptyList()
        return logos
            .filter { it.language in languages && !it.path.isNullOrBlank() }
            .minWithOrNull(
                compareBy<OriginalLogo> { logo -> regions.indexOf(logo.region).takeIf { it >= 0 } ?: regions.size }
                    .thenByDescending { it.rating ?: 0.0 },
            )
            ?.path
    }

    /** The key a title is remembered under when it's switched back to the display language. */
    fun titleKey(tmdbId: String, isSeries: Boolean): String = "${if (isSeries) "tv" else "movie"}:$tmdbId"
}
