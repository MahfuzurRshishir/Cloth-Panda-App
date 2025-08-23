package com.mobileappdevelopment.clothpanda

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.mobileappdevelopment.clothpanda.databinding.FragmentCartItemBinding


class CartItemFragment : Fragment() {

    lateinit var binding: FragmentCartItemBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentCartItemBinding.inflate(inflater, container, false)

        populateItems()

        // binding.recylerViewForCardItems.apply {
        //    layoutManager = GridLayoutManager(requireContext(),1)    //for vertical showing
        //     adapter = ItemAdapter(itemList) }

        binding.recylerViewForCartItems.apply {    //for horizontal showing
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
            adapter = CardItemAdapter(cartItemList)
        }


        return binding.root
    }

    private fun populateItems() {
        cartItemList.add(menItemList[1])
        cartItemList.add(womenItemList[1])
        cartItemList.add(kidsItemList[1])
        cartItemList.add(menItemList[2])
        cartItemList.add(womenItemList[2])
        cartItemList.add(kidsItemList[2])
        cartItemList.add(menItemList[3])
        cartItemList.add(womenItemList[3])
        cartItemList.add(kidsItemList[3])
    }


}