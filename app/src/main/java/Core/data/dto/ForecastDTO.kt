package Core.data.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class ForecastDTO(
    @SerializedName("forecastday")
    val forecastDay: List<ForecastDayDTO>
)
