Ammar Yassin<br>
H1D023091<br>
F => A<br>

pemanggilan API<br>
```
object RetrofitInstance {
    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("X-Auth-Token", "{APIToken}")
                .build()
            chain.proceed(request)
        }.build()

    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.football-data.org/v4/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    val api: FootballApi by lazy {
        retrofit.create(FootballApi::class.java)
    }
}
```
data dalam API dideklarasi dalam model<br>
```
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
```
dipanggil melalui view model & Ditampilkan di masing-masing halaman menggunakan view binding<br>
```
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
```

# Demo Aplikasi
![Responsi1_AmmarYassin](https://github.com/user-attachments/assets/8edd1295-6780-40f2-b9b9-2c328cecda52)


