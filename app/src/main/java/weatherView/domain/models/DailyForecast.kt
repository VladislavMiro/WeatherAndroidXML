package weatherView.domain.models

data class DailyForecast(
    val time: String,
    val temp: String,
    val isDay: Boolean,
    val condition: Condition,
)
