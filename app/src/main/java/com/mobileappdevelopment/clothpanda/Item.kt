package com.mobileappdevelopment.clothpanda
var menItemList= mutableListOf<Item>()
var womenItemList = mutableListOf<Item>()
var kidsItemList = mutableListOf<Item>()

var cartItemList = mutableListOf<Item>()
class Item (
    var img : Int,
    var title: String,
    var description: String,
    var price: Float,


    //var menItemListSize: Int? = menItemList.size,
    //var womenItemListSize: Int? = womenItemList.size,
    //var kidsItemListSize: Int? = kidsItemList.size
)