package weatherView.domain.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class WeekForecast(
    val day: String,
    val icon: String?,
    val condition: String,
    val temperature: String
) : Parcelable
