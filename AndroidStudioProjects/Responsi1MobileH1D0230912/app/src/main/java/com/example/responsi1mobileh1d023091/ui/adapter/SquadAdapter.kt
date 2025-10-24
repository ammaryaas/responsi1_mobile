package com.example.responsi1mobileh1d023091.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.responsi1mobileh1d023091.R
import com.example.responsi1mobileh1d023091.Squad
import com.example.responsi1mobileh1d023091.data.model.PlayerDoc
import com.example.responsi1mobileh1d023091.databinding.ItemSquadBinding

class SquadAdapter(private var squadList: List<PlayerDoc>, private  val onSquadClickListener: onSquadClickListener) :
    RecyclerView.Adapter<SquadAdapter.SquadViewHolder>() {

    inner class SquadViewHolder(private val binding: ItemSquadBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: PlayerDoc) {
            binding.tvPlayerName.text = item.name ?: "-"
            binding.tvPlayerNation.text = item.nationality ?: "-"
            val color = ContextCompat.getColor(binding.root.context, positionColor(item.position))
            binding.playerCard.setBackgroundColor(color)

            binding.root.setOnClickListener {
                onSquadClickListener.onSquadClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SquadViewHolder {
        val binding = ItemSquadBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SquadViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SquadViewHolder, position: Int) {
        holder.bind(squadList[position])
    }

    override fun getItemCount() = squadList.size

    private fun positionColor(position: String?): Int {
        return when {
            position?.contains("Goalkeeper", ignoreCase = true) == true -> R.color.goalkeeper
            position?.contains("Defender", ignoreCase = true) == true ||
                    position?.contains("Left-Back", ignoreCase = true) == true ||
                    position?.contains("Centre-Back", ignoreCase = true) == true ||
                    position?.contains("Right-Back", ignoreCase = true) == true ||
                    position?.contains("Defence", ignoreCase = true) == true -> R.color.defender
            position?.contains("Midfielder", ignoreCase = true) == true ||
                    position?.contains("Attacking Midfield", ignoreCase = true) == true ||
                    position?.contains("Central Midfield", ignoreCase = true) == true ||
                    position?.contains("Defensive Midfield", ignoreCase = true) == true ||
                    position?.contains("Midfield", ignoreCase = true) == true -> R.color.midfielder
            position?.contains("Forward", ignoreCase = true) == true ||
                    position?.contains("Offence", ignoreCase = true) == true ||
                    position?.contains("Right Winger", ignoreCase = true) == true ||
                    position?.contains("Center-Forward", ignoreCase = true) == true ||
                    position?.contains("Left Winger", ignoreCase = true) == true -> R.color.offencer
            else -> R.color.white
        }
    }

    fun setData(newSquad: List<PlayerDoc>) {
        squadList = newSquad
        notifyDataSetChanged()
    }
}

interface onSquadClickListener {
    fun onSquadClick(squad: PlayerDoc)
}
