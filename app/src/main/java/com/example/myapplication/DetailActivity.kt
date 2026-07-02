package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.myapplication.data.ItemRepository
import com.example.myapplication.databinding.ActivityDetailBinding
import kotlinx.coroutines.launch

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val repository = ItemRepository()

    companion object {
        const val EXTRA_ITEM_ID = "extra_item_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressed()
        }

        val itemId = intent.getStringExtra(EXTRA_ITEM_ID)
        if (itemId != null) {
            loadItemDetails(itemId)
        } else {
            Toast.makeText(this, "Item ID is missing", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun loadItemDetails(id: String) {
        lifecycleScope.launch {
            val result = repository.getItemById(id)
            result.onSuccess { item ->
                binding.collapsingToolbar.title = item.title
                binding.detailTitle.text = item.title
                binding.detailDescription.text = item.description
                binding.detailExtraInfo.text = item.details

                Glide.with(this@DetailActivity)
                    .load(item.imageUrl)
                    .centerCrop()
                    .into(binding.detailImage)
            }.onFailure { error ->
                Toast.makeText(this@DetailActivity, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
