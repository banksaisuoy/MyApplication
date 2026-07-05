package com.example.myapplication

import android.os.Build
import android.widget.Button
import android.widget.TextView
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [Build.VERSION_CODES.O_MR1])
class MainActivityTest {

    @Test
    fun testInitialGreetingText() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                val greetingText = activity.findViewById<TextView>(R.id.greeting_text)
                assertEquals(activity.getString(R.string.hello_world), greetingText.text.toString())
            }
        }
    }

    @Test
    fun testButtonClickChangesGreeting() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                val button = activity.findViewById<Button>(R.id.action_button)
                button.performClick()

                val greetingText = activity.findViewById<TextView>(R.id.greeting_text)
                assertEquals(activity.getString(R.string.button_clicked), greetingText.text.toString())
            }
        }
    }
}
