package com.example.myapplication

import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {

    @Test
    fun stringFormatting_isCorrect() {
        val expected = "Hello World!"
        val actual = "Hello " + "World!"
        assertEquals(expected, actual)
    }
}