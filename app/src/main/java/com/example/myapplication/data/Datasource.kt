package com.example.myapplication.data

import com.example.myapplication.R
import com.example.myapplication.model.Affirmation

class Datasource {

  fun loadSources(): List<Affirmation> {
      return listOf(
          Affirmation(
              R.drawable.ph1, R.string.desc_green_white_fluid_art
          ),
          Affirmation(
              R.drawable.ph2, R.string.desc_museum_horse_painting
          ),
          Affirmation(
              R.drawable.ph3, R.string.desc_colorful_swirl_fluid_art
          ),
          Affirmation(
              R.drawable.ph4, R.string.desc_abstract_brush_strokes
          ),
          Affirmation(
              R.drawable.ph5, R.string.desc_colorful_swirl_fluid_art
          ),
          Affirmation(
              R.drawable.ph6, R.string.desc_abstract_brush_strokes
          ),
      )

  }
}