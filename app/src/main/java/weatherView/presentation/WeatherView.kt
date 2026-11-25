package weatherView.presentation

import android.graphics.drawable.Drawable
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.mainView.R
import weatherView.presentation.uiElements.WeatherHeaderView
import com.example.mainView.databinding.FragmentWeatherViewBinding
import weatherView.domain.models.Condition
import weatherView.domain.models.CurrentWeather
import weatherView.domain.models.DailyForecast
import weatherView.domain.models.Region
import weatherView.domain.models.Weather
import weatherView.presentation.uiElements.DayForecastView

class WeatherView : Fragment() {

    private lateinit var binding: FragmentWeatherViewBinding
    private lateinit var headerView: WeatherHeaderView
    private lateinit var dayForecastView: DayForecastView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentWeatherViewBinding.inflate(inflater)

        setupFragment()

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val data = Weather(
            location = Region(
                name = "Moscow",
                region = "Moscow",
                lat = 4.4F,
                lon = 4.4F
            ),
            current = CurrentWeather(
                icon = null,
                temp = "40",
                condition = "Cloudy",
                location = "Moscow"
            ),
            dailyForecast = listOf(
                DailyForecast(time = "00:00", temp = "12", icon = null),
                DailyForecast(time = "00:00", temp = "12", icon = null),
                DailyForecast(time = "00:00", temp = "12", icon = null),
                DailyForecast(time = "00:00", temp = "12", icon = null),
                DailyForecast(time = "00:00", temp = "12", icon = null),
                DailyForecast(time = "00:00", temp = "12", icon = null)
            )
        )

        headerView.setData(data.current)
        dayForecastView.setData(data.dailyForecast)
    }

    private fun setupFragment() {
        headerView = binding.weatherHeaderView
        dayForecastView = binding.dayForecast
    }
}