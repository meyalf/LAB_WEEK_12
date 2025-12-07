package com.example.test_lab_week_12

import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.test_lab_week_12.model.Movie

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Movie Details"

        val movie = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("movie", Movie::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Movie>("movie")
        }

        Log.d("DetailsActivity", "Movie received: ${movie?.title}")

        if (movie != null) {
            val titleTextView = findViewById<TextView>(R.id.detail_title)
            val yearTextView = findViewById<TextView>(R.id.detail_year)
            val overviewTextView = findViewById<TextView>(R.id.detail_overview)
            val posterImageView = findViewById<ImageView>(R.id.detail_poster)

            titleTextView.text = movie.title ?: "No Title"
            yearTextView.text = movie.release_date?.take(4) ?: "N/A"
            overviewTextView.text = movie.overview ?: "No overview available"

            val imageUrl = "https://image.tmdb.org/t/p/w342/"
            val posterUrl = "$imageUrl${movie.poster_path}"

            Log.d("DetailsActivity", "Poster URL: $posterUrl")

            Glide.with(this)
                .load(posterUrl)
                .placeholder(R.mipmap.ic_launcher)
                .error(R.mipmap.ic_launcher)
                .into(posterImageView)
        } else {
            Log.e("DetailsActivity", "Movie is NULL!")
            findViewById<TextView>(R.id.detail_title).text = "Error: No movie data"
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}