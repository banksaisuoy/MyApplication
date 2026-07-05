package com.example.myapplication

import android.widget.TextView
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import com.google.android.material.button.MaterialButton

@RunWith(RobolectricTestRunner::class)
class MainActivityTest {

    @Test
    fun testButtonClickUpdatesText() {
        val activity = Robolectric.buildActivity(MainActivity::class.java).create().visible().get()
        val startButton = activity.findViewById<MaterialButton>(R.id.startButton)
        val welcomeText = activity.findViewById<TextView>(R.id.welcomeText)

        assertEquals("Welcome to My Application!", welcomeText.text.toString())

        startButton.performClick()

        assertEquals("Let's build something amazing!", welcomeText.text.toString())
    }
}