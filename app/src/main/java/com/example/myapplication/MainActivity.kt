package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvDashboard.layoutManager = LinearLayoutManager(this)

        val mockData = listOf(
            DashboardItem(getString(R.string.item_title_analytics), getString(R.string.item_desc_analytics)),
            DashboardItem(getString(R.string.item_title_settings), getString(R.string.item_desc_settings))
        )
        val adapter = DashboardAdapter(mockData)
        binding.rvDashboard.adapter = adapter
    }
}