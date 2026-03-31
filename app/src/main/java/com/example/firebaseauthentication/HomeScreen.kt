package com.example.firebaseauthentication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.firebaseauthentication.databinding.ActivityHomeScreenBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class HomeScreen : AppCompatActivity() {
    private lateinit var binding: ActivityHomeScreenBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseFirestore
    private var friendList = ArrayList<Friend>()
    private lateinit var adapter: FriendAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        database = FirebaseFirestore.getInstance()

        // 1. Adapter and RecyclerView Setup
        setupRecyclerView()

        // 2. FAB click korle Add Screen-e jabe
        binding.fabAdd.setOnClickListener {
            val intent = Intent(this, AddFriend::class.java)
            startActivity(intent)
        }

        // 3. Firestore theke Data Load kora
        loadFriendsData()

        // 4. Logout logic
        binding.logout.setOnClickListener {
            auth.signOut()
            Toast.makeText(this, "Log out successful", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun setupRecyclerView() {
        // FriendAdapter-e Delete lambda function pass kora hoyeche
        adapter = FriendAdapter(friendList) { friend ->
            deleteFriend(friend)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun loadFriendsData() {
        // Real-time data update-er jonno snapshot listener
        database.collection("Friends")
            .addSnapshotListener { value, error ->
                if (error != null) {
                    Toast.makeText(this, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
                    return@addSnapshotListener
                }

                friendList.clear()
                for (doc in value!!) {
                    // Firestore theke data parse kora
                    val friend = doc.toObject(Friend::class.java)

                    // Firestore-er unique document ID model-e set kora (Delete korar jonno lagbe)
                    val friendWithId = friend.copy(id = doc.id)

                    friendList.add(friendWithId)
                }
                adapter.notifyDataSetChanged()
            }
    }

    private fun deleteFriend(friend: Friend) {
        if (friend.id != null) {
            database.collection("Friends").document(friend.id)
                .delete()
                .addOnSuccessListener {
                    Toast.makeText(this, "Friend Deleted", Toast.LENGTH_SHORT).show()
                }
                .addOnFailureListener { e ->
                    Toast.makeText(this, "Delete failed: ${e.message}", Toast.LENGTH_SHORT).show()
                }
        } else {
            Toast.makeText(this, "Document ID not found!", Toast.LENGTH_SHORT).show()
        }
    }
}