package Core.data.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class DayWeatherDTO(
    @SerializedName("maxtemp_c")
    val maxTemp: Float,

    @SerializedName("mintemp_c")
    val minTemp: Float,

    @SerializedName("daily_will_it_rain")
    val chanceOfRain: Int,

    @SerializedName("daily_chance_of_snow")
    val chanceOfShow: Int,

    @SerializedName("condition")
    val condition: ConditionDTO
)
