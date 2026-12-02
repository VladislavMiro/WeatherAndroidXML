package weatherView.domain.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class CurrentWeather(
    val icon: String?,
    val temp: String,
    val condition: String,
    var location: String
) : Parcelable
