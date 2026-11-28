package weatherView.domain.models

import android.graphics.drawable.Drawable

data class WeekForecast(
    val day: String,
    val icon: String?,
    val condition: String,
    val temperature: String
)
