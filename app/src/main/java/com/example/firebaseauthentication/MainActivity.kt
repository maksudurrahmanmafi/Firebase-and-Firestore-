package com.example.firebaseauthentication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.firebaseauthentication.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {
    lateinit var binding :ActivityMainBinding
    lateinit var auth :FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        auth = FirebaseAuth.getInstance()
        setContentView(binding.root)
        binding.btnSingup.setOnClickListener {
            startActivity(Intent(this,SignUp::class.java))
            Toast.makeText(this,"Navigate to the signup page", Toast.LENGTH_SHORT).show()
            finish()
        }
        binding.loginBtn.setOnClickListener {
            val email = binding.emailEt.text.toString().trim()
            val password = binding.passwordEt.text.toString().trim()
            auth.signInWithEmailAndPassword(email,password).addOnCompleteListener{
                task->
                if(task.isSuccessful){
                    startActivity(Intent(this,HomeScreen::class.java))
                }
            }


        }

    }
}