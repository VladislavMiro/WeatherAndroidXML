package weatherView.domain.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class AirCondition(
    val title: AirConditionItems,
    val data: String
) : Parcelable
