package org.olafneumann.regex.generator.ui.components

import kotlinx.browser.window
import org.olafneumann.regex.generator.js.DriverLoader
import org.olafneumann.regex.generator.js.StepDefinition
import kotlin.js.Promise

class UserGuide internal constructor(
    private val loadGuide: () -> Promise<(Int) -> Unit>
) {
    companion object {
        private val languageToGuide = mutableMapOf<String, UserGuide>()

        fun forLanguage(language: String = "en") = languageToGuide.getOrPut(language) {
            UserGuide { DriverLoader.load(loadSteps(language)) }
        }

        private fun loadSteps(language: String): Promise<Array<StepDefinition>> =
            window.fetch("text/user-guide.$language.json")
                .then { response ->
                    check(response.ok) { "User guide request failed with HTTP ${response.status}" }
                    response.text()
                }
                .then { text: String -> JSON.parse<Array<StepDefinition>>(text) }
    }

    private var guide: Promise<(Int) -> Unit>? = null

    fun show(initialStep: Boolean): Promise<Unit> {
        val loading = guide ?: loadGuide().also { guide = it }
        return loading.then { start ->
            start(if (initialStep) 0 else 1)
        }.catch { error ->
            guide = null
            console.error("Could not load the user guide", error)
        }
    }
}
