package org.olafneumann.regex.generator.ui.components

import kotlinx.browser.window
import org.olafneumann.regex.generator.js.Driver
import org.olafneumann.regex.generator.js.StepDefinition
import kotlin.js.Promise

class UserGuide private constructor(
    private val language: String
) {
    companion object {
        private val languageToGuide = mutableMapOf<String, UserGuide>()
        fun forLanguage(language: String = "en") = languageToGuide.getOrPut(language) { UserGuide(language) }
    }

    private val driver = Driver(js("{className: 'rg-guide'}"))
    private var stepDefinitions: Promise<Array<StepDefinition>>? = null

    fun show(initialStep: Boolean): Promise<Unit> {
        val steps = stepDefinitions ?: loadUserGuide().also { stepDefinitions = it }
        return steps.then { definitions ->
            driver.reset()
            driver.defineSteps(definitions)
            driver.start(if (initialStep) 0 else 1)
        }.catch { error ->
            stepDefinitions = null
            console.error("Could not load the user guide", error)
        }
    }

    private fun loadUserGuide(): Promise<Array<StepDefinition>> =
        window.fetch("text/user-guide.$language.json")
            .then { response ->
                check(response.ok) { "User guide request failed with HTTP ${response.status}" }
                response.text()
            }
            .then { text: String -> JSON.parse<Array<StepDefinition>>(text) }
}
