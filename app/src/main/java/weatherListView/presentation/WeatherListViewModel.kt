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
import weatherListView.domain.Region
import weatherListView.domain.interfaces.IFetchLocationsUseCase
import weatherListView.domain.interfaces.IInsertCoordinatesUseCase
import weatherListView.domain.interfaces.ILoadCoordinatesUseCase
import weatherListView.domain.models.LocationWeather
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class)
@HiltViewModel
class WeatherListViewModel @Inject constructor(
    private val locationListUseCase: IFetchLocationsUseCase,
    private val insertCoordinatesUseCase: IInsertCoordinatesUseCase,
    private val loadCoordinatesUseCase: ILoadCoordinatesUseCase
) : ViewModel() {

    private val searchLocationQuery = MutableSharedFlow<String>()
    private val _state = MutableSharedFlow<WeatherListViewUIState>()

    private var locations: List<Region> = emptyList()
    private var locationWeather: List<LocationWeather> = emptyList()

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

    fun selectLocationAt(index: Int) {
        val item = locations[index]

        viewModelScope.launch {
            insertCoordinatesUseCase.insert(item)
                .onSuccess {
                    Log.i("WeatherListViewModel.", "Insertion in data base is successful.")
                }.onFailure { error ->
                    val message = error.localizedMessage ?: "Unknow error"
                    Log.e("WeatherListViewModel. Insertion in data base error:", message)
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

        viewModelScope.launch {
            loadCoordinatesUseCase.loadLocations()
                .collect { item ->
                    locationWeather = item.map { LocationWeather(
                        temperature = "Test",
                        location = "Test",
                        coordinates = it
                    ) }

                    _state.emit(WeatherListViewUIState.LocationWeatherFetched(locationWeather))
                }
        }
    }

    private suspend fun fetchLocations(query: String) {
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