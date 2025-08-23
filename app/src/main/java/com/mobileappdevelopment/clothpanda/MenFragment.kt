package com.mobileappdevelopment.clothpanda

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.mobileappdevelopment.clothpanda.databinding.FragmentMenBinding


class MenFragment : Fragment() {

    lateinit var binding: FragmentMenBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentMenBinding.inflate(inflater, container, false)

        populateItems()

        // binding.recylerViewForCardItems.apply {
        //    layoutManager = GridLayoutManager(requireContext(),1)    //for vertical showing
        //     adapter = ItemAdapter(itemList) }

        binding.recylerViewForMenItems.apply {    //for horizontal showing
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = ItemAdapter(menItemList)
        }


        return binding.root
    }

    private fun populateItems() {
        val item1 = Item(
            R.drawable.shirt1,
            "Men's Shirt 1",
            "Description of shirt 1",
            100f
        )
        menItemList.add(item1)

        val item2 = Item(
            R.drawable.shirt2,
            "Men's Shirt 2",
            "Description of shirt 2",
            120f
        )
        menItemList.add(item2)

        val item3 = Item(
            R.drawable.shirt3,
            "Men's Shirt 3",
            "Description of shirt 3",
            130f
        )
        menItemList.add(item3)
        val item4 = Item(
            R.drawable.shirt4,
            "Men's Shirt 4",
            "Description of shirt 4",
            140f
        )
        menItemList.add(item4)
        val item5 = Item(
            R.drawable.shirt5,
            "Men's Shirt 5",
            "Description of shirt 5",
            150f
        )
        menItemList.add(item5)


        menItemList.add(item1)
        menItemList.add(item2)
        menItemList.add(item3)
        menItemList.add(item4)
        menItemList.add(item5)
    }


}