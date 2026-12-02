package weatherView.domain.useCases

import Core.data.IWeatherAPIService
import Core.data.dto.WeatherDTO
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import weatherView.domain.interfaces.ILocationServiceRepository
import weatherView.domain.interfaces.IWeatherApiRepository
import weatherView.domain.interfaces.IWeatherApiUseCase
import weatherView.domain.models.Weather
import javax.inject.Inject
import javax.inject.Singleton

class WeatherApiUseCase @Inject constructor(
    private val weatherApiRepository: IWeatherApiRepository,
    private val locationServiceRepository: ILocationServiceRepository
) : IWeatherApiUseCase {

    override suspend fun getWeather(latitude: Float?, longitude: Float?): Result<Weather> {

        if (latitude != null && longitude != null) {
            return weatherApiRepository.getWeather(
                latitude = latitude.toDouble(),
                longitude = longitude.toDouble())
        }

        val coordinates = locationServiceRepository.getLocation().getOrElse { error ->
            return Result.failure(error)
        }

        return weatherApiRepository.getWeather(
            latitude = coordinates.latitude,
            longitude = coordinates.longitude
        )

    }

}