package org.olafneumann.regex.generator.ui.utils

import kotlinx.html.BUTTON
import kotlinx.html.ButtonType
import kotlinx.html.DIV
import kotlinx.html.FlowOrPhrasingContent
import kotlinx.html.HTMLTag
import kotlinx.html.button
import kotlinx.html.js.onClickFunction
import kotlinx.html.svg
import kotlinx.html.title
import kotlinx.html.visit
import org.w3c.dom.events.Event

fun FlowOrPhrasingContent.icon(name: String) {
    svg(classes = "rg-icon") {
        attributes["aria-hidden"] = "true"
        HTMLTag(
            "use", consumer, mapOf("href" to "images/icons.svg#$name"),
            namespace = namespace, inlineTag = true, emptyTag = true
        ).visit {}
    }
}

fun DIV.gButton(
    classes: String,
    title: String,
    onClickFunction: (Event) -> Unit,
    block: BUTTON.() -> Unit
) {
    button(classes = "btn btn-light btn-sm $classes", type = ButtonType.button) {
        block()
        this.title = title
        this.onClickFunction = onClickFunction
    }
}
