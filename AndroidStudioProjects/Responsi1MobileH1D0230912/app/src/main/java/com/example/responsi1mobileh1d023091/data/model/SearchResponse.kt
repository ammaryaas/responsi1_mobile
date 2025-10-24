package com.example.responsi1mobileh1d023091.data.model

data class TeamResponse(
    val id: Int?,
    val name: String?,
    val shortName: String?,
    val tla: String?,
    val crest: String?,
    val coach: CoachDoc?,
    val squad: List<PlayerDoc>
)

data class CoachDoc(
    val id: Int?,
    val name: String?,
    val nationality: String?,
    val dateOfBirth: String?
)

data class PlayerDoc(
    val id: Int?,
    val name: String?,
    val position: String?,
    val nationality: String?,
    val dateOfBirth: String?
)

