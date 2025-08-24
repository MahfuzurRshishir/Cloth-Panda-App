package com.mobileappdevelopment.clothpanda

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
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


        binding.recylerViewForCartItems.apply {    //for horizontal showing
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
            adapter = CardItemAdapter(cartItemList)
        }
        
        return binding.root
    }





}