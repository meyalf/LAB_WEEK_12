package com.example.test_lab_week_12

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.test_lab_week_12.model.Movie
import com.example.test_lab_week_12.api.MovieService

class MovieRepository(private val movieService: MovieService) {

    private val apiKey = "7a03f58dae421f6a303528fc54fbec65"

    private val movieLiveData = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>>
        get() = movieLiveData

    private val errorLiveData = MutableLiveData<String>()
    val error: LiveData<String>
        get() = errorLiveData

    suspend fun fetchMovies() {
        Log.d("MovieRepository", "Fetching movies with API key")
        try {
            val popularMovies = movieService.getPopularMovies(apiKey)
            Log.d("MovieRepository", "API response: ${popularMovies.results.size} movies")
            movieLiveData.postValue(popularMovies.results)
        } catch (exception: Exception) {
            Log.e("MovieRepository", "Error fetching: ${exception.message}", exception)
            errorLiveData.postValue("An error occurred: ${exception.message}")
        }
    }
}