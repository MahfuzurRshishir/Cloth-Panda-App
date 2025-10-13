package com.mobileappdevelopment.clothpanda

import android.content.Intent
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
import com.google.firebase.auth.FirebaseAuth
import com.mobileappdevelopment.clothpanda.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    lateinit var btmNavView: BottomNavigationView
    lateinit var binding: ActivityMainBinding
    lateinit var toggle: ActionBarDrawerToggle
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btmNavView = findViewById(R.id.bottom_nav_view)
        auth = FirebaseAuth.getInstance()

        // Drawer + toolbar setup
        binding.apply {
            navDrawerView.bringToFront()
            setSupportActionBar(topToolBar)
            toggle = ActionBarDrawerToggle(
                this@MainActivity, drawerLayoutNavbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
            )

            drawerLayoutNavbar.addDrawerListener(toggle)
            toggle.syncState()

            navDrawerView.setNavigationItemSelectedListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.home_from_drawer -> {
                        btmNavView.isVisible = true
                        btmNavView.selectedItemId = R.id.homeFragment
                        replaceFragment(HomeFragment())
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)
                    }

                    R.id.profile_from_drawer -> {
                        btmNavView.isVisible = true
                        btmNavView.selectedItemId = R.id.profileFragment
                        replaceFragment(ProfileFragment())
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)
                    }

                    R.id.orders_from_drawer -> {
                        btmNavView.isVisible = false
                        replaceFragment(OrdersFragment())
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)
                    }

                    R.id.favourite_from_drawer -> {
                        btmNavView.isVisible = true
                        btmNavView.selectedItemId = R.id.favouriteFragment
                        replaceFragment(FavouriteFragment())
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)
                    }

                    R.id.supoort_from_drawer -> {
                        btmNavView.isVisible = false
                        replaceFragment(SupportFragment())
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)
                    }

                    R.id.settings_from_drawer -> {
                        btmNavView.isVisible = false
                        replaceFragment(SettingsFragment())
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)
                    }

                    // ✅ LOGOUT HANDLING (new)
                    R.id.logout_from_drawer -> {
                        Toast.makeText(
                            this@MainActivity,
                            "Logging out...",
                            Toast.LENGTH_SHORT
                        ).show()

                        auth.signOut() // Firebase logout
                        drawerLayoutNavbar.closeDrawer(GravityCompat.START)

                        // Navigate back to login fragment
                        val intent = Intent(this@MainActivity, AuthActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                        finish()
                    }
                }

                true
            }

            // Bottom nav handling
            btmNavView.setOnItemSelectedListener { item ->
                val id = item.itemId
                when (id) {
                    R.id.homeFragment -> {
                        navDrawerView.setCheckedItem(R.id.home_from_drawer)
                        replaceFragment(HomeFragment())
                    }

                    R.id.cartFragment -> {
                        val size: Int = navDrawerView.menu.size()
                        for (i in 0..<size) {
                            navDrawerView.menu.getItem(i).isChecked = false
                        }
                        replaceFragment(CartFragment())
                    }

                    R.id.favouriteFragment -> {
                        navDrawerView.setCheckedItem(R.id.favourite_from_drawer)
                        replaceFragment(FavouriteFragment())
                    }

                    R.id.profileFragment -> {
                        navDrawerView.setCheckedItem(R.id.profile_from_drawer)
                        replaceFragment(ProfileFragment())
                    }
                }

                true
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return if (toggle.onOptionsItemSelected(item)) {
            true
        } else {
            super.onOptionsItemSelected(item)
        }
    }
}

private fun MainActivity.replaceFragment(fragment: androidx.fragment.app.Fragment) {
    val fragmentManager = supportFragmentManager
    val fragmentTransaction = fragmentManager.beginTransaction()
    fragmentTransaction.replace(R.id.frag_container, fragment)
    fragmentTransaction.commit()
}
