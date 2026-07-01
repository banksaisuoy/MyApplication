package com.example.myapplication

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppFlowTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(LoginActivity::class.java)

    @Test
    fun testFullApplicationFlow() {
        // 1. Login Activity
        onView(withId(R.id.emailEditText))
            .perform(typeText("test@example.com"), closeSoftKeyboard())
        onView(withId(R.id.passwordEditText))
            .perform(typeText("password123"), closeSoftKeyboard())
        onView(withId(R.id.loginButton))
            .perform(click())

        // 2. Main Activity (Dashboard)
        onView(withId(R.id.dashboardTitle))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.dashboard_title)))
        onView(withId(R.id.viewItemsButton))
            .perform(click())

        // 3. Item List Activity
        onView(withId(R.id.recyclerView))
            .check(matches(isDisplayed()))

        // Scroll to the 5th item and click it (just to ensure interaction works)
        onView(withId(R.id.recyclerView))
            .perform(RecyclerViewActions.scrollToPosition<ItemAdapter.ItemViewHolder>(4))

        // Navigate back to Dashboard
        onView(withContentDescription("Navigate up")).perform(click())

        // 4. Main Activity (Dashboard) again
        onView(withId(R.id.dashboardTitle))
            .check(matches(isDisplayed()))

        // 5. Logout
        onView(withId(R.id.logoutButton))
            .perform(click())

        // 6. Back to Login Activity
        onView(withId(R.id.loginButton))
            .check(matches(isDisplayed()))
    }
}
