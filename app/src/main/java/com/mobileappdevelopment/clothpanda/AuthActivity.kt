package com.mobileappdevelopment.clothpanda

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.mobileappdevelopment.clothpanda.databinding.ActivityAuthBinding
import com.mobileappdevelopment.clothpanda.ui.auth.ForgotPasswordFragment
import com.mobileappdevelopment.clothpanda.ui.auth.LoginFragment
import com.mobileappdevelopment.clothpanda.ui.auth.SignUpFragment

class AuthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.auth_main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Show Login Fragment first when AuthActivity starts
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.auth_fragment_container, LoginFragment())
                .commit()
        }
    }

     //Switch to Signup fragment
    fun openSignUpFragment() {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(
                R.anim.slide_in_right,
                R.anim.slide_out_left,
                R.anim.slide_in_left,
                R.anim.slide_out_right
            )
            .replace(R.id.auth_fragment_container, SignUpFragment())
            .addToBackStack(null)
            .commit()
    }

      //Switch to Forgot Password fragment
    fun openForgotPasswordFragment() {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(
                R.anim.slide_in_right,
                R.anim.slide_out_left,
                R.anim.slide_in_left,
                R.anim.slide_out_right
            )
            .replace(R.id.auth_fragment_container, ForgotPasswordFragment())
            .addToBackStack(null)
            .commit()
    }

      //Navigate back to Login fragment
    fun openLoginFragment() {
        supportFragmentManager.popBackStack()
        supportFragmentManager.beginTransaction()
            .replace(R.id.auth_fragment_container, LoginFragment())
            .commit()
    }

}
