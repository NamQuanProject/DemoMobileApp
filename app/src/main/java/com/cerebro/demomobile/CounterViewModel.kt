package com.cerebro.demomobile

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CounterViewModel : ViewModel() {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count

    private val logic = CounterLogic()

    fun increment() {
        _count.value = logic.increment(_count.value)
    }
}
