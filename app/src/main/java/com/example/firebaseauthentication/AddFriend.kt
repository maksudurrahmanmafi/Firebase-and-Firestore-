package com.example.firebaseauthentication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.firebaseauthentication.databinding.ActivityAddFriendBinding
import com.google.firebase.firestore.FirebaseFirestore

class AddFriend : AppCompatActivity() {
    private lateinit var binding:ActivityAddFriendBinding
    private lateinit var database:FirebaseFirestore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddFriendBinding.inflate(layoutInflater)
        database=FirebaseFirestore.getInstance()
        setContentView(binding.root)
        binding.saveFriendBtn.setOnClickListener {
            val name = binding.nameEt.text.toString().trim()
            val email = binding.emailEt.text.toString().trim()

            val friend = hashMapOf(
                "name" to name,
                "email" to email
            )
            database.collection("Friends").add(friend).addOnSuccessListener {
                Toast.makeText(this, "Friend Added", Toast.LENGTH_SHORT).show()
                finish()
            }.addOnFailureListener{
                Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }

    }
}