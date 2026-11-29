package weatherView.domain.models

data class Weather(
    val current: CurrentWeather,
    val dailyForecast: List<DailyForecast>,
    val weekForecast: List<WeekForecast>,
    val airCondition: List<AirCondition>
)