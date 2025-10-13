package com.mobileappdevelopment.clothpanda

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.mobileappdevelopment.clothpanda.ui.auth.AutoLogoutManager

class SplashScreen : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash_screen)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Check if user should logout
        if (AutoLogoutManager.shouldLogout(this)) {
            AutoLogoutManager.logout(this)
            // Navigate to AuthActivity which hosts LoginFragment
            val intent = Intent(this, AuthActivity::class.java)
            intent.putExtra("navigateToLogin", true) // optional: tells AuthActivity to open LoginFragment
            startActivity(intent)
            finish()
            return
        }

        // Otherwise, update last active time
        AutoLogoutManager.updateLastActiveTime(this)

        // Delay for splash display
        Handler(Looper.getMainLooper()).postDelayed({
            checkUserStatus()
        }, 1000) // 1 second splash delay
    }

    private fun checkUserStatus() {
        val currentUser = auth.currentUser

        if (currentUser != null) {
            // ✅ User already logged in → go to MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        } else {
            // ❌ No user logged in → go to AuthActivity (LoginFragment)
            val intent = Intent(this, AuthActivity::class.java)
            intent.putExtra("navigateToLogin", true) // optional
            startActivity(intent)
        }

        finish()
    }
}
