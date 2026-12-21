package nuvio.forkfeatures.language

/**
 * Language codes as the player, subtitle and TMDB settings read them. Ported from the Desktop
 * fork's PlayerLanguagePreferences.kt (`AvailableLanguageOptions`, `LanguageCodeAliases`,
 * `LanguageNameAliases`, `normalizeLanguageCode`, `languageMatchesPreference`), which came from
 * Nuvio upstream. Cases: features/multi-language/fixtures/language-codes.json.
 */

/** A language a picker offers: its code and the master-strings key of its name. */
data class LanguageOption(val code: String, val labelKey: String)

object LanguageCodes {
    /** The player's language list, in picker order. Labels live in strings/values/strings.xml. */
    val available: List<LanguageOption> = listOf(
        LanguageOption("af", "lang_afrikaans"),
        LanguageOption("sq", "lang_albanian"),
        LanguageOption("am", "lang_amharic"),
        LanguageOption("ar", "lang_arabic"),
        LanguageOption("hy", "lang_armenian"),
        LanguageOption("az", "lang_azerbaijani"),
        LanguageOption("eu", "lang_basque"),
        LanguageOption("be", "lang_belarusian"),
        LanguageOption("bn", "lang_bengali"),
        LanguageOption("bs", "lang_bosnian"),
        LanguageOption("bg", "lang_bulgarian"),
        LanguageOption("my", "lang_burmese"),
        LanguageOption("ca", "lang_catalan"),
        LanguageOption("zh", "lang_chinese"),
        LanguageOption("zh-CN", "lang_chinese_simplified"),
        LanguageOption("zh-TW", "lang_chinese_traditional"),
        LanguageOption("hr", "lang_croatian"),
        LanguageOption("cs", "lang_czech"),
        LanguageOption("da", "lang_danish"),
        LanguageOption("nl", "lang_dutch"),
        LanguageOption("en", "lang_english"),
        LanguageOption("et", "lang_estonian"),
        LanguageOption("tl", "lang_filipino"),
        LanguageOption("fi", "lang_finnish"),
        LanguageOption("fr", "lang_french"),
        LanguageOption("gl", "lang_galician"),
        LanguageOption("ka", "lang_georgian"),
        LanguageOption("de", "lang_german"),
        LanguageOption("el", "lang_greek"),
        LanguageOption("gu", "lang_gujarati"),
        LanguageOption("he", "lang_hebrew"),
        LanguageOption("hi", "lang_hindi"),
        LanguageOption("hu", "lang_hungarian"),
        LanguageOption("is", "lang_icelandic"),
        LanguageOption("id", "lang_indonesian"),
        LanguageOption("ga", "lang_irish"),
        LanguageOption("it", "lang_italian"),
        LanguageOption("ja", "lang_japanese"),
        LanguageOption("kn", "lang_kannada"),
        LanguageOption("kk", "lang_kazakh"),
        LanguageOption("km", "lang_khmer"),
        LanguageOption("ko", "lang_korean"),
        LanguageOption("lo", "lang_lao"),
        LanguageOption("lv", "lang_latvian"),
        LanguageOption("lt", "lang_lithuanian"),
        LanguageOption("mk", "lang_macedonian"),
        LanguageOption("ms", "lang_malay"),
        LanguageOption("ml", "lang_malayalam"),
        LanguageOption("mt", "lang_maltese"),
        LanguageOption("mr", "lang_marathi"),
        LanguageOption("mn", "lang_mongolian"),
        LanguageOption("ne", "lang_nepali"),
        LanguageOption("no", "lang_norwegian"),
        LanguageOption("pa", "lang_punjabi"),
        LanguageOption("fa", "lang_persian"),
        LanguageOption("pl", "lang_polish"),
        LanguageOption("pt", "lang_portuguese_portugal"),
        LanguageOption("pt-BR", "lang_portuguese_brazil"),
        LanguageOption("ro", "lang_romanian"),
        LanguageOption("ru", "lang_russian"),
        LanguageOption("sr", "lang_serbian"),
        LanguageOption("si", "lang_sinhala"),
        LanguageOption("sk", "lang_slovak"),
        LanguageOption("sl", "lang_slovenian"),
        LanguageOption("es", "lang_spanish"),
        LanguageOption("es-419", "lang_spanish_latin_america"),
        LanguageOption("sw", "lang_swahili"),
        LanguageOption("sv", "lang_swedish"),
        LanguageOption("ta", "lang_tamil"),
        LanguageOption("te", "lang_telugu"),
        LanguageOption("th", "lang_thai"),
        LanguageOption("tr", "lang_turkish"),
        LanguageOption("uk", "lang_ukrainian"),
        LanguageOption("ur", "lang_urdu"),
        LanguageOption("uz", "lang_uzbek"),
        LanguageOption("vi", "lang_vietnamese"),
        LanguageOption("cy", "lang_welsh"),
        LanguageOption("zu", "lang_zulu"),
    )

