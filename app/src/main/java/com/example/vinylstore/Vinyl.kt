package com.example.vinylstore

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Vinyl(
    val id: Int,
    val title: String,
    val artist: String,
    val price: Double
) : Parcelable