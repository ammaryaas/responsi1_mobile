package com.example.responsi1mobileh1d023091

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.responsi1mobileh1d023091.databinding.ActivityCoachBinding
import com.example.responsi1mobileh1d023091.viewmodel.MainViewModel

class Coach : AppCompatActivity() {

    private lateinit var binding: ActivityCoachBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCoachBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.fetchTeam(16)

        viewModel.team.observe(this) { team ->
            binding.tvCoachName.text = team.coach?.name ?: "-"
            binding.tvCoachNation.text = team.coach?.nationality ?: "-"
            binding.tvCoachBirth.text = team.coach?.dateOfBirth ?: "-"
        }

    }
}