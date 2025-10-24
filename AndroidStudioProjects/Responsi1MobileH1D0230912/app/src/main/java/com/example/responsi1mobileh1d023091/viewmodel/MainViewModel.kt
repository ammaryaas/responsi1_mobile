package com.example.responsi1mobileh1d023091.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.responsi1mobileh1d023091.data.model.CoachDoc
import com.example.responsi1mobileh1d023091.data.model.TeamResponse
import com.example.responsi1mobileh1d023091.data.network.RetrofitInstance
import kotlinx.coroutines.launch
import retrofit2.http.Query
import kotlin.math.log

class MainViewModel : ViewModel() {

    private val _team = MutableLiveData<TeamResponse>()
    val team: LiveData<TeamResponse> = _team

    fun fetchTeam(teamId: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getTeam(teamId)
                if (response.isSuccessful) {
                    _team.value = response.body()
                    Log.d("SUCCESS_GET_DATA", "${response.body()}")
                } else {
                    Log.e("API_ERROR", "${response.code()} ${response.message()}")
                }
            } catch (e: Exception) {
                Log.e("API_EXCEPTION", e.localizedMessage ?: "Unknown Error")
            }
        }
    }
}


