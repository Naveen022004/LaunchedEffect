package com.example.launchedeffect

import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun demoUserResult_includesRequestedUserId() {
        assertEquals(
            "Demo data loaded for user #102.",
            demoUserResult(102)
        )
    }

    @Test
    fun demoUserResult_supportsDifferentUserIds() {
        assertEquals(
            "Demo data loaded for user #101.",
            demoUserResult(101)
        )
    }
}
