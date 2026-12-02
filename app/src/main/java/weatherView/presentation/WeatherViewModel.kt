package weatherView.presentation

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import weatherView.domain.interfaces.IWeatherApiUseCase
import weatherView.domain.models.Weather
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val weatherApiUseCase: IWeatherApiUseCase,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableSharedFlow<WeatherViewUIState>()
    val state = _state.asSharedFlow()
    var data: Weather? = null

    fun requestData() {
        viewModelScope.launch(Dispatchers.IO) {

            val longitude: Float? = savedStateHandle.get<Float>("longitude")?.takeIf {
                Log.i("WeatherViewModel.","long = ${it}")
                it != 9999.0F  }
            val latitude: Float? = savedStateHandle.get<Float>("latitude")?.takeIf {
                Log.i("WeatherViewModel.","lat = ${it}")
                it != 9999.0F
            }

            Log.i("WeatherViewModel.","long = ${longitude}, lat = ${latitude}")

            _state.emit(WeatherViewUIState.Loading)

            weatherApiUseCase.getWeather(latitude, longitude)
                .onSuccess { response ->
                    data = response
                    _state.emit(WeatherViewUIState.LoadingSuccess(response))
                }.onFailure { error ->
                    _state.emit(WeatherViewUIState.Error(error.message.toString()))
                }

        }
    }

}