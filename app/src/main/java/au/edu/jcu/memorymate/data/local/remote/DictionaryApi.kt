package au.edu.jcu.memorymate.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

data class WordResponse(
    val word: String,
    val meanings: List<Meaning>? = null
)

data class Meaning(
    val definitions: List<Definition>? = null
)

data class Definition(
    val definition: String? = null
)

interface DictionaryApi {
    @GET("api/v2/entries/en/{word}")
    suspend fun getWord(@Path("word") word: String): List<WordResponse>
}

object RetrofitClient {
    private const val BASE_URL = "https://api.dictionaryapi.dev/"

    val api: DictionaryApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DictionaryApi::class.java)
    }
}