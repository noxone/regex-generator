package org.olafneumann.regex.generator.js

import kotlin.js.Promise

internal external interface StepDefinition {
    val element: String
    val popover: DriverPopover
}

internal external interface DriverPopover {
    val title: String
    val description: String
    val position: String
}

@JsModule("driver-loader")
internal external object DriverLoader {
    @Suppress("UnusedParameter")
    fun load(steps: Promise<Array<StepDefinition>>): Promise<(Int) -> Unit>
}
