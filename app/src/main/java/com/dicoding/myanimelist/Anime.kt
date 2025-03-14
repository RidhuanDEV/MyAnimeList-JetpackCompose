package com.dicoding.myanimelist

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Anime(
    val id: String,
    val name: String,
    val genre: String,
    val photo: Int,
    val year: Int,
    val synopsis: String,
    val episodes: String
) : Parcelable
