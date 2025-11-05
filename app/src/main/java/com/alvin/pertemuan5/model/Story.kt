package com.alvin.pertemuan5.model

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class Story(
    val username: String,
    val profileImage: Int
) : Parcelable
