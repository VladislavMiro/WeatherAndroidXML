package weatherView.domain.models

data class Weather(
    val location: Region,
    val current: CurrentWeather,
    val forecast: List<Forecast>
)