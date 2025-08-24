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

        cardDesignForCartBinding.plusItem.setOnClickListener {
            item.quantity++
//            item.price += item.price
//            cardDesignForCartBinding.priceOfItem.text=item.price.toString()
            cardDesignForCartBinding.quantityOfItem.text = item.quantity.toString()
        }

        cardDesignForCartBinding.minusItem.setOnClickListener {
            if (item.quantity > 1) {
                item.quantity--
                cardDesignForCartBinding.quantityOfItem.text = item.quantity.toString()
            }
            if(item.quantity == 1){

            }
        }

    }
}