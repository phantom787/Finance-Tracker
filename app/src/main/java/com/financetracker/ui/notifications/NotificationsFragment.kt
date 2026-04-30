package com.financetracker.ui.notifications

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.financetracker.FinanceApp
import com.financetracker.data.models.NotificationLog
import com.financetracker.databinding.FragmentNotificationsBinding
import com.financetracker.databinding.ItemNotificationBinding
import com.financetracker.utils.DateUtils
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class NotificationsFragment : Fragment() {
    private var _b: FragmentNotificationsBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentNotificationsBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val app = requireContext().applicationContext as FinanceApp
        val userId = app.prefs.getCurrentUserId()

        val adapter = NotificationAdapter { notif ->
            viewLifecycleOwner.lifecycleScope.launch {
                app.repository.markRead(notif.id)
            }
        }
        b.rvNotifications.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            app.repository.getNotifications(userId).collectLatest { notifs ->
                adapter.submitList(notifs)
                b.emptyState.visibility = if (notifs.isEmpty()) View.VISIBLE else View.GONE
            }
        }

        b.btnMarkAllRead.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                app.repository.markAllRead(userId)
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

class NotificationAdapter(private val onClick: (NotificationLog) -> Unit)
    : ListAdapter<NotificationLog, NotificationAdapter.VH>(DiffCB) {

    inner class VH(val b: ItemNotificationBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(n: NotificationLog) {
            b.tvTitle.text = n.title
            b.tvMessage.text = n.message
            b.tvTime.text = DateUtils.formatDate(n.createdAt)
            b.root.alpha = if (n.isRead) 0.6f else 1f
            b.ivDot.visibility = if (n.isRead) View.GONE else View.VISIBLE
            b.root.setOnClickListener { onClick(n) }

            // Type icon
            b.tvTypeIcon.text = when (n.type) {
                "OVERSPEND"  -> "🚨"
                "UNDERSPEND" -> "💡"
                "SMS_PARSED" -> "📱"
                "SUMMARY"    -> "🌙"
                "AI_ALERT"   -> "🤖"
                else         -> "ℹ️"
            }
        }
    }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(ItemNotificationBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(getItem(pos))

    companion object DiffCB : DiffUtil.ItemCallback<NotificationLog>() {
        override fun areItemsTheSame(a: NotificationLog, b: NotificationLog) = a.id == b.id
        override fun areContentsTheSame(a: NotificationLog, b: NotificationLog) = a == b
    }
}
