package weatherView.data.repositories

import Core.data.IWeatherAPIService
import android.util.Log
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import weatherView.data.mappers.WeatherMapper
import weatherView.domain.interfaces.IWeatherApiRepository
import weatherView.domain.models.Weather
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WeatherApiRepository @Inject constructor(
    private val networkService: IWeatherAPIService,
    private val mapper: WeatherMapper
) : IWeatherApiRepository {

    override suspend fun getWeather(latitude: Double, longitude: Double): Result<Weather> {
        val coordinates = "$latitude, $longitude"

        return withContext(Dispatchers.IO) {
            try {
                val data = networkService.getWeather(coordinates)

                val mappedDara = mapper.mapToDomain(data)

                Result.success(mappedDara)
            } catch (cancelException: CancellationException) {
                throw  cancelException
            } catch (error: Exception) {
                Result.failure(error)
            }
        }
    }

}