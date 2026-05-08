package com.example.a30days.data

import com.example.a30days.R
import com.example.a30days.R.drawable
import com.example.a30days.R.string
import com.example.a30days.model.WellnessData

object Wellness {
    val wellnessData = listOf<WellnessData>(
        WellnessData(1, string.title1, string.description1, drawable.image1),
        WellnessData(2, string.title2, string.description2, drawable.image2),
        WellnessData(3, string.title3, string.description3, drawable.image3),
        WellnessData(4, string.title4, string.description4, drawable.image4),
        WellnessData(5, string.title5, string.description5, drawable.image5)
    )
}