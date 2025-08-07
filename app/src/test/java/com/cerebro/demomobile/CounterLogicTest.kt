package com.cerebro.demomobile


import org.junit.Assert.assertEquals
import org.junit.Test

class CounterLogicTest {
    @Test
    fun increment_addsOne() {
        val logic = CounterLogic()
        val result = logic.increment(5)
        assertEquals(6, result)
    }
}
