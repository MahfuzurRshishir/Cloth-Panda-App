package com.mobileappdevelopment.clothpanda

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mobileappdevelopment.clothpanda.databinding.CardViewItemsBinding

class ItemAdapter(private val items: List<Item>)
    : RecyclerView.Adapter<ItemViewHolder>()
{
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ItemViewHolder {
       val from = LayoutInflater.from(parent.context)
        val binding = CardViewItemsBinding.inflate(from, parent, false)
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ItemViewHolder,
        position: Int
    ) {
        holder.bindItem(items[position])
    }

    override fun getItemCount(): Int= items.size
}