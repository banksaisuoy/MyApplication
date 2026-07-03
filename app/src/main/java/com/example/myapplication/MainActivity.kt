package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.data.AssetRepository
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.ui.AssetAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val repository = AssetRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        updateTotalBalance()
    }

    private fun setupRecyclerView() {
        val assets = repository.getAssets()
        val adapter = AssetAdapter(assets)
        binding.recyclerViewAssets.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewAssets.adapter = adapter
    }

    private fun updateTotalBalance() {
        // Calculate a dummy balance based on assets or just set a static one for the demo
        val total = repository.getAssets().sumOf { it.price * (Math.random() * 10) }
        binding.totalBalanceValue.text = String.format("$%,.2f", total)
    }
}
