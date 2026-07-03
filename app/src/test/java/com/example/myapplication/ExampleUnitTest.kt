package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test

class ExampleUnitTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Test
    fun `test TaskRepository auto-mocks missing data`() {
        val repository = TaskRepository()
        val tasks = repository.getTasks()
        assertFalse(tasks.isEmpty())
        assertEquals(4, tasks.size) // Default mocked tasks
    }

    @Test
    fun `test TaskRepository adds task`() {
        val repository = TaskRepository()
        val initialSize = repository.getTasks().size
        repository.addTask(Task("test_id", "Test Title", "Test Desc"))
        assertEquals(initialSize + 1, repository.getTasks().size)
    }

    @Test
    fun `test TaskRepository toggles completion`() {
        val repository = TaskRepository()
        val taskId = repository.getTasks()[0].id
        val initialStatus = repository.getTasks()[0].isCompleted

        repository.toggleTaskCompletion(taskId)
        assertEquals(!initialStatus, repository.getTasks()[0].isCompleted)
    }

    @Test
    fun `test MainViewModel adds task`() {
        val viewModel = MainViewModel()

        // Wait for LiveData initialization
        viewModel.tasks.observeForever { }

        val initialSize = viewModel.tasks.value?.size ?: 0
        viewModel.addTask("New ViewModel Task", "Desc")

        assertEquals(initialSize + 1, viewModel.tasks.value?.size)
    }

    @Test
    fun `test MainViewModel toggles completion`() {
        val viewModel = MainViewModel()

        // Wait for LiveData initialization
        viewModel.tasks.observeForever { }

        val tasks = viewModel.tasks.value!!
        val firstTask = tasks[0]
        val initialStatus = firstTask.isCompleted

        viewModel.toggleTaskCompletion(firstTask.id)

        val updatedTasks = viewModel.tasks.value!!
        assertEquals(!initialStatus, updatedTasks.find { it.id == firstTask.id }?.isCompleted)
    }
}
