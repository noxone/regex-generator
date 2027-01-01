package org.olafneumann.regex.generator.ui.utils

import kotlinx.browser.document
import kotlinx.html.dom.create
import kotlinx.html.js.div
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class IconTest {
    @Test
    fun createsAnSvgReferenceForDynamicallyRenderedControls() {
        val container = document.create.div { icon("question-circle") }
        val svg = assertNotNull(container.querySelector("svg"))
        val use = assertNotNull(svg.querySelector("use"))

        assertEquals("http://www.w3.org/2000/svg", use.namespaceURI)
        assertEquals("images/icons.svg#question-circle", use.getAttribute("href"))
        assertEquals("true", svg.getAttribute("aria-hidden"))
    }
}
