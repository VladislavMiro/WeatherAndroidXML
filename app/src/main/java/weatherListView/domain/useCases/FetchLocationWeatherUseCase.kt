package weatherListView.domain.useCases

import Core.data.IWeatherAPIService
import weatherListView.domain.interfaces.IFetchLocationWeatherUseCase
import weatherListView.domain.interfaces.ILocationWeatherAPIRepository
import weatherListView.domain.models.CoordinatesDomain
import weatherListView.domain.models.LocationWeather
import javax.inject.Inject

class FetchLocationWeatherUseCase @Inject constructor(
    private val networkServiceRepository: ILocationWeatherAPIRepository
) : IFetchLocationWeatherUseCase {

    override suspend fun fetchLocationWeather(coordinates: List<CoordinatesDomain>): Result<List<LocationWeather>> {
        return networkServiceRepository.fetchLocationWeather(coordinates)
    }

}