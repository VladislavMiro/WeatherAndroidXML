package weatherListView.presentation

import android.location.Location
import weatherListView.domain.Region
import weatherListView.domain.models.LocationWeather

sealed interface WeatherListViewUIState {
    object Loading : WeatherListViewUIState
    data class LocationsFetched(val locations: List<Region>) : WeatherListViewUIState
    data class LocationWeatherFetched(val data: List<LocationWeather>) : WeatherListViewUIState
    data class Error(val message: String) : WeatherListViewUIState
}