    private val codeAliases: Map<String, String> = mapOf(
        "pt-pt" to "pt",
        "pt_br" to "pt-BR",
        "pt-br" to "pt-BR",
        "br" to "pt-BR",
        "pob" to "pt-BR",
        "eng" to "en",
        "spa" to "es",
        "es-419" to "es-419",
        "es_419" to "es-419",
        "es-la" to "es-419",
        "es-lat" to "es-419",
        "fra" to "fr",
        "fre" to "fr",
        "deu" to "de",
        "ger" to "de",
        "ita" to "it",
        "por" to "pt",
        "rus" to "ru",
        "jpn" to "ja",
        "kor" to "ko",
        "zho" to "zh",
        "chi" to "zh",
        "zht" to "zh-TW",
        "zhs" to "zh-CN",
        "chi-tw" to "zh-TW",
        "chi-cn" to "zh-CN",
        "zh-tw" to "zh-TW",
        "zh_tw" to "zh-TW",
        "zh-cn" to "zh-CN",
        "zh_cn" to "zh-CN",
        "ara" to "ar",
        "hin" to "hi",
        "nld" to "nl",
        "dut" to "nl",
        "pol" to "pl",
        "swe" to "sv",
        "nor" to "no",
        "dan" to "da",
        "fin" to "fi",
        "tur" to "tr",
        "ell" to "el",
        "gre" to "el",
        "heb" to "he",
        "tha" to "th",
        "vie" to "vi",
        "ind" to "id",
        "msa" to "ms",
        "may" to "ms",
        "ces" to "cs",
        "cze" to "cs",
        "hun" to "hu",
        "ron" to "ro",
        "rum" to "ro",
        "ukr" to "uk",
        "bul" to "bg",
        "hrv" to "hr",
        "srp" to "sr",
        "slk" to "sk",
        "slo" to "sk",
        "slv" to "sl",
        "cat" to "ca",
        "alb" to "sq",
        "sqi" to "sq",
        "bos" to "bs",
        "mac" to "mk",
        "mkd" to "mk",
        "lav" to "lv",
        "lit" to "lt",
        "est" to "et",
        "isl" to "is",
        "ice" to "is",
        "glg" to "gl",
        "baq" to "eu",
        "eus" to "eu",
        "wel" to "cy",
        "cym" to "cy",
        "gle" to "ga",
        "ben" to "bn",
        "tam" to "ta",
        "tel" to "te",
        "mal" to "ml",
        "kan" to "kn",
        "mar" to "mr",
        "pan" to "pa",
        "guj" to "gu",
        "urd" to "ur",
        "fas" to "fa",
        "per" to "fa",
        "amh" to "am",
        "swa" to "sw",
        "zul" to "zu",
        "afr" to "af",
        "mlt" to "mt",
        "bel" to "be",
        "geo" to "ka",
        "kat" to "ka",
        "arm" to "hy",
        "hye" to "hy",
        "aze" to "az",
        "kaz" to "kk",
        "uzb" to "uz",
        "mon" to "mn",
        "khm" to "km",
        "lao" to "lo",
        "mya" to "my",
        "bur" to "my",
        "sin" to "si",
        "nep" to "ne",
        "tgl" to "tl",
        "fil" to "tl",
    )

    private val nameAliases: Map<String, String> = mapOf(
        "afrikaans" to "af",
        "albanian" to "sq",
        "amharic" to "am",
        "arabic" to "ar",
        "armenian" to "hy",
        "azerbaijani" to "az",
        "basque" to "eu",
        "belarusian" to "be",
        "bengali" to "bn",
        "bosnian" to "bs",
        "bulgarian" to "bg",
        "burmese" to "my",
        "catalan" to "ca",
        "chinese" to "zh",
        "mandarin" to "zh",
        "croatian" to "hr",
        "czech" to "cs",
        "danish" to "da",
        "dutch" to "nl",
        "english" to "en",
        "estonian" to "et",
        "filipino" to "tl",
        "finnish" to "fi",
        "french" to "fr",
        "galician" to "gl",
        "georgian" to "ka",
        "german" to "de",
        "greek" to "el",
        "gujarati" to "gu",
        "hebrew" to "he",
        "hindi" to "hi",
        "hungarian" to "hu",
        "icelandic" to "is",
        "indonesian" to "id",
        "irish" to "ga",
        "italian" to "it",
        "japanese" to "ja",
        "kannada" to "kn",
        "kazakh" to "kk",
        "khmer" to "km",
        "korean" to "ko",
        "lao" to "lo",
        "latvian" to "lv",
        "lithuanian" to "lt",
        "macedonian" to "mk",
        "malay" to "ms",
        "malayalam" to "ml",
        "maltese" to "mt",
        "marathi" to "mr",
        "mongolian" to "mn",
        "nepali" to "ne",
        "norwegian" to "no",
        "persian" to "fa",
        "polish" to "pl",
        "punjabi" to "pa",
        "romanian" to "ro",
        "russian" to "ru",
        "serbian" to "sr",
        "sinhala" to "si",
        "slovak" to "sk",
        "slovenian" to "sl",
        "swahili" to "sw",
        "swedish" to "sv",
        "tamil" to "ta",
        "telugu" to "te",
        "thai" to "th",
        "turkish" to "tr",
        "ukrainian" to "uk",
        "urdu" to "ur",
        "uzbek" to "uz",
        "vietnamese" to "vi",
        "welsh" to "cy",
        "zulu" to "zu",
    )

