package weatherView.domain.interfaces

import weatherView.domain.models.Weather

interface IWeatherApiUseCase {
    suspend fun getWeather(): Result<Weather>
}