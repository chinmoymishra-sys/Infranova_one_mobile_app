@file:OptIn(ExperimentalCoroutinesApi::class)

package com.infranova.one.core.testing

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain

/** Multiplatform stand-in for a JUnit rule: call [install] before and [reset] after each test. */
class MainDispatcherRule(
    private val dispatcher: TestDispatcher = UnconfinedTestDispatcher(),
) {
    fun install() = Dispatchers.setMain(dispatcher)

    fun reset() = Dispatchers.resetMain()
}
