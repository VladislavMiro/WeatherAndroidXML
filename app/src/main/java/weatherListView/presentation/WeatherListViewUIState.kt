package weatherListView.presentation

import weatherListView.domain.models.Region
import weatherListView.domain.models.LocationWeather

sealed interface WeatherListViewUIState {
    object locationLoading : WeatherListViewUIState
    object weatherLoading : WeatherListViewUIState
    data class LocationsFetched(val locations: List<Region>) : WeatherListViewUIState
    data class LocationWeatherFetched(val data: List<LocationWeather>) : WeatherListViewUIState
    data class Error(val message: String) : WeatherListViewUIState
}