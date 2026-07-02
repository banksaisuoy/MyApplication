package com.example.myapplication

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @Test
    fun testRecyclerViewIsDisplayed() {
        ActivityScenario.launch(MainActivity::class.java)

        // Let data load
        Thread.sleep(1000)

        onView(withId(R.id.recyclerView)).check(matches(isDisplayed()))
    }

    @Test
    fun testClickOnItemOpensDetailActivity() {
        ActivityScenario.launch(MainActivity::class.java)

        // Let data load
        Thread.sleep(1000)

        // Click on the first item in the recycler view
        onView(withId(R.id.recyclerView))
            .perform(RecyclerViewActions.actionOnItemAtPosition<ItemAdapter.ItemViewHolder>(0, click()))

        // Check if detail activity components are displayed
        onView(withId(R.id.detailTitle)).check(matches(isDisplayed()))
        onView(withId(R.id.detailTitle)).check(matches(withText("Majestic Mountain Peaks")))
        onView(withId(R.id.detailDescription)).check(matches(isDisplayed()))
    }
}
