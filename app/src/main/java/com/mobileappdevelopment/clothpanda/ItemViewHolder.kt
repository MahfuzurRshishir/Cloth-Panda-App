package com.mobileappdevelopment.clothpanda

import androidx.recyclerview.widget.RecyclerView
import com.mobileappdevelopment.clothpanda.databinding.CardViewItemsBinding

class ItemViewHolder(
    private val cardViewItemsBinding: CardViewItemsBinding)
         : RecyclerView.ViewHolder (cardViewItemsBinding.root){

    fun bindItem(item: Item){
        val price= "$"+item.price.toString()
        cardViewItemsBinding.itemCardImage.setImageResource(item.img)
        cardViewItemsBinding.itemCardTitle.text= item.title
        cardViewItemsBinding.itemCardDescription.text= item.description
        cardViewItemsBinding.itemCardPrice.text= price

    }
}