package nuvio.forkfeatures.language

import kotlin.test.Test
import kotlin.test.assertEquals
import nuvio.forkfeatures.Fixtures
import nuvio.forkfeatures.bool
import nuvio.forkfeatures.list
import nuvio.forkfeatures.str

class DateSkeletonFixtureTest {
    @Test
    fun patterns() {
        for (case in Fixtures.read("multi-language", "date-skeletons.json").list("cases")) {
            val label = "${case.str("localeTag")} ${case.str("skeleton")}"
            val order = DateSkeleton.fieldOrder(case.str("localizedLongPattern"))
            assertEquals(DateSkeleton.FieldOrder(case.bool("monthFirst"), case.bool("yearFirst")), order, label)
            assertEquals(case.str("expectedPattern"), DateSkeleton.pattern(case.str("skeleton"), case.str("language"), order), label)
        }
    }
}
