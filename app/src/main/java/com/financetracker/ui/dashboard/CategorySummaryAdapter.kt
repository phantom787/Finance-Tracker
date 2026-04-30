package com.financetracker.ui.dashboard

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.financetracker.R
import com.financetracker.databinding.ItemCategorySummaryBinding
import com.financetracker.utils.CurrencyFormatter

class CategorySummaryAdapter : ListAdapter<Pair<String, Double>, CategorySummaryAdapter.ViewHolder>(DiffCallback) {

    private val colors = listOf(
        "#F44336", "#FF9800", "#FFEB3B", "#4CAF50", "#2196F3", "#9C27B0", "#E91E63", "#00BCD4"
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCategorySummaryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item, colors[position % colors.size])
    }

    class ViewHolder(private val binding: ItemCategorySummaryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Pair<String, Double>, colorHex: String) {
            val context = binding.root.context
            val textColor = ContextCompat.getColor(context, R.color.text_primary)
            
            binding.tvCategoryName.text = item.first
            binding.tvCategoryName.setTextColor(textColor)
            
            binding.tvCategoryAmount.text = CurrencyFormatter.format(item.second)
            binding.tvCategoryAmount.setTextColor(textColor)

            binding.viewColorIndicator.setBackgroundColor(Color.parseColor(colorHex))
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Pair<String, Double>>() {
        override fun areItemsTheSame(oldItem: Pair<String, Double>, newItem: Pair<String, Double>) = oldItem.first == newItem.first
        override fun areContentsTheSame(oldItem: Pair<String, Double>, newItem: Pair<String, Double>) = oldItem == newItem
    }
}
