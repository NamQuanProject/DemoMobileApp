package com.cerebro.demomobile

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class CounterViewModelTest {
    private lateinit var viewModel: CounterViewModel

    @Before
    fun setup() {
        viewModel = CounterViewModel()
    }

    @Test
    fun increment_updatesCount() = runTest {
        viewModel.increment()
        assertEquals(1, viewModel.count.value)
    }
}
