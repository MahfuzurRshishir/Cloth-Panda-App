package com.mobileappdevelopment.clothpanda

import androidx.recyclerview.widget.RecyclerView
import com.mobileappdevelopment.clothpanda.databinding.CardDesignForFavBinding

class FavouriteItemViewHolder(
    private val cardDesignForFavBinding: CardDesignForFavBinding)
    : RecyclerView.ViewHolder (cardDesignForFavBinding.root){

    fun bindItem(item: Item){

        val price= "$"+item.price.toString()
        cardDesignForFavBinding.imgOfFavourite.setImageResource(item.img)
        cardDesignForFavBinding.titleOfFavourite.text = item.title
        cardDesignForFavBinding.descriptionOfFavourite.text= item.description
        cardDesignForFavBinding.priceOfFavourite.text = price


        cardDesignForFavBinding.favouriteIconForFavourite.setImageResource(
            if (item.isFavourite) {
                R.drawable.favouritered
            }
            else{
                R.drawable.favourite
            }
        )

        cardDesignForFavBinding.favouriteIconForFavourite.setOnClickListener {
            item.isFavourite = !item.isFavourite

            cardDesignForFavBinding.favouriteIconForFavourite.setImageResource(
                if (item.isFavourite){
                    R.drawable.favouritered
                }
                else {
                    R.drawable.favourite
                }
            )
        }

    }


}