package org.olafneumann.regex.generator.ui.components

import kotlinx.browser.document
import org.olafneumann.regex.generator.output.CodeGenerator.GeneratedSnippet
import org.olafneumann.regex.generator.output.JavaScriptCodeGenerator
import org.olafneumann.regex.generator.settings.ApplicationSettings
import org.w3c.dom.events.Event
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class LanguageAccordionCardTest {
    private val generator = JavaScriptCodeGenerator()
    private val previouslyExpanded = ApplicationSettings.isLanguageExpanded(generator.uniqueName)
    private val container = document.createElement("div")
    private val highlighted = mutableListOf<String>()

    private fun createCard(expanded: Boolean): LanguageAccordionCard {
        ApplicationSettings.setLanguageExpanded(generator.uniqueName, expanded)
        document.body!!.appendChild(container)
        return LanguageAccordionCard(generator, container) { highlighted.add(it.textContent.orEmpty()) }
    }

    @AfterTest
    fun tearDown() {
        container.remove()
        ApplicationSettings.setLanguageExpanded(generator.uniqueName, previouslyExpanded)
    }

    @Test
    fun highlightsOnlyOpenCardsAndOnlyWhenCodeChanges() {
        val card = createCard(expanded = false)
        val body = container.querySelector(".accordion-collapse")!!
        val first = GeneratedSnippet("a < b && b > c")
        card.setSnippet(first)
        assertTrue(highlighted.isEmpty())

        body.classList.add("show")
        body.dispatchEvent(Event("shown.bs.collapse"))
        card.setSnippet(first)
        card.setSnippet(GeneratedSnippet("updated"))
        body.classList.remove("show")
        body.dispatchEvent(Event("hidden.bs.collapse"))
        card.setSnippet(GeneratedSnippet("hidden"))

        assertEquals(listOf(first.snippet, "updated"), highlighted)
    }

    @Test
    fun highlightsAnInitiallyExpandedCard() {
        val card = createCard(expanded = true)
        card.setSnippet(GeneratedSnippet("example"))
        assertEquals(listOf("example"), highlighted)
    }
}
