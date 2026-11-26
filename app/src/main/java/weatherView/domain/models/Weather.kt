package weatherView.domain.models

import weatherView.presentation.uiElements.WeekForecastView

data class Weather(
    val location: Region,
    val current: CurrentWeather,
    val dailyForecast: List<DailyForecast>,
    val weekForecast: List<WeekForecast>
)