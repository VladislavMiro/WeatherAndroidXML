package Core.data.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class ConditionDTO(
    @SerializedName("text")
    val text: String,

    @SerializedName("icon")
    val icon: String
)
