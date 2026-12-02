package weatherView.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import weatherView.domain.models.Weather
import javax.inject.Inject

@HiltViewModel
class AirConditionViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    var data: Weather? = null

    init {
        this.data = savedStateHandle["weather"]
    }

}