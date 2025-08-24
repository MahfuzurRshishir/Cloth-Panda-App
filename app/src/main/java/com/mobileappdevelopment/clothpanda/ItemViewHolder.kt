package com.mobileappdevelopment.clothpanda

import android.widget.Toast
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
        cardViewItemsBinding.priceOfCard.text= price

        cardViewItemsBinding.favouriteIconForCard.setImageResource(
            if (item.isFavourite) {
                R.drawable.favouritered
            }
            else{
                R.drawable.favourite
            }
        )
        cardViewItemsBinding.cartIconForCard.setImageResource(
            if (item.isAddedToCart) {
                R.drawable.cartadded

            }
            else{
                R.drawable.cart
            }
        )

        cardViewItemsBinding.favouriteIconForCard.setOnClickListener {
            item.isFavourite = !item.isFavourite

            if (item.isFavourite) {
                cardViewItemsBinding.favouriteIconForCard.setImageResource(R.drawable.favouritered)
                favouriteItemList.add(item)
                Toast.makeText(itemView.context, "Added To Favourite", Toast.LENGTH_SHORT).show()
            } else {
                cardViewItemsBinding.favouriteIconForCard.setImageResource(R.drawable.favourite)
                favouriteItemList.remove(item)
                Toast.makeText(itemView.context, "Removed From Favourite", Toast.LENGTH_SHORT).show()
            }
        }
        cardViewItemsBinding.cartIconForCard.setOnClickListener {
            item.isAddedToCart = !item.isAddedToCart

            if (item.isAddedToCart) {
                cardViewItemsBinding.cartIconForCard.layoutParams.width = 35
                cardViewItemsBinding.cartIconForCard.layoutParams.height = 35
                cardViewItemsBinding.cartIconForCard.setImageResource(R.drawable.cartadded)
                cartItemList.add(item)
                Toast.makeText(itemView.context, "Added To Cart", Toast.LENGTH_SHORT).show()
            } else {
                cardViewItemsBinding.cartIconForCard.layoutParams.width = 30
                cardViewItemsBinding.cartIconForCard.layoutParams.height = 30
                cardViewItemsBinding.cartIconForCard.setImageResource(R.drawable.cart)
                cartItemList.remove(item)
                Toast.makeText(itemView.context, "Removed From cart", Toast.LENGTH_SHORT).show()
            }
        }

    }
}