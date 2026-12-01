package weatherListView.presentation

import android.location.Location
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import com.example.mainView.R
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.FragmentWeatherListViewBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.search.SearchBar
import com.google.android.material.search.SearchView
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import weatherListView.domain.Region
import weatherListView.domain.models.LocationWeather
import weatherListView.presentation.adapters.SearchViewListAdapter
import weatherListView.presentation.adapters.WeatherListViewAdapter
import androidx.core.view.get

@AndroidEntryPoint
class WeatherListViewFragment : Fragment() {

    private lateinit var binding: FragmentWeatherListViewBinding
    private val viewModel: WeatherListViewModel by viewModels()
    private var searchViewListAdapter: SearchViewListAdapter? = SearchViewListAdapter()
    private var weatherListAdapter: WeatherListViewAdapter? = WeatherListViewAdapter()

    private var isEditMode = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWeatherListViewBinding.inflate(inflater)

        setupFragment()

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        cleanUpFragment()
    }

    fun setupFragment() {
        val searchViewLayoutManager = LinearLayoutManager(context)
        val weatherListLayoutManager = LinearLayoutManager(context)

        searchViewLayoutManager.orientation = RecyclerView.VERTICAL
        weatherListLayoutManager.orientation = RecyclerView.VERTICAL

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

                }

            }
        }

        lifecycleScope.launch {
            viewModel.state
                .collect { state ->
                    when (state) {
                        is WeatherListViewUIState.Error -> {

                        }
                        WeatherListViewUIState.Loading -> {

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

    private fun deleteItem(index: Int) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.delete_item_dialog_title)
            .setMessage(R.string.delete_item_dialog_message)
            .setPositiveButton(R.string.delete_button_title) { dialog, _ ->
                viewModel.deleteItemAt(index)

                dialog.dismiss()
            }
            .setNegativeButton(R.string.cancel_button_title) { dialog, _ ->
                dialog.cancel()
            }
            .show()
    }

    private fun editModeButtonClicked(item: MenuItem) {
        weatherListAdapter?.let { adapter ->
            if (adapter.isEpmty()) return

            isEditMode = !isEditMode

            val icon = if (isEditMode) R.drawable.cancel else R.drawable.edit

            item.setIcon(icon)

            adapter.setIsEditMode(isEditMode)
        }
    }

    private fun setLocations(data: List<Region>) {
        searchViewListAdapter?.setData(data)
    }

    private fun setWeatherList(data: List<LocationWeather>) {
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