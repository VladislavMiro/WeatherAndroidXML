package weatherView.domain.models

data class WeekForecast(
    val day: String,
    val icon: String?,
    val condition: String,
    val temperature: String
)
