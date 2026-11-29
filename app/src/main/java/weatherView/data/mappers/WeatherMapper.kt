package weatherView.data.mappers

import Core.data.dto.WeatherDTO
import android.icu.text.MeasureFormat
import android.icu.text.NumberFormat
import android.icu.util.Measure
import android.icu.util.MeasureUnit
import android.util.Log
import weatherView.domain.models.AirCondition
import weatherView.domain.models.AirConditionItems
import weatherView.domain.models.CurrentWeather
import weatherView.domain.models.DailyForecast
import weatherView.domain.models.Weather
import weatherView.domain.models.WeekForecast
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.roundToInt

class WeatherMapper @Inject constructor() {

    private var locale = Locale.getDefault()

    private var numberFormater = NumberFormat.getInstance(locale).apply {
        minimumFractionDigits = 0
    }

    private var measureFormater = MeasureFormat.getInstance(
        locale,
        MeasureFormat.FormatWidth.SHORT,
        numberFormater
    )

    fun mapToDomain(data: WeatherDTO): Weather {
        val currentWeather = mapCurrentWeather(data)
        val dailyForecast = mapDailyForecast(data)
        val weekForecast = mapWeekForecast(data)
        val airCondition = mapAirCondition(data)

        return Weather(
            current = currentWeather,
            dailyForecast = dailyForecast,
            weekForecast = weekForecast,
            airCondition = airCondition
        )
    }

    private fun mapCurrentWeather(data: WeatherDTO): CurrentWeather {
        val icon = formatIconName(data.current.condition.icon, data.current.isDay)
        val temp = formatTemperatureCelsius(data.current.temp)

        return CurrentWeather(
            icon = icon,
            temp = temp,
            condition = data.current.condition.text,
            location = data.location.region
        )
    }

    private fun mapDailyForecast(data: WeatherDTO): List<DailyForecast> {
        if (data.forecast.forecastDay.isEmpty()) return emptyList()

        return data.forecast.forecastDay.first().hour.map { item ->
            val time = getTimeFromDate(item.time)
            val icon = formatIconName(item.condition.icon, item.isDay)
            val temp = formatTemperatureCelsius(item.temp)

            DailyForecast(time = time, temp = temp, icon = icon)
        }
    }

    private fun mapWeekForecast(data: WeatherDTO): List<WeekForecast> {
        if (data.forecast.forecastDay.isEmpty()) return emptyList()

        return data.forecast.forecastDay.map { item ->
            val day = formatDateToDayName(item.date)
            val icon = formatIconName(item.day.condition.icon, 1)
            val condition = item.day.condition.text
            val maxTemp = formatTemperatureCelsius(item.day.maxTemp)
            val minTemp = formatTemperatureCelsius(item.day.minTemp)
            val temp = "$minTemp/$maxTemp"

            WeekForecast(
                day = day,
                icon = icon,
                condition = condition,
                temperature = temp)
        }
    }

    private fun mapAirCondition(data: WeatherDTO): List<AirCondition> {
        val feelsLike = formatTemperatureCelsius(data.current.feelsLikeC)
        val wind = formatDataWithMetrePerSecond(data.current.wind)
        val chanceOfRain = formatDataWithPercent(data.forecast.forecastDay.first().day.chanceOfRain)
        val uv = data.current.uv.roundToInt().toString()
        val maxTemp = formatTemperatureCelsius(data.forecast.forecastDay.first().day.maxTemp)
        val minTemp = formatTemperatureCelsius(data.forecast.forecastDay.first().day.minTemp)
        val chanceOfSnow = formatDataWithPercent(data.forecast.forecastDay.first().day.chanceOfShow)
        val humidity = formatDataWithPercent(data.current.humidity)
        val visibility = formatDataWithKm(data.current.visKm)
        val precipitation = formatDataWithMm(data.current.precip)
        val pressure = formatDataWithHpa(data.current.pressure)
        val gust = formatDataWithMetrePerSecond(data.current.gust)

        return listOf(
            AirCondition(title = AirConditionItems.FeelsLike, data = feelsLike),
            AirCondition(title = AirConditionItems.Wind, data = wind),
            AirCondition(title = AirConditionItems.ChanceOfRain, data = chanceOfRain),
            AirCondition(title = AirConditionItems.UVIndex, data = uv),
            AirCondition(title = AirConditionItems.MaxTemperature, data = maxTemp),
            AirCondition(title = AirConditionItems.MinTemperature, data = minTemp),
            AirCondition(title = AirConditionItems.ChanceOfSnow, data = chanceOfSnow),
            AirCondition(title = AirConditionItems.Humidity, data = humidity),
            AirCondition(title = AirConditionItems.Visibility, data = visibility),
            AirCondition(title = AirConditionItems.Precipitation, data = precipitation),
            AirCondition(title = AirConditionItems.Pressure, data = pressure),
            AirCondition(title = AirConditionItems.Gust, data = gust),
        )
    }

    private fun formatDataWithMetrePerSecond(data: Float): String {
        return  measureFormater.formatMeasures(
            Measure(data.roundToInt(), MeasureUnit.METER_PER_SECOND)
        )
    }

    private fun formatDataWithPercent(data: Int): String {
        return  measureFormater.formatMeasures(
            Measure(data, MeasureUnit.PERCENT)
        )
    }

    private fun formatDataWithKm(data: Float): String {
        return  measureFormater.formatMeasures(
            Measure(data.roundToInt(), MeasureUnit.KILOMETER)
        )
    }

    private fun formatDataWithHpa(data: Float): String {
        return  measureFormater.formatMeasures(
            Measure(data.roundToInt(), MeasureUnit.HECTOPASCAL)
        )
    }

    private fun formatDataWithMm(data: Float): String {
        return  measureFormater.formatMeasures(
            Measure(data.roundToInt(), MeasureUnit.MILLIMETER)
        )
    }

    private fun formatTemperatureCelsius(temp: Float): String {
        return  measureFormater.formatMeasures(
            Measure(
                temp.roundToInt(),
                MeasureUnit.CELSIUS
            )
        )
    }

    fun formatDateToDayName(date: String): String {
        val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
        val outputFormatter = DateTimeFormatter.ofPattern("EEEE", Locale.getDefault())

        try {
            val dateTime = LocalDate.parse(date, inputFormatter)

            return dateTime.format(outputFormatter)
        } catch (e: Exception) {
            Log.e("Date formatter error:", e.message ?: "Unknow error message.")

            return "----"
        }
    }

    private fun getTimeFromDate(date: String): String {
        val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        val outputFormatter = DateTimeFormatter.ofPattern("HH:mm")

        try {
            val dateTime = LocalDateTime.parse(date, inputFormatter)

            return dateTime.format(outputFormatter)
        } catch (e: Exception) {
            Log.e("Date formatter error:", e.message ?: "Unknow error message.")

            return "--:--"
        }
    }
    private fun formatIconName(path: String, isDay: Int): String {
        val icon: String = path
            .substringAfterLast('/')
            .substringBeforeLast('.')

        return if (isDay == 0) "n$icon" else "d$icon"
    }

}
