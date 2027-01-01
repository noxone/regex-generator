package org.olafneumann.regex.generator.js

import org.w3c.dom.HTMLElement

@JsModule("prism-loader")
external object Prism {
    @Suppress("UnusedParameter")
    fun highlightElement(element: HTMLElement)
}
