package com.example.responsi1mobileh1d023091

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.responsi1mobileh1d023091.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initLayout()
        initListener()
    }

    private fun initLayout() {
        binding.layoutHistory.let {
            it.imgIcon.setImageResource(R.drawable.football)
            it.tvLayout.setText(R.string.history)
        }

        binding.layoutCoach.let {
            it.imgIcon.setImageResource(R.drawable.referee)
            it.tvLayout.setText(R.string.coach)
        }

        binding.layoutSquad.let {
            it.imgIcon.setImageResource(R.drawable.employees)
            it.tvLayout.setText(R.string.team)
        }
    }

    private fun initListener() {
        binding.layoutHistory.root.setOnClickListener {
            startActivity(Intent(this, History::class.java))
        }

        binding.layoutCoach.root.setOnClickListener {
            startActivity(Intent(this, Coach::class.java))
        }

        binding.layoutSquad.root.setOnClickListener {
            startActivity(Intent(this, Squad::class.java))
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}