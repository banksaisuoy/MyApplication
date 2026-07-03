package com.example.myapplication

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testDashboardIsDisplayed() {
        onView(withId(R.id.totalBalanceLabel)).check(matches(isDisplayed()))
        onView(withId(R.id.totalBalanceLabel)).check(matches(withText("Total Balance")))
        onView(withId(R.id.totalBalanceValue)).check(matches(isDisplayed()))
        onView(withId(R.id.assetsLabel)).check(matches(isDisplayed()))
        onView(withId(R.id.assetsLabel)).check(matches(withText("Your Assets")))
    }

    @Test
    fun testRecyclerViewIsDisplayed() {
        onView(withId(R.id.recyclerViewAssets)).check(matches(isDisplayed()))
    }
}
