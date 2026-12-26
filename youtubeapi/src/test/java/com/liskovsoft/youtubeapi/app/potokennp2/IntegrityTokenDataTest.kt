package com.liskovsoft.youtubeapi.app.potokennp2

import com.liskovsoft.youtubeapi.app.potokennp2.core.PoTokenException
import com.liskovsoft.youtubeapi.app.potokennp2.misc.parseIntegrityTokenData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

/** GenerateIT answers: a good one, and the ones without an integrity token. */
class IntegrityTokenDataTest {
    @Test
    fun aTokenIsReadWithItsLifetime() {
        val (token, ttlSecs) = parseIntegrityTokenData("""["AQID", 43200, 100]""")

        assertEquals("new Uint8Array([1,2,3])", token)
        assertEquals(43200L, ttlSecs)
    }

    @Test
    fun anAnswerWithoutATokenIsAPoTokenException() {
        for (answer in listOf("""[null, 43200, 100, "pot"]""", "[]")) {
            assertThrows(answer, PoTokenException::class.java) { parseIntegrityTokenData(answer) }
        }
    }
}
