    package com.example.responsi1mobileh1d023091

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.responsi1mobileh1d023091.data.model.PlayerDoc
import com.example.responsi1mobileh1d023091.databinding.ActivitySquadBinding
import com.example.responsi1mobileh1d023091.ui.adapter.SquadAdapter
import com.example.responsi1mobileh1d023091.ui.adapter.onSquadClickListener
import com.example.responsi1mobileh1d023091.ui.fragment.PlayerDetailFragment
import com.example.responsi1mobileh1d023091.viewmodel.MainViewModel

    class Squad : AppCompatActivity(), onSquadClickListener {

    private lateinit var binding: ActivitySquadBinding
    private val viewModel: MainViewModel by viewModels()
    private val  adapter = SquadAdapter(emptyList(), this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySquadBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        viewModel.team.observe(this) {
            adapter.setData(it.squad)
        }

        viewModel.fetchTeam(16)
    }

        override fun onSquadClick(squad: PlayerDoc) {
            val bottomSheet = PlayerDetailFragment(
                name = squad.name ?: "-",
                birth = squad.dateOfBirth ?: "-",
                nation = squad.nationality ?: "-",
                position = squad.position ?: "-"
            )
            bottomSheet.show(supportFragmentManager, "PlayerDetailFragment")
        }
    }