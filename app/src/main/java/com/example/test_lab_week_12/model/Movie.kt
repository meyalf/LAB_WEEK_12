package com.example.test_lab_week_12.model

import android.os.Parcelable
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

@Parcelize
@JsonClass(generateAdapter = true)
data class Movie(
    val adult: Boolean = false,
    val backdrop_path: String? = null,
    val id: Int = 0,
    @field:Json(name = "original_language")
    val originalLanguage: String? = null,
    @field:Json(name = "original_title")
    val originalTitle: String? = null,
    val overview: String? = null,
    val popularity: Float = 0f,
    @field:Json(name = "poster_path")
    val poster_path: String? = null,
    @field:Json(name = "release_date")
    val release_date: String? = null,
    val title: String? = null,
    val video: Boolean = false,
    @field:Json(name = "vote_average")
    val voteAverage: Float = 0f,
    @field:Json(name = "vote_count")
    val voteCount: Int = 0
) : Parcelable