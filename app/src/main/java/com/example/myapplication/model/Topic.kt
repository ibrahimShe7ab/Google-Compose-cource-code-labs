package com.example.myapplication.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Topic(
    @StringRes val textId: Int,
    val count: Int,
    @DrawableRes val imgId: Int,
)
