package org.olafneumann.regex.generator.ui.components

import kotlinx.browser.document
import kotlinx.html.ButtonType
import kotlinx.html.button
import kotlinx.html.code
import kotlinx.html.div
import kotlinx.html.dom.create
import kotlinx.html.id
import kotlinx.html.js.div
import kotlinx.html.p
import kotlinx.html.pre
import org.olafneumann.regex.generator.js.Prism
import org.olafneumann.regex.generator.output.CodeGenerator
import org.olafneumann.regex.generator.output.CodeGenerator.GeneratedSnippet
import org.olafneumann.regex.generator.settings.ApplicationSettings
import org.olafneumann.regex.generator.ui.utils.HtmlHelper
import org.w3c.dom.HTMLElement
import org.w3c.dom.Node

internal class LanguageAccordionCard(
    private val codeGenerator: CodeGenerator,
    parent: Node,
    private val highlight: (HTMLElement) -> Unit = { Prism.highlightElement(it) }
) {
    private val bodyElementId: String get() = "${codeGenerator.uniqueName}_body"
    private val codeElementId: String get() = "${codeGenerator.uniqueName}_code"
    private val bodyElement: HTMLElement
    private val codeElement: HTMLElement
    private val warnings: MutableList<HTMLElement> = mutableListOf()

    init {
        parent.appendChild(document.create.div(classes = "accordion-item") {
            div(classes = "accordion-header") {
                button(classes = "accordion-button ${if (!shown) "collapsed" else ""}", type = ButtonType.button) {
                    attributes["data-bs-toggle"] = "collapse"
                    attributes["data-bs-target"] = "#$bodyElementId"
                    +codeGenerator.languageName
                }
            }
            div(classes = "accordion-collapse collapse ${if (shown) "show" else ""}") {
                id = bodyElementId
                pre {
                    code(classes = "language-${codeGenerator.highlightLanguage}") {
                        id = codeElementId
                    }
                }
            }
        })
        codeElement = HtmlHelper.getElementById(codeElementId)
        bodyElement = HtmlHelper.getElementById(bodyElementId)

        bodyElement.addEventListener("shown.bs.collapse", {
            shown = true
            highlight(codeElement)
        })
        bodyElement.addEventListener("hidden.bs.collapse", { shown = false })
    }

    private var shown: Boolean
        get() = ApplicationSettings.isLanguageExpanded(codeGenerator.uniqueName)
        set(value) = ApplicationSettings.setLanguageExpanded(codeGenerator.uniqueName, value)

    fun setSnippet(snippet: GeneratedSnippet) {
        if (codeElement.textContent != snippet.snippet) {
            codeElement.textContent = snippet.snippet
            if (bodyElement.classList.contains("show")) {
                highlight(codeElement)
            }
        }
        warnings.forEach { it.parentElement?.removeChild(it) }
        warnings.clear()
        snippet.warnings.forEach {
            val warningElement = createWarning(it)
            warnings.add(warningElement)
            bodyElement.prepend(warningElement)
        }
    }

    private fun createWarning(text: String): HTMLElement =
        document.create.p(classes = "alert alert-warning rounded m-2") { +text }
}
