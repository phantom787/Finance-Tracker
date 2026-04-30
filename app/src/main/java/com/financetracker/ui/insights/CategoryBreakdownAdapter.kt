package com.financetracker.ui.insights

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.financetracker.data.models.CategorySummary
import com.financetracker.databinding.ItemCategoryBreakdownBinding
import com.financetracker.utils.CurrencyFormatter

class CategoryBreakdownAdapter(
    private val items: List<CategorySummary>,
    private val onCategoryClick: (String) -> Unit
) :
    RecyclerView.Adapter<CategoryBreakdownAdapter.VH>() {

    private val colors = listOf(
        "#2196F3", "#4CAF50", "#FF9800", "#E91E63",
        "#9C27B0", "#00BCD4", "#F44336", "#795548"
    )

    inner class VH(val b: ItemCategoryBreakdownBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemCategoryBreakdownBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.b.apply {
            tvCategoryName.text = item.category
            tvAmount.text = CurrencyFormatter.format(item.total)
            tvPercentage.text = String.format("%.1f%%", item.percentage)
            progressBar.progress = item.percentage.toInt()
            viewColor.setBackgroundColor(Color.parseColor(colors[position % colors.size]))
            root.setOnClickListener { onCategoryClick(item.category) }
        }
    }
}
