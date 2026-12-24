package nuvio.forkfeatures.search

/**
 * The languages a profile picked for voice search, in the order picked, and the one the mic
 * listens for next. From Android TV's VoiceSearchLanguageDataStore.kt and
 * VoiceSearchLanguagePicker.kt (PR #7) and Desktop's copies (PR #58).
 * Cases: features/voice-search-languages/fixtures/voice-search-languages.json.
 */
@ConsistentCopyVisibility
data class VoiceSearchLanguages private constructor(val chosen: List<String>, val active: String) {
    /** The next picked language, wrapping round to the first. */
    fun cycle(): VoiceSearchLanguages =
        VoiceSearchLanguages(chosen, chosen[(chosen.indexOf(active) + 1) % chosen.size])

    companion object {
        /** Stands for "let the device decide". Not a language tag. */
        const val DEVICE_LANGUAGE: String = "device"

        /** The languages offered, as BCP 47 tags, in list order. */
        val options: List<String> = listOf(
            DEVICE_LANGUAGE,
            "en-US", "en-GB",
            "zh-CN", "zh-TW", "yue-HK",
            "es-ES", "es-MX", "fr-FR", "de-DE", "it-IT", "pt-BR", "pt-PT",
            "ja-JP", "ko-KR", "hi-IN", "bn-IN", "ta-IN", "vi-VN", "th-TH", "id-ID", "ms-MY", "fil-PH",
            "ar-SA", "he-IL", "tr-TR", "ru-RU", "uk-UA", "pl-PL", "cs-CZ", "sk-SK", "hu-HU", "ro-RO",
            "bg-BG", "el-GR", "hr-HR", "sr-RS", "bs-BA", "sl-SI", "sq-AL", "lt-LT",
            "nl-NL", "sv-SE", "da-DK", "nb-NO", "fi-FI",
        )

        /**
         * Tidies a saved or new pick: blanks and repeats dropped, nothing picked means
         * [DEVICE_LANGUAGE], and an active language that isn't picked becomes the first one.
         */
        fun normalize(chosen: List<String>, active: String? = null): VoiceSearchLanguages {
            val tags = chosen.map { it.trim() }.filter { it.isNotEmpty() }.distinct().ifEmpty { listOf(DEVICE_LANGUAGE) }
            return VoiceSearchLanguages(tags, active?.takeIf { it in tags } ?: tags.first())
        }
    }
}
