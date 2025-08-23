package com.mobileappdevelopment.clothpanda

import androidx.recyclerview.widget.RecyclerView
import com.mobileappdevelopment.clothpanda.databinding.CardDesignForCartBinding

class CardItemViewHolder(
    private val cardDesignForCartBinding: CardDesignForCartBinding)
    : RecyclerView.ViewHolder (cardDesignForCartBinding.root){

    fun bindItem(item: Item){
        val price= "$"+item.price.toString()
        cardDesignForCartBinding.imgOfItem.setImageResource(item.img)
        cardDesignForCartBinding.titleOfItem.text= item.title
        cardDesignForCartBinding.descriptionOfItem.text= item.description
        cardDesignForCartBinding.priceOfItem.text=price

    }
}