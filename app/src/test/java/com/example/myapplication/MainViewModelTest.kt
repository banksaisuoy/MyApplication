package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class MainViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var viewModel: MainViewModel

    @Before
    fun setUp() {
        viewModel = MainViewModel()
    }

    @Test
    fun `initial state is correct`() {
        // Assert initial state is set in init block
        assertEquals("Initial State", viewModel.mockData.value)
    }

    @Test
    fun `loadMockData updates state successfully`() {
        // Given initial state
        assertEquals("Initial State", viewModel.mockData.value)

        // When loadMockData is called
        viewModel.loadMockData()

        // Then state is updated
        assertEquals("Data Loaded Successfully!", viewModel.mockData.value)
    }
}
