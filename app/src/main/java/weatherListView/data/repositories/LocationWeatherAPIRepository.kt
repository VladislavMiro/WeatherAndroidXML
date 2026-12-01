package weatherListView.data.repositories

import Core.data.ILocationApiService
import Core.data.IWeatherAPIService
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import weatherListView.data.extensions.toWeatherListDomain
import weatherListView.domain.interfaces.ILocationWeatherAPIRepository
import weatherListView.domain.models.CoordinatesDomain
import weatherListView.domain.models.LocationWeather
import java.util.Collections.emptyList
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocationWeatherAPIRepository @Inject constructor(
    private val networkService: IWeatherAPIService
) : ILocationWeatherAPIRepository {

    override suspend fun fetchLocationWeather(coordinates: List<CoordinatesDomain>): Result<List<LocationWeather>> {
        return withContext(Dispatchers.IO) {
            try {
                val weatherList = coordinates.map { coordinates ->
                    async {
                        val coordinatesString = "${coordinates.lat}, ${coordinates.lon}"
                        val data = networkService.getWeather(coordinatesString)

                        data.toWeatherListDomain(coordinates)
                    }
                }.awaitAll()

                Result.success(weatherList)
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                Result.failure(error)
            }
        }
    }

}