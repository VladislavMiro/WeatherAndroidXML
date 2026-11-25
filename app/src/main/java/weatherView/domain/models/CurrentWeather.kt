package weatherView.domain.models

import android.graphics.drawable.Drawable

data class CurrentWeather(
    val icon: Drawable?,
    val temp: String,
    val condition: String,
    var location: String
)
