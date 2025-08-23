package com.mobileappdevelopment.clothpanda

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mobileappdevelopment.clothpanda.databinding.CardDesignForCartBinding

class CardItemAdapter(private val items: List<Item>)
    : RecyclerView.Adapter<CardItemViewHolder>()
{
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CardItemViewHolder {
        val from = LayoutInflater.from(parent.context)
        val binding = CardDesignForCartBinding.inflate(from, parent, false)
        return CardItemViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CardItemViewHolder,
        position: Int
    ) {
        holder.bindItem(items[position])
    }

    override fun getItemCount(): Int =items.size


}