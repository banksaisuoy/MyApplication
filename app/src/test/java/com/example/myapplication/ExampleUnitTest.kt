package com.example.myapplication

import android.widget.Button
import android.widget.TextView
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [32])
class ExampleUnitTest {
    @Test
    fun mainActivity_buttonClick_updatesText() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                val textView = activity.findViewById<TextView>(R.id.textView)
                val button = activity.findViewById<Button>(R.id.button)

                assertEquals("Hello, Bulletproof World!", textView.text.toString())

                button.performClick()

                assertEquals("Button Clicked!", textView.text.toString())
            }
        }
    }
}
