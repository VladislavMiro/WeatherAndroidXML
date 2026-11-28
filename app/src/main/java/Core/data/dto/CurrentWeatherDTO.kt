package Core.data.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class CurrentWeatherDTO(
    @SerializedName("temp_c")
    val temp: Float,

    @SerializedName("is_day")
    val isDay: Int,

    @SerializedName("condition")
    val condition: ConditionDTO,

    @SerializedName("wind_kph")
    val wind: Float,

    @SerializedName("humidity")
    val humidity: Int,

    @SerializedName("cloud")
    val cloud: Int,

    @SerializedName("feelslike_c")
    val feelsLikeC: Float,

    @SerializedName("vis_km")
    val visKm: Float,

    @SerializedName("uv")
    val uv: Float,

    @SerializedName("precip_mm")
    val precip: Float,

    @SerializedName("pressure_mb")
    val pressure: Float,

    @SerializedName("gust_kph")
    val gust: Float
)
