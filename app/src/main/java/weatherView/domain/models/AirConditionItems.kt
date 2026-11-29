package weatherView.domain.models

import com.example.mainView.R

enum class AirConditionItems {
    FeelsLike,
    Wind,
    ChanceOfRain,
    UVIndex,
    MinTemperature,
    MaxTemperature,
    ChanceOfSnow,
    Humidity,
    Visibility,
    Precipitation,
    Pressure,
    Gust;

    fun getStringResourceID(): Int = when (this) {
        FeelsLike -> R.string.feels_like
        Wind -> R.string.wind
        ChanceOfRain -> R.string.chance_of_rain
        UVIndex ->R.string.uv_index
        MinTemperature -> R.string.min_temp
        MaxTemperature -> R.string.max_temp
        ChanceOfSnow -> R.string.chance_of_snow
        Humidity -> R.string.humidity
        Visibility -> R.string.visibility
        Precipitation -> R.string.precipitation
        Pressure -> R.string.pressure
        Gust -> R.string.gust
    }

    fun getIconResourceID(): Int = when (this) {
        FeelsLike -> R.drawable.temperature
        Wind -> R.drawable.wind
        ChanceOfRain -> R.drawable.umbrella
        UVIndex -> R.drawable.sun
        MinTemperature -> R.drawable.temperature
        MaxTemperature -> R.drawable.temperature
        ChanceOfSnow -> R.drawable.snow
        Humidity -> R.drawable.water
        Visibility -> R.drawable.eye
        Precipitation -> R.drawable.grain
        Pressure -> R.drawable.compress
        Gust -> R.drawable.gust
    }

}