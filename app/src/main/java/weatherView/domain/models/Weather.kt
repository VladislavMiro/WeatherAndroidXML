package weatherView.domain.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Weather(
    val current: CurrentWeather,
    val dailyForecast: List<DailyForecast>,
    val weekForecast: List<WeekForecast>,
    val airCondition: List<AirCondition>
) : Parcelable