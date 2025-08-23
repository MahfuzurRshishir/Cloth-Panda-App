package com.mobileappdevelopment.clothpanda

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.mobileappdevelopment.clothpanda.databinding.FragmentKidsBinding
import com.mobileappdevelopment.clothpanda.databinding.FragmentWomenBinding


class KidsFragment : Fragment() {

    lateinit var binding: FragmentKidsBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentKidsBinding.inflate(inflater, container, false)

        populateItems()

        // binding.recylerViewForCardItems.apply {
        //    layoutManager = GridLayoutManager(requireContext(),1)    //for vertical showing
        //     adapter = ItemAdapter(itemList) }

        binding.recylerViewForKidsItems.apply {    //for horizontal showing
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = ItemAdapter(kidsItemList)
        }


        return binding.root
    }

    private fun populateItems() {
        val item1 = Item(
            R.drawable.kids1,
            "Kid's dress 1",
            "Description of dress 1",
            300f
        )
        kidsItemList.add(item1)

        val item2 = Item(
            R.drawable.kids2,
            "Kid's dress 2",
            "Description of dress 2",
            320f
        )
        kidsItemList.add(item2)

        val item3 = Item(
            R.drawable.kids3,
            "Kid's dress 3",
            "Description of dress 3",
            330f
        )
        kidsItemList.add(item3)
        val item4 = Item(
            R.drawable.kids4,
            "Kid's dress 4",
            "Description of dress 4",
            340f
        )
        kidsItemList.add(item4)
        val item5 = Item(
            R.drawable.kids5,
            "Kid's dress 5",
            "Description of dress 5",
            350f
        )
        kidsItemList.add(item5)


        kidsItemList.add(item1)
        kidsItemList.add(item2)
        kidsItemList.add(item3)
        kidsItemList.add(item4)
        kidsItemList.add(item5)

    }


}