    private val whitespaceRun = Regex("\\s+")

    // Longest names are tried first. The sort is stable, so names of equal length keep their
    // declaration order.
    private val nameAliasesLongestFirst = nameAliases.entries.sortedByDescending { it.key.length }

    // When several options normalize to the same code, the first one wins.
    private val labelKeyByNormalizedCode: Map<String, String> by lazy {
        buildMap {
            available.forEach { option ->
                val normalized = normalize(option.code) ?: return@forEach
                getOrPut(normalized) { option.labelKey }
            }
        }
    }

    /**
     * A language code, ISO 639-2 code or English language name (as track and subtitle metadata
     * give them) as a lower-case BCP 47 style code: "eng" -> "en", "Portuguese (Brazil)" ->
     * "pt-br", "es_419" -> "es-419". Null for null or blank.
     */
    fun normalize(language: String?): String? {
        val raw = language
            ?.trim()
            ?.replace('_', '-')
            ?.lowercase()
            ?.takeIf { it.isNotBlank() }
            ?: return null

        val tokenized = raw
            .replace('-', ' ')
            .replace('.', ' ')
            .replace('/', ' ')
            .replace(whitespaceRun, " ")
            .trim()

        fun containsAny(vararg values: String): Boolean =
            values.any { value -> tokenized.contains(value) }

        if (containsAny("portuguese", "portugues")) {
            return when {
                containsAny("brazil", "brasil", "brazilian", "brasileiro", "pt br", "ptbr", "pob", "(br)") ->
                    "pt-br"
                containsAny("portugal", "european", "europeu", "iberian", "pt pt", "ptpt") ->
                    "pt"
                else -> "pt"
            }
        }

        if (containsAny("spanish", "espanol", "castellano")) {
            return if (containsAny("latin", "latino", "latinoamerica", "latinoamericano", "lat am", "latam", "es 419", "es419", "(419)")) {
                "es-419"
            } else {
                "es"
            }
        }

        codeAliases[raw]?.let { return it.replace('_', '-').lowercase() }
        nameAliases[tokenized]?.let { return it }
        // Exact names already returned above, and each pattern below needs a space in tokenized.
        if (' ' in tokenized) {
            nameAliasesLongestFirst
                .firstOrNull { (name, _) ->
                    tokenized.startsWith("$name ") ||
                        tokenized.endsWith(" $name") ||
                        tokenized.contains(" $name ")
                }
                ?.let { return it.value }
        }

        val primary = raw.substringBefore('-')
        val primaryAlias = codeAliases[primary]?.replace('_', '-')?.lowercase()
        val suffix = raw.substringAfter('-', "")
        return if (suffix.isBlank()) {
            primaryAlias ?: primary
        } else if (primaryAlias != null && !primaryAlias.contains('-')) {
            "$primaryAlias-$suffix"
        } else {
            primaryAlias ?: "$primary-$suffix"
        }
    }

    /** True when a track in [trackLanguage] satisfies a preference for [targetLanguage] (same primary language). */
    fun matchesPreference(trackLanguage: String?, targetLanguage: String): Boolean {
        val normalizedTrack = normalize(trackLanguage) ?: return false
        val normalizedTarget = normalize(targetLanguage) ?: return false
        if (normalizedTrack == normalizedTarget) return true

        val trackPrimary = normalizedTrack.substringBefore('-')
        val targetPrimary = normalizedTarget.substringBefore('-')
        return trackPrimary == targetPrimary
    }

    /** The master-strings key naming [code], or null when the list has no such language. */
    fun labelKeyFor(code: String?): String? {
        val normalized = normalize(code) ?: return null
        return labelKeyByNormalizedCode[normalized]
    }
}
