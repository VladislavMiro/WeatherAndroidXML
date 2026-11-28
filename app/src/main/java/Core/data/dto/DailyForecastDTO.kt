package Core.data.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class DailyForecastDTO(
    @SerializedName("time")
    val time: String,

    @SerializedName("temp_c")
    val temp: Float,

    @SerializedName("is_day")
    val isDay: Int,

    @SerializedName("condition")
    val condition: ConditionDTO
)
