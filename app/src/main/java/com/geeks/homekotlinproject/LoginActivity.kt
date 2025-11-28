package com.geeks.homekotlinproject

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.geeks.homekotlinproject.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding


    private val password = "car"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.button1.setOnClickListener {
            val input1 = binding.editText1.text.toString().trim()
            val input2 = binding.editText2.text.toString().trim()
            if (input1.equals(password, ignoreCase = true) && input2.equals(password, ignoreCase = true)){
                val  intent = Intent(this, ChooseActivity::class.java)
                startActivity(intent)
                finish()
            } else{
                Toast.makeText(this,"Error", Toast.LENGTH_SHORT).show()
            }
        }

    }
}