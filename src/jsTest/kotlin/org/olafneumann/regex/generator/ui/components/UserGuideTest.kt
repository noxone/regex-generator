package org.olafneumann.regex.generator.ui.components

import kotlin.js.Promise
import kotlin.test.Test
import kotlin.test.assertEquals

class UserGuideTest {
    @Test
    fun loadsOnlyOnDemandAndReusesTheGuide(): Promise<Unit> {
        var loads = 0
        val starts = mutableListOf<Int>()
        val start: (Int) -> Unit = { starts.add(it) }
        val guide = UserGuide {
            loads++
            Promise.resolve(start)
        }

        assertEquals(0, loads)
        return guide.show(initialStep = true)
            .then { guide.show(initialStep = false) }
            .then {
                assertEquals(1, loads)
                assertEquals(listOf(0, 1), starts)
            }
    }

    @Test
    fun retriesAfterTheFirstLoadFails(): Promise<Unit> {
        var loads = 0
        val starts = mutableListOf<Int>()
        val start: (Int) -> Unit = { starts.add(it) }
        val guide = UserGuide {
            loads++
            if (loads == 1) Promise.reject(IllegalStateException("Load failed")) else Promise.resolve(start)
        }

        return guide.show(initialStep = true)
            .then { guide.show(initialStep = false) }
            .then {
                assertEquals(2, loads)
                assertEquals(listOf(1), starts)
            }
    }
}
