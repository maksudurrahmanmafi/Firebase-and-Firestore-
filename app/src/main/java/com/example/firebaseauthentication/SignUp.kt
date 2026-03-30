package com.example.firebaseauthentication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.firebaseauthentication.databinding.ActivitySignUpBinding
import com.google.firebase.auth.FirebaseAuth

class SignUp : AppCompatActivity() {
    private lateinit var binding: ActivitySignUpBinding
    lateinit var auth:FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        auth =FirebaseAuth.getInstance()
        setContentView(binding.root)

        binding.loginText.setOnClickListener {
            startActivity(Intent(this,MainActivity::class.java))
        }
        binding.signupBtn.setOnClickListener {
            val name = binding.nameEt.text.toString().trim()
            val email = binding.emailEt.text.toString().trim()
            val pass = binding.passwordEt.text.toString().trim()
            val confirmpass = binding.confirmPasswordEt.text.toString().trim()

            if(name.isNotEmpty()&&email.isNotEmpty()&&pass.isNotEmpty()&&confirmpass.isNotEmpty()){
                if(pass==confirmpass){

                    auth.createUserWithEmailAndPassword(email,pass).addOnCompleteListener { task ->
                        if (task.isSuccessful){
                            startActivity(Intent(this,HomeScreen::class.java))
                            finish()
                        }
                        else{
                            Toast.makeText(this,"Error: ${task.exception?.message}",Toast.LENGTH_SHORT).show()
                        }


                    }
                }
                else Toast.makeText(this,"password not match",Toast.LENGTH_SHORT).show()


            }
            else return@setOnClickListener


        }

    }
}