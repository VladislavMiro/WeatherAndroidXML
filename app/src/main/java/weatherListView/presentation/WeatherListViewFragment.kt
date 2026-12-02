package weatherListView.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.R
import com.example.mainView.databinding.FragmentWeatherListViewBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import weatherListView.domain.models.Region
import weatherListView.domain.models.LocationWeather
import weatherListView.presentation.adapters.SearchViewListAdapter
import weatherListView.presentation.adapters.WeatherListViewAdapter

@AndroidEntryPoint
class WeatherListViewFragment : Fragment() {

    private lateinit var binding: FragmentWeatherListViewBinding
    private val viewModel: WeatherListViewModel by viewModels()
    private var searchViewListAdapter: SearchViewListAdapter? = null
    private var weatherListAdapter: WeatherListViewAdapter? = null

    private var isEditMode = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWeatherListViewBinding.inflate(inflater)

        setupFragment()

        return binding.root
    }

    override fun onStart() {
        super.onStart()
        viewModel.loadLocations()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        cleanUpFragment()
    }

    fun setupFragment() {
        this.searchViewListAdapter = SearchViewListAdapter()
        this.weatherListAdapter = WeatherListViewAdapter()

        val searchViewLayoutManager = LinearLayoutManager(context)
        val weatherListLayoutManager = LinearLayoutManager(context)

        searchViewLayoutManager.orientation = RecyclerView.VERTICAL
        weatherListLayoutManager.orientation = RecyclerView.VERTICAL

        binding.progressView.hide()
        binding.searchViewList.adapter = searchViewListAdapter
        binding.searchViewList.layoutManager = searchViewLayoutManager

        binding.weatherList.adapter = weatherListAdapter
        binding.weatherList.layoutManager = weatherListLayoutManager

        bindings()
    }

    fun bindings() {
        binding.toolBar.setOnMenuItemClickListener { item ->
            when(item.itemId) {
                R.id.edit_menu_button -> {
                    editModeButtonClicked(item)

                    true
                }
                else -> false
            }
        }

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refreshData()
        }

        binding.searchView.editText.doOnTextChanged { text, _, _, _ ->
            text.let {
                viewModel.setSearchBarText(it.toString())
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                weatherListAdapter?.let { adapter ->
                    adapter.deleteButtonClickListener
                        .collect { position ->
                            deleteItem(position)
                    }
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                searchViewListAdapter?.let { adapter ->
                    adapter.clickListener.collect { position ->
                        viewModel.selectLocationAt(position)

                        binding.searchView.hide()
                    }
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                weatherListAdapter?.selectedItemListener?.collect { position ->
                    selectWeatherListItemAt(position)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.state
                .collect { state ->
                    when (state) {
                        is WeatherListViewUIState.Error -> {
                            showError(state.message)
                        }
                        WeatherListViewUIState.locationLoading -> {
                            showLocationSearchProgressBar(true)
                        }
                        WeatherListViewUIState.weatherLoading -> {
                            showSwipeToRefreshProgressBar(true)
                        }
                        is WeatherListViewUIState.LocationsFetched -> {
                            setLocations(state.locations)
                        }
                        is WeatherListViewUIState.LocationWeatherFetched -> {
                            setWeatherList(state.data)
                        }
                    }
                }
        }

    }

    private fun selectWeatherListItemAt(index: Int) {
        val data = viewModel.selectWeatherListItemAt(index)
        val action = WeatherListViewFragmentDirections
            .presentWeatherViewFromWeatherViewList(
                latitude = data.coordinates.lat,
                longitude = data.coordinates.lon
            )

        findNavController().navigate(action)
    }

    private fun deleteItem(index: Int) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.delete_item_dialog_title)
            .setMessage(R.string.delete_item_dialog_message)
            .setCancelable(false)
            .setPositiveButton(R.string.delete_button_title) { dialog, _ ->
                viewModel.deleteItemAt(index)

                dialog.dismiss()
            }
            .setNegativeButton(R.string.cancel_button_title) { dialog, _ ->
                dialog.cancel()
            }
            .show()
    }

    private fun showError(message: String) {
        showLocationSearchProgressBar(false)
        showSwipeToRefreshProgressBar(false)

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.alert_error_title)
            .setMessage(message)
            .setCancelable(false)
            .setPositiveButton(R.string.ok_button_title) { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun showLocationSearchProgressBar(isShow: Boolean) {
        if (isShow) {
            binding.progressView.show()
        } else {
            binding.progressView.hide()
        }
    }

    private fun showSwipeToRefreshProgressBar(isShow: Boolean) {
        binding.swipeRefresh.isRefreshing = isShow
    }

    private fun editModeButtonClicked(item: MenuItem) {
        weatherListAdapter?.let { adapter ->
            if (adapter.isEmpty()) return

            isEditMode = !isEditMode

            val icon = if (isEditMode) R.drawable.cancel else R.drawable.edit

            item.setIcon(icon)

            adapter.setIsEditMode(isEditMode)
        }
    }

    private fun setLocations(data: List<Region>) {
        showLocationSearchProgressBar(false)
        searchViewListAdapter?.setData(data)
    }

    private fun setWeatherList(data: List<LocationWeather>) {
        showSwipeToRefreshProgressBar(false)

        if (data.isEmpty()) {
            cancelEditMode()
        }

        weatherListAdapter?.setData(data)
    }

    private fun cancelEditMode() {
        isEditMode = false

        binding.toolBar.menu
            .findItem(R.id.edit_menu_button)?.setIcon(R.drawable.edit)

        weatherListAdapter?.setIsEditMode(false)
    }

    private fun cleanUpFragment() {
        binding.searchViewList.adapter = null
        binding.weatherList.adapter = null

        weatherListAdapter = null
        weatherListAdapter = null
    }

}