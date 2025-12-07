package com.example.test_lab_week_12

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_lab_week_12.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MovieViewModel(private val movieRepository: MovieRepository) : ViewModel() {

    init {
        Log.d("MovieViewModel", "ViewModel initialized")
        fetchPopularMovies()
    }

    val popularMovies: LiveData<List<Movie>>
        get() = movieRepository.movies

    val error: LiveData<String>
        get() = movieRepository.error

    private fun fetchPopularMovies() {
        Log.d("MovieViewModel", "Starting to fetch movies...")
        viewModelScope.launch(Dispatchers.IO) {
            try {
                movieRepository.fetchMovies()
                Log.d("MovieViewModel", "Fetch movies completed")
            } catch (e: Exception) {
                Log.e("MovieViewModel", "Error: ${e.message}", e)
            }
        }
    }
}