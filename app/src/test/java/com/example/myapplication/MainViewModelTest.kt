package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class MainViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Test
    fun loadData_updatesLiveData() {
        // Arrange
        val repository = DataRepository()
        val viewModel = MainViewModel(repository)

        // Act
        viewModel.loadData()

        // Assert
        assertEquals("Production Data Loaded!", viewModel.data.value)
    }
}
