package Core.data

import Core.data.dto.WeatherDTO
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import java.util.Locale

interface IWeatherAPIService {

    @GET("forecast.json?days=7&aqi=no&alerts=no")
    suspend fun getWeather(
        @Query("q") coordinates: String,
    ): WeatherDTO

}