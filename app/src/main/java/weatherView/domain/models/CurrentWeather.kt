package weatherView.domain.models

data class CurrentWeather(
    val icon: String?,
    val temp: String,
    val condition: String,
    var location: String
)
