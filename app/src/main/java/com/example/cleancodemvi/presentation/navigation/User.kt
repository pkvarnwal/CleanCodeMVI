package com.example.cleancodemvi.presentation.navigation

import android.annotation.SuppressLint
import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@SuppressLint("ParcelCreator")
@Parcelize
data class User(val name: String, val age: Int) : Parcelable
