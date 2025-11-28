package com.geeks.homekotlinproject

import android.os.Bundle
import android.view.LayoutInflater

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.geeks.homekotlinproject.databinding.ActivityChooseBinding

class ChooseActivity : AppCompatActivity() {

    private  lateinit var binding: ActivityChooseBinding

    private val users = ArrayList<User>()

    private val cars = ArrayList<Car>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityChooseBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)

        setupData()
        setupUserRecyclerView()
        setupCarRecyclerView()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



    }

    private fun setupData(){

        val user1 = User("AUDI", 2018, "https://wallpaper.forfun.com/fetch/2a/2abb70579077be8f95f323890219c3ec.jpeg")
        val user2 = User("BMW", 2020, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTP1G-_q7TUKJko9biwYzzy88XPejemUSn_jA&s")
        val user3 = User("TOYOTA", 2010, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSudLOS6USKV9U2xDXqquXhGs8MszA1l5D2mw&s")
        val user4 = User("CHEVROLE", 2000, "https://img.freepik.com/free-photo/3d-car-with-simple-background_23-2150796882.jpg?semt=ais_hybrid&w=740&q=80")
        val user5 = User("MUSTANG", 1980, "https://i.pinimg.com/originals/70/87/b7/7087b733839bca1c72945579c202c576.jpg")
        users.addAll(listOf(user1,user2,user3,user4,user5))


        val car1 = Car("AUDI", "https://wallpaper.forfun.com/fetch/2a/2abb70579077be8f95f323890219c3ec.jpeg")
        val car2 = Car("BMW", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTP1G-_q7TUKJko9biwYzzy88XPejemUSn_jA&s")
        val car3 = Car("TOYOTA",  "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSudLOS6USKV9U2xDXqquXhGs8MszA1l5D2mw&s")
        val car4 = Car("CHEVROLE", "https://img.freepik.com/free-photo/3d-car-with-simple-background_23-2150796882.jpg?semt=ais_hybrid&w=740&q=80")
        val car5 = Car("MUSTANG", "https://i.pinimg.com/originals/70/87/b7/7087b733839bca1c72945579c202c576.jpg")

        cars.addAll(listOf(car1,car2,car3,car4,car5))

    }


    private fun setupUserRecyclerView(){
        val userAdapter = UserAdapter(users)
        binding.recyclerview1.apply { adapter = userAdapter
        layoutManager = LinearLayoutManager(this@ChooseActivity, LinearLayoutManager.HORIZONTAL, false)
        }
    }


    private fun setupCarRecyclerView(){
        val carAdapter = CarAdapter(cars)
        binding.recyclerview2.apply { adapter = carAdapter
            layoutManager = LinearLayoutManager(this@ChooseActivity, LinearLayoutManager.HORIZONTAL, false)
        }
    }




}