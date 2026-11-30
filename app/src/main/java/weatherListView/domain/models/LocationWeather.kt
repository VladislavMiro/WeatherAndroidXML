package weatherListView.domain.models

data class LocationWeather(
    val temperature: String,
    val location: String,
    val coordinates: CoordinatesDomain
)
