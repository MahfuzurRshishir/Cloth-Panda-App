package com.mobileappdevelopment.clothpanda

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.isInvisible
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.mobileappdevelopment.clothpanda.databinding.FragmentCartBinding


class CartFragment : Fragment() {

    lateinit var bindingCart: FragmentCartBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        bindingCart = FragmentCartBinding.inflate(inflater, container,false)


        if(cartItemList.isEmpty()){
           // Toast.makeText(requireContext(), "cart is empty", Toast.LENGTH_SHORT).show()
            bindingCart.deleteIconOfCart.isInvisible =true
            bindingCart.linearLayoutOfCart.isInvisible = true
            bindingCart.pandaFaceForCart.isInvisible = false
            bindingCart.txtViewEmptyCart.isInvisible = false
            bindingCart.txtViewFindMoreCart.isInvisible = false

        }else{
           // Toast.makeText(requireContext(), "cart is has items of "+cartItemList.size, Toast.LENGTH_SHORT).show()
            bindingCart.deleteIconOfCart.isInvisible =false
            bindingCart.linearLayoutOfCart.isInvisible = false
            bindingCart.pandaFaceForCart.isInvisible = true
            bindingCart.txtViewEmptyCart.isInvisible = true
            bindingCart.txtViewFindMoreCart.isInvisible = true

        }

        bindingCart.txtViewFindMoreCart.setOnClickListener{
            val fragmentManager = parentFragmentManager
            val fragmentTransaction = fragmentManager.beginTransaction()
            fragmentTransaction.replace(R.id.frag_container, HomeFragment())
            fragmentTransaction.commit()

            val btmNavView = requireActivity().findViewById<BottomNavigationView>(R.id.bottom_nav_view)
            btmNavView.selectedItemId = R.id.homeFragment

            val navDrawer = requireActivity().findViewById<NavigationView>(R.id.nav_drawer_view)
            navDrawer.setCheckedItem(R.id.home_from_drawer)

        }

        var totalPrice = 0f
        for(i in 0 until cartItemList.size){
            var itemTotal= 0f
            for (j in 0 until cartItemList[i].quantity){
                itemTotal+= cartItemList[i].price*cartItemList[i].quantity
            }
            totalPrice+= itemTotal

        }

        bindingCart.totalPriceOfCart.text = "Total: $"+totalPrice.toString()
        //Toast.makeText(requireActivity(),"p "+totalPrice, Toast.LENGTH_LONG).show()





        return bindingCart.root
    }




}