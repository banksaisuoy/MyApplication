package com.example.myapplication

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.Matchers.allOf
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testRecyclerViewDisplaysAutoMockedTasks() {
        // Verify the first mocked task is displayed
        onView(withText("Analyze the repository")).check(matches(isDisplayed()))
    }

    @Test
    fun testFabAddsNewTask() {
        // Click the FAB
        onView(withId(R.id.fab)).perform(click())

        // Ensure we scroll to the bottom/new item and verify it is displayed
        onView(withId(R.id.recyclerView)).perform(
            RecyclerViewActions.scrollToPosition<TaskAdapter.TaskViewHolder>(4)
        )
        onView(withText("New Task")).check(matches(isDisplayed()))
    }

    @Test
    fun testCheckboxTogglesTask() {
        // The first task "Analyze the repository" is initially completed (isChecked = true)
        // Let's test the second task "Fix code quality issues" which is initially NOT completed

        // Scroll to position 1
        onView(withId(R.id.recyclerView)).perform(
            RecyclerViewActions.scrollToPosition<TaskAdapter.TaskViewHolder>(1)
        )

        // Find the checkbox inside the item with text "Fix code quality issues" and click it
        onView(allOf(withId(R.id.taskCheckbox), hasSibling(withText("Fix code quality issues"))))
            .perform(click())

        // Assuming we could verify paint flags here, but Espresso matches on standard properties.
        // Verifying it is now checked:
        onView(allOf(withId(R.id.taskCheckbox), hasSibling(withText("Fix code quality issues"))))
            .check(matches(isChecked()))
    }
}
