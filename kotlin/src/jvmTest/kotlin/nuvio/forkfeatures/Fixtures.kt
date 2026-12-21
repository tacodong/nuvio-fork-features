package nuvio.forkfeatures

import java.io.File
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.long

/** The shared fixtures in features/<name>/fixtures, which every fork's tests read. */
object Fixtures {
    private val root: File = File(
        System.getProperty("nuvio.featuresRoot") ?: error("nuvio.featuresRoot is not set; run the tests through Gradle"),
    )

    fun read(feature: String, file: String): JsonObject =
        Json.parseToJsonElement(File(root, "$feature/fixtures/$file").readText()).jsonObject

    fun readFeatureFile(feature: String, file: String): JsonObject =
        Json.parseToJsonElement(File(root, "$feature/$file").readText()).jsonObject
}

fun JsonObject.list(key: String): List<JsonObject> = getValue(key).jsonArray.map { it.jsonObject }
fun JsonObject.str(key: String): String = getValue(key).jsonPrimitive.content
fun JsonObject.strOrNull(key: String): String? = this[key]?.takeUnless { it is JsonNull }?.jsonPrimitive?.content
fun JsonObject.int(key: String): Int = getValue(key).jsonPrimitive.int
fun JsonObject.long(key: String): Long = getValue(key).jsonPrimitive.long
fun JsonObject.bool(key: String): Boolean = getValue(key).jsonPrimitive.boolean
fun JsonObject.obj(key: String): JsonObject = getValue(key).jsonObject
fun JsonElement.strings(): List<String> = (this as JsonArray).map { it.jsonPrimitive.content }

/** A label for assertion messages: the case's input, printed visibly. */
fun JsonObject.label(): String = this["input"]?.toString() ?: toString()
