package weatherListView.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import weatherListView.domain.Region
import weatherListView.domain.interfaces.IFetchLocationsUseCase
import weatherView.presentation.WeatherViewUIState
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class)
@HiltViewModel
class WeatherListViewModel @Inject constructor(
    private val locationListUseCase: IFetchLocationsUseCase
) : ViewModel() {

    private val searchLocationQuery = MutableSharedFlow<String>()
    private val _state = MutableSharedFlow<WeatherListViewUIState>()

    private var locations: List<Region> = emptyList()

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
        Log.i("WeatherListViewModel. Location selected:", item.toString())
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