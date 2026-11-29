package weatherView.domain.interfaces

import weatherView.domain.models.Weather

interface IWeatherApiRepository {
    suspend fun getWeather(latitude: Double, longitude: Double): Result<Weather>
}