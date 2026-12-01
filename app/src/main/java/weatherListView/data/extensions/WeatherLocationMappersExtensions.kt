package weatherListView.data.extensions

import Core.data.dto.WeatherDTO
import android.icu.text.MeasureFormat
import android.icu.text.NumberFormat
import android.icu.util.Measure
import android.icu.util.MeasureUnit
import weatherListView.data.dto.CoordinatesEntity
import weatherListView.domain.models.CoordinatesDomain
import weatherListView.domain.models.LocationWeather
import java.util.Locale
import kotlin.math.roundToInt

fun CoordinatesEntity.toDomain(): CoordinatesDomain {
    return CoordinatesDomain(
        id = this.id,
        lat = this.lat,
        lon = this.lon
    )
}

fun CoordinatesDomain.toEntity(): CoordinatesEntity {
    return CoordinatesEntity(
        id = this.id,
        lat = this.lat,
        lon = this.lon
    )
}

fun LocationWeather.toEntity(): CoordinatesEntity {
    return CoordinatesEntity(
        id = this.coordinates.id,
        lat = this.coordinates.lat,
        lon = this.coordinates.lon
    )
}

fun WeatherDTO.toWeatherListDomain(coordinates: CoordinatesDomain): LocationWeather {
    val locale = Locale.getDefault()
    val numberFormater = NumberFormat.getInstance(locale).apply {
        minimumFractionDigits = 0
    }

    val measureFormater = MeasureFormat.getInstance(
        locale,
        MeasureFormat.FormatWidth.SHORT,
        numberFormater
    )
    val measure = Measure(this.current.temp.roundToInt(), MeasureUnit.CELSIUS)
    val temp = measureFormater.formatMeasures(measure)

    return LocationWeather(
        temperature = temp,
        location = "${this.location.region}, ${this.location.country}",
        coordinates = coordinates
    )
}



