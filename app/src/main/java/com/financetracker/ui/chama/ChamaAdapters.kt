package com.financetracker.ui.chama

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.financetracker.R
import com.financetracker.data.models.Chama
import com.financetracker.data.models.ChamaContribution
import com.financetracker.utils.CurrencyFormatter
import java.text.SimpleDateFormat
import java.util.*

class ChamaAdapter(
    private val onClick: (Chama) -> Unit
) : ListAdapter<Chama, ChamaAdapter.ViewHolder>(ChamaDiffCallback()) {
    
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvChamaName)
        val members: TextView = view.findViewById(R.id.tvMemberCount)
        val total: TextView = view.findViewById(R.id.tvChamaTotal)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_chama, parent, false)
        return ViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val chama = getItem(position)
        holder.name.text = chama.name
        holder.members.text = "${chama.memberCount} members"
        holder.total.text = CurrencyFormatter.format(chama.totalContribution)
        holder.itemView.setOnClickListener { onClick(chama) }
    }

    class ChamaDiffCallback : DiffUtil.ItemCallback<Chama>() {
        override fun areItemsTheSame(oldItem: Chama, newItem: Chama): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Chama, newItem: Chama): Boolean = oldItem == newItem
    }
}

class ChamaContributionAdapter : ListAdapter<ChamaContribution, ChamaContributionAdapter.ViewHolder>(ContributionDiffCallback()) {
    
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tv_description)
        val category: TextView = view.findViewById(R.id.tv_category)
        val date: TextView = view.findViewById(R.id.tv_date)
        val amount: TextView = view.findViewById(R.id.tv_amount)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_transaction, parent, false)
        return ViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val c = getItem(position)
        holder.title.text = "Chama Contribution"
        holder.category.text = "Investment"
        val df = SimpleDateFormat("dd MMM, yyyy", Locale.getDefault())
        holder.date.text = df.format(Date(c.date))
        holder.amount.text = CurrencyFormatter.format(c.amount)
        holder.amount.setTextColor(holder.itemView.context.getColor(R.color.expense_red))
    }

    class ContributionDiffCallback : DiffUtil.ItemCallback<ChamaContribution>() {
        override fun areItemsTheSame(oldItem: ChamaContribution, newItem: ChamaContribution): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: ChamaContribution, newItem: ChamaContribution): Boolean = oldItem == newItem
    }
}
