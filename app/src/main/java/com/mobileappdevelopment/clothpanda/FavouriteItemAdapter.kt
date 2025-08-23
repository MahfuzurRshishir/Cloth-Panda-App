package com.mobileappdevelopment.clothpanda

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mobileappdevelopment.clothpanda.databinding.CardDesignForFavBinding

class FavouriteItemAdapter(private val items: List<Item>)
    : RecyclerView.Adapter<FavouriteItemViewHolder>()
{
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FavouriteItemViewHolder {
        val from = LayoutInflater.from(parent.context)
        val binding = CardDesignForFavBinding.inflate(from, parent, false)
        return FavouriteItemViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: FavouriteItemViewHolder,
        position: Int
    ) {
        holder.bindItem(items[position])
    }

    override fun getItemCount(): Int =items.size

}