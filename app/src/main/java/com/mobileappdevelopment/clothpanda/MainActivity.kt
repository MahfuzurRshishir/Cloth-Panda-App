package com.mobileappdevelopment.clothpanda


import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.mobileappdevelopment.clothpanda.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var btmNavView: BottomNavigationView

    lateinit var binding:  ActivityMainBinding

    lateinit var toggle: ActionBarDrawerToggle






    override fun onCreate(savedInstanceState: Bundle?) {
        //installSplashScreen()
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btmNavView=findViewById<BottomNavigationView>(R.id.bottom_nav_view)


        //drawer handles from here top nav bar and side drawer
        binding.apply {
            navDrawerView.bringToFront()
            setSupportActionBar(topToolBar)
            toggle= ActionBarDrawerToggle(
                this@MainActivity, drawerLayoutNavbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close)

            drawerLayoutNavbar.addDrawerListener(toggle)
            toggle.syncState()


            val size: Int = btmNavView.menu.size()
            navDrawerView.setNavigationItemSelectedListener { menuItem ->
                when(menuItem.itemId){
                    R.id.home_from_drawer -> {
                       // Toast.makeText(this@MainActivity,"Home is selected",Toast.LENGTH_SHORT)
                        //    .show()
                        btmNavView.isVisible=true
                        btmNavView.selectedItemId=R.id.homeFragment
                        replaceFragment(HomeFragment())
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)
                    }
                    R.id.profile_from_drawer -> {
                        //Toast.makeText(this@MainActivity,"profile is selected",Toast.LENGTH_SHORT)
                        //    .show()
                        btmNavView.isVisible=true
                        btmNavView.selectedItemId=R.id.profileFragment
                        replaceFragment(ProfileFragment())
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)

                    }
                    R.id.orders_from_drawer -> {
                        //Toast.makeText(this@MainActivity,"orders is selected",Toast.LENGTH_SHORT)
                        //    .show()

                        btmNavView.isVisible=false

                        replaceFragment(OrdersFragment())
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)

                    }
                    R.id.favourite_from_drawer -> {
                        //Toast.makeText(this@MainActivity,"favourite is selected",Toast.LENGTH_SHORT)
                       //     .show()
                        btmNavView.isVisible=true
                        btmNavView.selectedItemId=R.id.favouriteFragment
                        replaceFragment(FavouriteFragment())
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)

                    }
                    R.id.supoort_from_drawer -> {
                        //Toast.makeText(this@MainActivity,"support is selected",Toast.LENGTH_SHORT)
                        //    .show()
                        btmNavView.isVisible=false
                        replaceFragment(SupportFragment())
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)

                    }
                     R.id.settings_from_drawer -> {
                        //Toast.makeText(this@MainActivity,"settings is selected",Toast.LENGTH_SHORT)
                        //    .show()
                         btmNavView.isVisible=false
                         replaceFragment(SettingsFragment())
                         drawerLayoutNavbar.closeDrawer(GravityCompat.START)

                     }
                     R.id.logout_from_drawer -> {
                        Toast.makeText(this@MainActivity,"logout is selected",Toast.LENGTH_SHORT)
                            .show()

                         drawerLayoutNavbar.closeDrawer(GravityCompat.START)

                     }



                }

                true
            }

            //fragments are handling from here bottom nav bar


            btmNavView.setOnItemSelectedListener { item ->
                val id=item.itemId
                if(id==R.id.homeFragment){

                    navDrawerView.setCheckedItem(R.id.home_from_drawer)
                    replaceFragment(HomeFragment())

                }else if(id==R.id.cartFragment){
                    //Toast.makeText(this, "CART", Toast.LENGTH_LONG).show()
                    val size: Int = navDrawerView.getMenu().size()

                    for (i in 0..<size) {
                        navDrawerView.getMenu().getItem(i).setChecked(false)
                    }
                    replaceFragment(CartFragment())


                }else if(id==R.id.favouriteFragment){
                    // Toast.makeText(this, "FAVOURITE", Toast.LENGTH_LONG).show()
                    navDrawerView.setCheckedItem(R.id.favourite_from_drawer)
                    replaceFragment(FavouriteFragment())

                }else if(id==R.id.profileFragment){
                    navDrawerView.setCheckedItem(R.id.profile_from_drawer)
                    // Toast.makeText(this, "PROFILE", Toast.LENGTH_LONG).show()
                    replaceFragment(ProfileFragment())

                }

                return@setOnItemSelectedListener true
            }


        }



    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return if(toggle.onOptionsItemSelected(item)){
            true
        }else{
            return super.onOptionsItemSelected(item)
        }

    }
}

private fun MainActivity.replaceFragment(fragment : androidx.fragment.app.Fragment) {
    val fragmentManager = supportFragmentManager
    val fragmentTransaction = fragmentManager.beginTransaction()
    fragmentTransaction.replace(R.id.frag_container, fragment)
    fragmentTransaction.commit()

}

