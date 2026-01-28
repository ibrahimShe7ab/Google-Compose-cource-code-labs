package com.example.myapplication.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class SuperHero(
    @StringRes val textId: Int,
    @StringRes val subTextId: Int,
    @DrawableRes val imgId: Int,
)
