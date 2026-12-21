package nuvio.forkfeatures.livetv

/**
 * Guide text from Xtream providers' short EPG (`get_short_epg`, `get_simple_data_table`).
 * Most providers base64-encode titles and descriptions; some send plain text. Plain words such
 * as "Business" or "Deadline" are also valid base64, so a lenient decoder turns them into
 * rubbish. Ported from the Smart TV app's `decodeBase64Text` (js/livetv/data/xtreamClient.js).
 * Cases: features/tivimate-guide/fixtures/base64-text.json.
 */
object GuideText {
    private val base64Text = Regex("^[A-Za-z0-9+/]+={0,2}$")
    private val unreadable = Regex("[\\u0000-\\u0008\\u000B\\u000C\\u000E-\\u001F\\u007F-\\u009F\\uFFFD]")
    private const val ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    /**
     * The decoded text when [value] really is base64 of readable UTF-8 text; otherwise [value]
     * itself, trimmed. Null and blank give "".
     */
    fun decodeBase64Text(value: String?): String {
        val text = value?.trim().orEmpty()
        if (text.isEmpty()) return ""
        if (text.length % 4 != 0 || !base64Text.matches(text)) return text
        val bytes = decodeBase64(text) ?: return text
        val decoded = try {
            bytes.decodeToString(throwOnInvalidSequence = true)
        } catch (_: CharacterCodingException) {
            return text
        }
        return if (decoded.isNotEmpty() && !unreadable.containsMatchIn(decoded)) decoded else text
    }

    // Plain base64 (RFC 4648 §4) for input already checked against [base64Text]. Leftover bits
    // after the last whole byte are ignored, as the browser's atob does.
    private fun decodeBase64(text: String): ByteArray? {
        val body = text.trimEnd('=')
        val padding = text.length - body.length
        if (padding > 2) return null
        val out = ByteArray(body.length * 6 / 8)
        var buffer = 0
        var bits = 0
        var at = 0
        for (ch in body) {
            val value = ALPHABET.indexOf(ch)
            if (value < 0) return null
            buffer = ((buffer shl 6) or value) and 0xFFFFFF
            bits += 6
            if (bits >= 8) {
                bits -= 8
                out[at++] = (buffer shr bits and 0xFF).toByte()
            }
        }
        return out
    }
}
