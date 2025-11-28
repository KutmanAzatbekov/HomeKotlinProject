package com.geeks.homekotlinproject

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.geeks.homekotlinproject.databinding.ItemCarHolderBinding
class CarAdapter(private val cars: ArrayList<Car>) : RecyclerView.Adapter<CarAdapter.ItemCarViewHolder>() {

    private var selectedPosition: Int = RecyclerView.NO_POSITION

    inner class ItemCarViewHolder(val binding: ItemCarHolderBinding) : RecyclerView.ViewHolder(binding.root){
        fun bind(car: Car){
            binding.tvName.text = car.name
            Glide.with(binding.AvatarNew).load(car.avatarurl).centerCrop().circleCrop().into(binding.AvatarNew)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemCarViewHolder {

        val binding = ItemCarHolderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemCarViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemCarViewHolder, position: Int) {

        val car = cars[position]
        holder.bind(car)
    }

    override fun getItemCount(): Int {

        return cars.size
    }


}