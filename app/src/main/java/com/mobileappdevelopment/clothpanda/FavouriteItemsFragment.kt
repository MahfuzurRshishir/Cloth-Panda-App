package com.mobileappdevelopment.clothpanda

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import com.mobileappdevelopment.clothpanda.databinding.FragmentFavouriteItemsBinding


class FavouriteItemsFragment : Fragment() {

    lateinit var binding: FragmentFavouriteItemsBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentFavouriteItemsBinding.inflate(inflater, container, false)


        binding.recylerViewForFavouriteItems.apply {
            layoutManager = GridLayoutManager(requireContext(), 2) // 2 columns

            adapter = FavouriteItemAdapter(favouriteItemList)
        }


        return binding.root
    }



}