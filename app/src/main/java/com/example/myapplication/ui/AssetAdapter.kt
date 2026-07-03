package com.example.myapplication.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.databinding.ItemAssetBinding
import com.example.myapplication.model.Asset

class AssetAdapter(private val assets: List<Asset>) :
    RecyclerView.Adapter<AssetAdapter.AssetViewHolder>() {

    class AssetViewHolder(val binding: ItemAssetBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AssetViewHolder {
        val binding = ItemAssetBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AssetViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AssetViewHolder, position: Int) {
        val asset = assets[position]
        with(holder.binding) {
            assetName.text = asset.name
            assetSymbol.text = asset.symbol
            assetPrice.text = String.format("$%,.2f", asset.price)

            val changeVal = String.format("%.2f", asset.change24h)
            if (asset.change24h >= 0) {
                assetChange.text = root.context.getString(R.string.change_positive, changeVal)
                assetChange.setTextColor(ContextCompat.getColor(root.context, R.color.positive_green))
            } else {
                assetChange.text = root.context.getString(R.string.change_negative, changeVal)
                assetChange.setTextColor(ContextCompat.getColor(root.context, R.color.negative_red))
            }
        }
    }

    override fun getItemCount() = assets.size
}
