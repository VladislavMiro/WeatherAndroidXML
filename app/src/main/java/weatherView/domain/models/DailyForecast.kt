package weatherView.domain.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DailyForecast(
    val time: String,
    val temp: String,
    val icon: String?
) : Parcelable
