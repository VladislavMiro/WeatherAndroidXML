package weatherListView.presentation

import android.location.Location
import weatherListView.domain.Region

sealed interface WeatherListViewUIState {
    object Loading : WeatherListViewUIState
    data class LocationsFetched(val locations: List<Region>) : WeatherListViewUIState
    data class Error(val message: String) : WeatherListViewUIState
}