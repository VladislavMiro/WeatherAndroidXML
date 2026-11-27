package weatherView.presentation

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import weatherView.presentation.uiElements.WeatherHeaderView
import com.example.mainView.databinding.FragmentWeatherViewBinding
import weatherView.domain.models.AirCondition
import weatherView.domain.models.AirConditionItems
import weatherView.domain.models.CurrentWeather
import weatherView.domain.models.DailyForecast
import weatherView.domain.models.Weather
import weatherView.domain.models.WeekForecast
import weatherView.presentation.uiElements.AirConditionView
import weatherView.presentation.uiElements.DayForecastView
import weatherView.presentation.uiElements.WeekForecastView

class WeatherView : Fragment() {

    private lateinit var binding: FragmentWeatherViewBinding
    private lateinit var headerView: WeatherHeaderView
    private lateinit var dayForecastView: DayForecastView
    private lateinit var weekForecastView: WeekForecastView
    private lateinit var airConditionView: AirConditionView
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout
    private lateinit var contentContainer: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWeatherViewBinding.inflate(inflater)

        setupFragment()

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val data = Weather(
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
            ),

            weekForecast = listOf(
                WeekForecast(day = "Monday", temperature = "13", icon = null, condition = "Cloudy"),
                WeekForecast(day = "Tuesday", temperature = "13", icon = null, condition = "Rainy"),
                WeekForecast(day = "Wednesday", temperature = "13", icon = null, condition = "Snowy"),
                WeekForecast(day = "Thursday", temperature = "13", icon = null, condition = "Partly rainy"),
                WeekForecast(day = "Friday", temperature = "13", icon = null, condition = "Cloudy"),
                WeekForecast(day = "Saturday", temperature = "13", icon = null, condition = "Cloudy"),
                WeekForecast(day = "Sunday", temperature = "13", icon = null, condition = "Cloudy")
            ),

            airCondition = listOf(
                AirCondition(title = AirConditionItems.FeelsLike, data = "5"),
                AirCondition(title = AirConditionItems.Wind, data = "5"),
                AirCondition(title = AirConditionItems.ChanceOfRain, data = "5"),
                AirCondition(title = AirConditionItems.UVIndex, data = "5"),
            )
        )

        headerView.setData(data.current)
        dayForecastView.setData(data.dailyForecast)
        weekForecastView.setData(data.weekForecast)
        airConditionView.setData(data.airCondition)
    }

    private fun setupFragment() {
        headerView = binding.weatherHeaderView
        dayForecastView = binding.dayForecast
        weekForecastView = binding.weekForecast
        airConditionView = binding.airCondition
        swipeRefreshLayout = binding.swipeToRefreshLayout
        contentContainer = binding.contentContainer

        airConditionView.onClickSeeMoreButton {
            println("click works")
        }

        setupSwipeToRefreshLayout()
    }

    private fun setupSwipeToRefreshLayout() {
        ViewCompat.setOnApplyWindowInsetsListener(contentContainer) { view, windowInsets ->
            val topInset = windowInsets.getInsets(WindowInsetsCompat.Type.statusBars()).top

            view.updatePadding(top = topInset)

            swipeRefreshLayout.setProgressViewOffset(
                false,
                topInset,
                topInset + 120
            )

            windowInsets
        }
    }
 }