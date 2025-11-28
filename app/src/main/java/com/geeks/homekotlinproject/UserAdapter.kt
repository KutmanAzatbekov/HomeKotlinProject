package com.geeks.homekotlinproject

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.geeks.homekotlinproject.databinding.ActivityChooseBinding
import com.geeks.homekotlinproject.databinding.ItemUserHolderBinding

class UserAdapter(private val users: ArrayList<User>) : RecyclerView.Adapter<UserAdapter.ItemUserViewHolder>() {

    private var selectedPosition: Int = RecyclerView.NO_POSITION

    inner class ItemUserViewHolder(val binding: ItemUserHolderBinding) : RecyclerView.ViewHolder(binding.root){
        fun bind(user: User){
            binding.tvModel.text = user.model
            binding.tvYear.text = user.year.toString()
            Glide.with(binding.Avatar).load(user.avatar).centerCrop().circleCrop().into(binding.Avatar)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemUserViewHolder {

        val binding = ItemUserHolderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemUserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemUserViewHolder, position: Int) {

        val user = users[position]
        holder.bind(user)
    }

    override fun getItemCount(): Int {

       return users.size
    }

}