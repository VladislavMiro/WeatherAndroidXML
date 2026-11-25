package weatherView.domain.models

data class Weather(
    val location: Region,
    val current: CurrentWeather,
    val dailyForecast: List<DailyForecast>
)