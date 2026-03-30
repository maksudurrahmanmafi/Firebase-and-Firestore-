package com.example.firebaseauthentication

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.firebaseauthentication.databinding.ActivitySplashScreenBinding
import com.google.firebase.auth.FirebaseAuth

class SplashScreen : AppCompatActivity() {
    lateinit var binding: ActivitySplashScreenBinding
    lateinit var auth :FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        auth =FirebaseAuth.getInstance()
        setContentView(binding.root)
        Handler(Looper.getMainLooper()).postDelayed({
            val user =auth.currentUser
            if(user!=null){
                val intent = Intent(this, HomeScreen::class.java)
                startActivity(intent)

            }else{
                startActivity(Intent(this,MainActivity::class.java))
            }



            finish()
        }, 3000
        )

    }
}