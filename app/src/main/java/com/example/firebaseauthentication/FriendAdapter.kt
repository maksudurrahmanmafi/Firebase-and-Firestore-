package com.example.firebaseauthentication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import com.example.firebaseauthentication.databinding.ItemListBinding

class FriendAdapter(private val list:ArrayList<Friend>,private val onDeleteClick:(Friend)->Unit):RecyclerView.Adapter<FriendAdapter.ViewHolder>() {
    inner  class ViewHolder(val binding: ItemListBinding):RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
       val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
       return list.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
       val friend =list[position]
        holder.binding.Nametxt.text=friend.name
        holder.binding.EmailTxt.text=friend.email
        holder.binding.btnDelete.setOnClickListener {
            onDeleteClick(friend)

        }
    }
}