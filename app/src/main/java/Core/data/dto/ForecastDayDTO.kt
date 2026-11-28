package Core.data.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class ForecastDayDTO(
    @SerializedName("date")
    val date: String,

    @SerializedName("hour")
    val hour: List<DailyForecastDTO>,

    @SerializedName("day")
    val day: DayWeatherDTO
)
