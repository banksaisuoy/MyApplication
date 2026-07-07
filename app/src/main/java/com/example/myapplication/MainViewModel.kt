package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    private val _mockData = MutableLiveData<String>()
    val mockData: LiveData<String> = _mockData

    init {
        _mockData.value = "Initial State"
    }

    fun loadMockData() {
        // Simulating mock data loading
        _mockData.value = "Data Loaded Successfully!"
    }
}
