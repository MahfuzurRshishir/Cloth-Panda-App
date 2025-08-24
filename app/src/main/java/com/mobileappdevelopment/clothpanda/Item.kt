package com.mobileappdevelopment.clothpanda
var menItemList= mutableListOf<Item>()
var womenItemList = mutableListOf<Item>()
var kidsItemList = mutableListOf<Item>()
var favouriteItemList= mutableListOf<Item>()

var cartItemList = mutableListOf<Item>()
class Item (
    var img : Int,
    var title: String,
    var description: String,
    var price: Float,
    var quantity: Int = 1,
    var isFavourite: Boolean = false,
    var isAddedToCart: Boolean = false

)