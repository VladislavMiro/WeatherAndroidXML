package weatherView.domain.models

import com.example.mainView.R

enum class AirConditionItems {
    FeelsLike,
    Wind,
    ChanceOfRain,
    UVIndex;

    fun getStringResourceID(): Int = when (this) {
        FeelsLike -> R.string.feels_like
        Wind -> R.string.wind
        ChanceOfRain -> R.string.chance_of_rain
        UVIndex ->R.string.uv_index
    }

    fun getIconResourceID(): Int = when (this) {
        FeelsLike -> R.drawable.temperature
        Wind -> R.drawable.wind
        ChanceOfRain -> R.drawable.water
        UVIndex -> R.drawable.sun
    }

    fun getSymbolResourceID(): Int = when (this) {
        FeelsLike -> Symbols.celsius.getStringID()
        Wind -> Symbols.metresPerSecond.getStringID()
        ChanceOfRain -> Symbols.precent.getStringID()
        UVIndex -> 0
    }


}