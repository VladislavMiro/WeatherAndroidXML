package weatherView.domain.interfaces

import Core.data.dto.WeatherDTO
import weatherView.domain.models.Weather

interface IWeatherApiUseCase {
    suspend fun getWeather(): Result<Weather>
}