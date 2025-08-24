package com.mobileappdevelopment.clothpanda

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isInvisible
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.mobileappdevelopment.clothpanda.databinding.FragmentFavouriteBinding

class FavouriteFragment : Fragment() {
    lateinit var bindingfav: FragmentFavouriteBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        bindingfav = FragmentFavouriteBinding.inflate(inflater,container,false)



        if(favouriteItemList.isEmpty()){
            // Toast.makeText(requireContext(), "cart is empty", Toast.LENGTH_SHORT).show()
            bindingfav.pandaFaceForFavourite.isInvisible = false
            bindingfav.txtViewEmptyFavourite.isInvisible = false
            bindingfav.txtViewFindMoreFavourite.isInvisible = false

        }else{
            // Toast.makeText(requireContext(), "cart is has items of "+cartItemList.size, Toast.LENGTH_SHORT).show()

            bindingfav.pandaFaceForFavourite.isInvisible = true
            bindingfav.txtViewEmptyFavourite.isInvisible = true
            bindingfav.txtViewFindMoreFavourite.isInvisible = true
        }

        bindingfav.txtViewFindMoreFavourite.setOnClickListener{
            val fragmentManager = parentFragmentManager
            val fragmentTransaction = fragmentManager.beginTransaction()
            fragmentTransaction.replace(R.id.frag_container, HomeFragment())
            fragmentTransaction.commit()

            val btmNavView = requireActivity().findViewById<BottomNavigationView>(R.id.bottom_nav_view)
            btmNavView.selectedItemId = R.id.homeFragment

            val navDrawer = requireActivity().findViewById<NavigationView>(R.id.nav_drawer_view)
            navDrawer.setCheckedItem(R.id.home_from_drawer)


        }





        return bindingfav.root
    }


}