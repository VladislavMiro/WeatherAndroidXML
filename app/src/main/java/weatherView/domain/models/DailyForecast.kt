package weatherView.domain.models

import android.graphics.drawable.Drawable

data class DailyForecast(
    val time: String,
    val temp: String,
    val icon: Drawable?
)
