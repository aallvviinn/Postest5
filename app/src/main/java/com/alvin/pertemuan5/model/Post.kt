package com.alvin.pertemuan5.model

import android.os.Parcelable
import com.alvin.pertemuan5.R
import kotlinx.android.parcel.Parcelize

@Parcelize
data class Post(
    val username: String,
    val caption: String,
    val imageUri: String?,
    val profileResId: Int = R.drawable.ic_person
) : Parcelable
