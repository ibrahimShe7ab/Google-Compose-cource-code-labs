package com.example.myapplication.data

import com.example.myapplication.R
import com.example.myapplication.model.SuperHero

object Datasource {

    val loadTopics = listOf(
        SuperHero(
            R.string.hero1,
            R.string.description1,
            R.drawable.android_superhero1
        ),
        SuperHero(
            R.string.hero2,
            R.string.description2,
            R.drawable.android_superhero2
        ),
        SuperHero(
            R.string.hero3,
            R.string.description3,
            R.drawable.android_superhero3
        ),
        SuperHero(
            R.string.hero4,
            R.string.description4,
            R.drawable.android_superhero4
        ),
        SuperHero(
            R.string.hero5,
            R.string.description5,
            R.drawable.android_superhero5
        ),
        SuperHero(
            R.string.hero6,
            R.string.description6,
            R.drawable.android_superhero6
        )
    )
}