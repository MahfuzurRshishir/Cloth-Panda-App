package com.mobileappdevelopment.clothpanda

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.mobileappdevelopment.clothpanda.databinding.FragmentWomenBinding


class WomenFragment : Fragment() {

    lateinit var binding: FragmentWomenBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentWomenBinding.inflate(inflater, container, false)

        populateItems()

        // binding.recylerViewForCardItems.apply {
        //    layoutManager = GridLayoutManager(requireContext(),1)    //for vertical showing
        //     adapter = ItemAdapter(itemList) }

        binding.recylerViewForWomenItems.apply {    //for horizontal showing
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = ItemAdapter(womenItemList)
        }


        return binding.root
    }

    private fun populateItems() {
        val item1 = Item(
            R.drawable.tops1,
            "Women's tops 1",
            "Description of tops 1",
            200f
        )
        womenItemList.add(item1)

        val item2 = Item(
            R.drawable.tops2,
            "Women's tops 2",
            "Description of tops 2",
            220f
        )
        womenItemList.add(item2)

        val item3 = Item(
            R.drawable.tops3,
            "Women's tops 3",
            "Description of tops 3",
            230f
        )
        womenItemList.add(item3)
        val item4 = Item(
            R.drawable.tops4,
            "Women's tops 4",
            "Description of tops 4",
            240f
        )
        womenItemList.add(item4)
        val item5 = Item(
            R.drawable.tops5,
            "Women's tops 5",
            "Description of tops 5",
            250f
        )
        womenItemList.add(item5)


        womenItemList.add(item1)
        womenItemList.add(item2)
        womenItemList.add(item3)
        womenItemList.add(item4)
        womenItemList.add(item5)
    }


}