package com.zty.voiceintelligence.ui.chat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.zty.voiceintelligence.R
import com.zty.voiceintelligence.data.entity.ChatMessageEntity
import com.zty.voiceintelligence.databinding.ItemChatBotBinding
import com.zty.voiceintelligence.databinding.ItemChatUserBinding

class ChatAdapter : RecyclerView.Adapter<ChatAdapter.Holder>() {
    private val items = mutableListOf<ChatMessageEntity>()

    fun submitList(newList: List<ChatMessageEntity>) {
        items.clear()
        items.addAll(newList)
        notifyDataSetChanged()
    }

    inner class Holder(val root: View) : RecyclerView.ViewHolder(root)

    override fun getItemViewType(position: Int): Int =
        if (items[position].isUser) TYPE_USER else TYPE_BOT

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val inflater = LayoutInflater.from(parent.context)
        val root = if (viewType == TYPE_USER) {
            ItemChatUserBinding.inflate(inflater, parent, false).root
        } else {
            ItemChatBotBinding.inflate(inflater, parent, false).root
        }
        return Holder(root)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = items[position]
        holder.root.findViewById<TextView>(R.id.tvRoleHeader).text =
            if (item.isUser) "我 (语音/文本指令)" else "智音助手 (解析引擎响应)"
        holder.root.findViewById<TextView>(R.id.tvMessageBody).text = item.text

        val badge = holder.root.findViewById<TextView>(R.id.tvEngineSlotBadge)
        if (item.extractedSlotsJson.isNullOrBlank()) {
            badge.visibility = View.GONE
        } else {
            badge.visibility = View.VISIBLE
            badge.text = item.extractedSlotsJson
        }
    }

    companion object {
        private const val TYPE_BOT = 0
        private const val TYPE_USER = 1
    }
}