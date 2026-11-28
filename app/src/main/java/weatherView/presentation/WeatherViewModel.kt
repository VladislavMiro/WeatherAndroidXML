package weatherView.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import weatherView.data.LocationService
import weatherView.domain.interfaces.ILocationService
import weatherView.domain.models.AirCondition
import weatherView.domain.models.AirConditionItems
import weatherView.domain.models.CurrentWeather
import weatherView.domain.models.DailyForecast
import weatherView.domain.models.Weather
import weatherView.domain.models.WeekForecast
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val locationService: ILocationService
) : ViewModel() {

    private val _state = MutableSharedFlow<WeatherViewUIState>()

    val state = _state.asSharedFlow()

    fun requestData() {
        viewModelScope.launch(Dispatchers.IO) {

            _state.emit(WeatherViewUIState.Loading)

            locationService.gerCurrentLocation()
                .onSuccess { coordinates ->
                    val data = withContext(Dispatchers.IO) {
                        Thread.sleep(5000)

                        val data = Weather(
                            current = CurrentWeather(
                                icon = null,
                                temp = "40",
                                condition = "Cloudy",
                                location = "Moscow"
                            ),
                            dailyForecast = listOf(
                                DailyForecast(time = "00:00", temp = "12", icon = null),
                                DailyForecast(time = "00:00", temp = "12", icon = null),
                                DailyForecast(time = "00:00", temp = "12", icon = null),
                                DailyForecast(time = "00:00", temp = "12", icon = null),
                                DailyForecast(time = "00:00", temp = "12", icon = null),
                                DailyForecast(time = "00:00", temp = "12", icon = null)
                            ),

                            weekForecast = listOf(
                                WeekForecast(day = "Monday", temperature = "13", icon = null, condition = "Cloudy"),
                                WeekForecast(day = "Tuesday", temperature = "13", icon = null, condition = "Rainy"),
                                WeekForecast(day = "Wednesday", temperature = "13", icon = null, condition = "Snowy"),
                                WeekForecast(day = "Thursday", temperature = "13", icon = null, condition = "Partly rainy"),
                                WeekForecast(day = "Friday", temperature = "13", icon = null, condition = "Cloudy"),
                                WeekForecast(day = "Saturday", temperature = "13", icon = null, condition = "Cloudy"),
                                WeekForecast(day = "Sunday", temperature = "13", icon = null, condition = "Cloudy")
                            ),

                            airCondition = listOf(
                                AirCondition(title = AirConditionItems.FeelsLike, data = "5"),
                                AirCondition(title = AirConditionItems.Wind, data = "5"),
                                AirCondition(title = AirConditionItems.ChanceOfRain, data = "5"),
                                AirCondition(title = AirConditionItems.UVIndex, data = "5"),
                            )
                        )

                        data
                    }

                    _state.emit(WeatherViewUIState.LoadingSuccess(data))
                }
                .onFailure { error ->
                    _state.emit(
                        WeatherViewUIState.Error(
                            error.localizedMessage ?: "Unknown error."
                        )
                    )
                }
        }
    }

}