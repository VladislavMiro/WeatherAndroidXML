package weatherView.domain.models

data class Forecast(
    val date: String,
    val hour: List<DailyForecast>,
    val day: DayWeather
)
