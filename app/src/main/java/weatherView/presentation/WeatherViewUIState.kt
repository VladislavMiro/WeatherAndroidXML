package weatherView.presentation

import weatherView.domain.models.Weather

sealed interface WeatherViewUIState {
    data object Loading : WeatherViewUIState
    data class LoadingSuccess(val data: Weather) : WeatherViewUIState
    data class Error(val message: String) : WeatherViewUIState
}