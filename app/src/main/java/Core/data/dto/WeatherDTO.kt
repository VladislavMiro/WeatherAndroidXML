package Core.data.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherDTO(

    @SerializedName("location")
    val location: RegionDTO,

    @SerializedName("current")
    val current: CurrentWeatherDTO,
    val forecast: ForecastDTO
)
