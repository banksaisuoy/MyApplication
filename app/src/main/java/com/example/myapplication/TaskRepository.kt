package com.example.myapplication

class TaskRepository {
    private val tasks = mutableListOf<Task>()

    init {
        // Auto-mock missing data so that core flows are fully functional
        tasks.add(Task("1", "Analyze the repository", "Understand the existing codebase and issues.", true))
        tasks.add(Task("2", "Fix code quality issues", "Resolve all lint errors and layout bugs.", false))
        tasks.add(Task("3", "Develop breathtaking UI/UX", "Create stunning layouts with modern components.", false))
        tasks.add(Task("4", "Ensure 100% complete functionality", "No placeholders, core flows must be fully functional.", false))
    }

    fun getTasks(): List<Task> {
        return tasks.toList()
    }

    fun addTask(task: Task) {
        tasks.add(task)
    }

    fun toggleTaskCompletion(taskId: String) {
        val index = tasks.indexOfFirst { it.id == taskId }
        if (index != -1) {
            val task = tasks[index]
            tasks[index] = task.copy(isCompleted = !task.isCompleted)
        }
    }
}
