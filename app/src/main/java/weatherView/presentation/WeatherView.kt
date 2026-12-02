package weatherView.presentation

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.example.mainView.R
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.view.updatePadding
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import weatherView.presentation.uiElements.WeatherHeaderView
import com.example.mainView.databinding.FragmentWeatherViewBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import weatherListView.presentation.WeatherListViewFragmentDirections
import weatherView.domain.models.Weather
import weatherView.presentation.uiElements.AirConditionView
import weatherView.presentation.uiElements.DayForecastView
import weatherView.presentation.uiElements.WeekForecastView

@AndroidEntryPoint
class WeatherView : Fragment() {
    private var binding: FragmentWeatherViewBinding? = null
    private val requestPermission = ActivityResultContracts.RequestMultiplePermissions()
    private val permissionLauncher = registerForActivityResult(requestPermission) { permissions ->
        val isFineLocation = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true
        val isCoarseLocation = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        val isGranted = isFineLocation || isCoarseLocation

        if (isGranted) {
            viewModel.requestData()
        }
    }

    private val viewModel: WeatherViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentWeatherViewBinding.inflate(inflater)

        setupFragment()

        return binding?.root
    }

    override fun onStart() {
        super.onStart()
        checkPermissionsAndRequestData()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        cleanUpFragment()
    }

    private fun setupFragment() {
        binding?.let { binding ->
            binding.airCondition.onClickSeeMoreButton {
                showDetailAirConditionFragment()
            }

            binding.swipeToRefreshLayout.setOnRefreshListener {
                viewModel.requestData()
            }
        }

        setupSwipeToRefreshLayout()
        setupToolBar()
        bindings()
    }

    private fun setupSwipeToRefreshLayout() {
        binding?.let {  binding ->
            ViewCompat.setOnApplyWindowInsetsListener(binding.contentContainer) { view, windowInsets ->
                val density = resources.displayMetrics.density
                val triggerUpdateDensity = (120 * density).toInt()
                val topInset = windowInsets.getInsets(WindowInsetsCompat.Type.statusBars()).top

                view.updatePadding(top = topInset)

                binding.swipeToRefreshLayout.setProgressViewOffset(
                    false,
                    topInset,
                    topInset + 120
                )

                binding.swipeToRefreshLayout.setDistanceToTriggerSync(triggerUpdateDensity)

                windowInsets
            }
        }
    }

    private fun setupToolBar() {
        val navController = findNavController()
        val curDestinationId = navController.currentDestination?.id
        val isDestinationFromWeatherList = curDestinationId == R.id.selected_weather_list_item

        binding.let { binding ->
            if (isDestinationFromWeatherList) {
                binding?.toolBar?.visibility = View.VISIBLE

                binding?.toolBar?.setNavigationOnClickListener {
                    navController.popBackStack()
                }

                viewModel.data?.current?.location?.let {
                    binding?.toolBar?.title = it
                }
            } else {
                binding?.toolBar?.visibility = View.GONE
            }
        }
    }

    private fun bindings() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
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
    }

    private fun showError(message: String) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.alert_error_title)
            .setMessage(message)
            .setCancelable(false)
            .setPositiveButton(R.string.ok_button_title) { dialog, _ ->
                binding?.swipeToRefreshLayout?.isRefreshing = false
                binding?.airCondition?.setButtonInactive(false)

                dialog.dismiss()
            }.show()
    }

    private fun isLoading() {
        binding?.let { binding ->
            binding.swipeToRefreshLayout.post {
                binding.swipeToRefreshLayout.isRefreshing = true
            }

            binding.airCondition.setButtonInactive(true)
        }
    }

    private fun updateData(data: Weather) {
        binding?.let { binding ->
            binding.swipeToRefreshLayout.isRefreshing = false
            binding.airCondition.setButtonInactive(false)

            binding.weatherHeaderView.setData(data.current)
            binding.dayForecast.setData(data.dailyForecast)
            binding.weekForecast.setData(data.weekForecast)
            binding.airCondition.setData(data.airCondition)
        }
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

    private fun showDetailAirConditionFragment() {
        val data = viewModel.data
        val action = WeatherViewDirections.presentDetailAirConditionFragment(data)

        findNavController().navigate(action)
    }
    private fun showPermissionsRequest() {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION)
        )
    }

    private fun cleanUpFragment() {
        binding = null
    }

  }