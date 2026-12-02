package weatherListView.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import weatherListView.domain.models.Region
import weatherListView.domain.interfaces.IDeleteCoordinatesUseCase
import weatherListView.domain.interfaces.IFetchLocationWeatherUseCase
import weatherListView.domain.interfaces.IFetchLocationsUseCase
import weatherListView.domain.interfaces.IInsertCoordinatesUseCase
import weatherListView.domain.interfaces.ILoadCoordinatesUseCase
import weatherListView.domain.models.CoordinatesDomain
import weatherListView.domain.models.LocationWeather
import java.util.Collections.emptyList
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class)
@HiltViewModel
class WeatherListViewModel @Inject constructor(
    private val locationListUseCase: IFetchLocationsUseCase,
    private val insertCoordinatesUseCase: IInsertCoordinatesUseCase,
    private val loadCoordinatesUseCase: ILoadCoordinatesUseCase,
    private val deleteCoordinatesUseCase: IDeleteCoordinatesUseCase,
    private val fetchLocationWeatherUseCase: IFetchLocationWeatherUseCase
) : ViewModel() {

    private val searchLocationQuery = MutableSharedFlow<String>()
    private val _state = MutableSharedFlow<WeatherListViewUIState>()

    private var locations: List<Region> = emptyList()
    private var locationWeather: MutableList<LocationWeather> = emptyList()

    val state = _state.asSharedFlow()

    init {
        bindings()
    }

    fun setSearchBarText(query: String) {
        viewModelScope.launch {
            if (query.isEmpty()) {
                _state.emit(WeatherListViewUIState.LocationsFetched(emptyList()))
            } else {
                searchLocationQuery.emit(query)
            }
        }
    }

    fun refreshData() {
        loadLocations()
    }

    fun selectWeatherListItemAt(index: Int): LocationWeather {
        return locationWeather[index]
    }

    fun selectLocationAt(index: Int) {
        val item = locations[index]
        val data = CoordinatesDomain(
            lon = item.lon,
            lat = item.lat,
        )

        viewModelScope.launch {
            insertCoordinatesUseCase.insert(data)
                .onSuccess {
                    Log.i("WeatherListViewModel.", "Insertion in data base is successful.")
                }.onFailure { error ->
                    val message = error.localizedMessage ?: "Unknow error"

                    Log.e("WeatherListViewModel. Insertion in data base error:", message)

                    _state.emit(WeatherListViewUIState.Error(message))
                }
        }
    }

    fun deleteItemAt(index: Int) {
        val item = locationWeather[index]

        viewModelScope.launch {
            deleteCoordinatesUseCase.delete(item.coordinates)
                .onSuccess {
                    Log.i("WeatherListViewModel.", "Deletion from data base is successful.")

                    locationWeather.removeAt(index)
                }.onFailure { error ->
                    val message = error.localizedMessage ?: "Unknow error"

                    Log.e("WeatherListViewModel. Deletion from data base error:", message)

                    _state.emit(WeatherListViewUIState.Error(message))
                }
        }
    }

    private fun bindings() {
        viewModelScope.launch {
            searchLocationQuery
                .debounce(300.milliseconds)
                .map { it.trim() }
                .distinctUntilChanged()
                .collect { query ->
                    fetchLocations(query)
                }
        }
    }
    
    fun loadLocations() {
        viewModelScope.launch {
            loadCoordinatesUseCase.loadLocations()
                .collect { item ->
                    fetchLocationWeather(item)
                }
        }
    }

    private suspend fun fetchLocationWeather(coordinates: List<CoordinatesDomain>) {
        _state.emit(WeatherListViewUIState.weatherLoading)

        fetchLocationWeatherUseCase.fetchLocationWeather(coordinates)
            .onSuccess { items ->
                locationWeather = items.toMutableList()

                Log.i("WeatherListViewModel.", "Location weather list has been fetched successful.")

                _state.emit(WeatherListViewUIState.LocationWeatherFetched(locationWeather))
            }.onFailure { error ->
                val message = error.localizedMessage ?: "Unknown error"

                Log.i("WeatherListViewModel.", "Fetching location weather with error: ${message}.")

                _state.emit(WeatherListViewUIState.Error(message))
            }
    }

    private suspend fun fetchLocations(query: String) {
        _state.emit(WeatherListViewUIState.locationLoading)

        locationListUseCase.fetchLocation(query)
            .onSuccess { locations ->
                this.locations = locations

                _state.emit(WeatherListViewUIState.LocationsFetched(locations))
            }.onFailure { error ->
                val err = error.localizedMessage ?: "Unknown error."

                Log.e("WeatherListViewModel. Fetch location api error:", err)

                _state.emit(WeatherListViewUIState.Error(err))
            }
    }

}