package weatherView.presentation

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.example.mainView.R
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.navGraphViewModels
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import weatherView.presentation.uiElements.WeatherHeaderView
import com.example.mainView.databinding.FragmentWeatherViewBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import weatherView.domain.models.AirCondition
import weatherView.domain.models.AirConditionItems
import weatherView.domain.models.CurrentWeather
import weatherView.domain.models.DailyForecast
import weatherView.domain.models.Weather
import weatherView.domain.models.WeekForecast
import weatherView.presentation.uiElements.AirConditionView
import weatherView.presentation.uiElements.DayForecastView
import weatherView.presentation.uiElements.WeekForecastView

@AndroidEntryPoint
class WeatherView : Fragment() {
    private lateinit var binding: FragmentWeatherViewBinding
    private lateinit var headerView: WeatherHeaderView
    private lateinit var dayForecastView: DayForecastView
    private lateinit var weekForecastView: WeekForecastView
    private lateinit var airConditionView: AirConditionView
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout
    private lateinit var contentContainer: View
    private lateinit var navigationController: NavController

    private val requestPermission = ActivityResultContracts.RequestMultiplePermissions()
    private val permissionLauncher = registerForActivityResult(requestPermission) { permissions ->
        val isFineLocation = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true
        val isCoarseLocation = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        val isGranted = isFineLocation || isCoarseLocation

        if (isGranted) {
            viewModel.requestData()
        }
    }

    private val viewModel: WeatherViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWeatherViewBinding.inflate(inflater)

        setupFragment()

        return binding.root
    }

    override fun onStart() {
        super.onStart()
        checkPermissionsAndRequestData()
    }

    private fun setupFragment() {
        navigationController = findNavController()

        headerView = binding.weatherHeaderView
        dayForecastView = binding.dayForecast
        weekForecastView = binding.weekForecast
        airConditionView = binding.airCondition
        swipeRefreshLayout = binding.swipeToRefreshLayout
        contentContainer = binding.contentContainer

        airConditionView.onClickSeeMoreButton {
            navigationController.navigate(R.id.present_detail_air_condition_fragment)
        }

        swipeRefreshLayout.setOnRefreshListener {
            viewModel.requestData()
        }

        setupSwipeToRefreshLayout()
        bindings()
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

    private fun bindings() {
        lifecycleScope.launch {
            viewModel.state
                .collect { state ->
                    when (state) {
                        is WeatherViewUIState.Error -> {
                            showError(state.message)
                        }
                        WeatherViewUIState.Loading -> {
                            isLoading()
                        }
                        is WeatherViewUIState.LoadingSuccess -> {
                            updateData(state.data)
                        }
                    }
                }
        }

    }

    private fun showError(message: String) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.alert_error_title)
            .setMessage(message)
            .setCancelable(false)
            .setPositiveButton("OK") { dialog, _ ->
                swipeRefreshLayout.isRefreshing = false
                airConditionView.setButtonInactive(false)

                dialog.dismiss()
            }.show()
    }

    private fun isLoading() {
        swipeRefreshLayout.post {
            swipeRefreshLayout.isRefreshing = true

        }

        airConditionView.setButtonInactive(true)
    }

    private fun updateData(data: Weather) {
        swipeRefreshLayout.isRefreshing = false
        airConditionView.setButtonInactive(false)

        headerView.setData(data.current)
        dayForecastView.setData(data.dailyForecast)
        weekForecastView.setData(data.weekForecast)
        airConditionView.setData(data.airCondition)
    }

    private fun checkPermissionsAndRequestData() {
        val fineLocation = ContextCompat.checkSelfPermission(
            requireContext(),
            Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

        val coarseLocations = ContextCompat.checkSelfPermission(
            requireContext(),
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (fineLocation || coarseLocations) {
            viewModel.requestData()
        } else {
            showPermissionsRequest()
        }
    }

    fun showPermissionsRequest() {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION)
        )
    }

  }