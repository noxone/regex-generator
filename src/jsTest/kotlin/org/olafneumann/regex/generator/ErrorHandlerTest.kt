package org.olafneumann.regex.generator

import org.w3c.dom.url.URL
import kotlin.test.Test
import kotlin.test.assertEquals

class ErrorHandlerTest {
    @Test
    fun issueBodyPreservesSpecialCharacters() {
        val report = "Pattern: a+b & c=d #1\nUnicode: café 100%"
        assertEquals(report, URL(issueUrl(report)).searchParams.get("body"))
    }
}
