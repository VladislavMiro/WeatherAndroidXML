package weatherListView.domain.interfaces

import weatherListView.domain.models.CoordinatesDomain
import weatherListView.domain.models.LocationWeather

interface ILocationWeatherAPIRepository {
    suspend fun fetchLocationWeather(coordinates: List<CoordinatesDomain>): Result<List<LocationWeather>>
}