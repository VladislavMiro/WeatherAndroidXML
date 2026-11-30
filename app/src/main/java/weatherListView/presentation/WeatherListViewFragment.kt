package weatherListView.presentation

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.FragmentWeatherListViewBinding
import com.google.android.material.search.SearchBar
import com.google.android.material.search.SearchView
import kotlinx.coroutines.launch
import weatherListView.presentation.adapters.SearchViewListAdapter
import weatherListView.presentation.adapters.WeatherListViewAdapter

class WeatherListViewFragment : Fragment() {

    private lateinit var binding: FragmentWeatherListViewBinding
    private var searchViewListAdapter: SearchViewListAdapter? = SearchViewListAdapter()
    private var weatherListAdapter: WeatherListViewAdapter? = WeatherListViewAdapter()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWeatherListViewBinding.inflate(inflater)

        setupFragment()

        return binding.root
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

        binding.swipeRefresh.setOnRefreshListener {
            
        }

        binding.searchView.editText.doOnTextChanged { text, _, _, _ ->
            text.let {
                if (text.toString().isEmpty()) {
                    Log.i("Search view text is editing: ", "is empty")
                } else {
                    Log.i("Search view text is editing: ", it.toString())
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {

                searchViewListAdapter?.clickListener?.collect { position ->

                    Log.i("SearchView:", "item selected $position")

                    binding.searchView.hide()
                }

            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {

                weatherListAdapter?.selectedItemListener?.collect { position ->
                    Log.i("WeatherListView:", "iem selected $position")
                }

            }
        }



    }

    override fun onDestroyView() {
        super.onDestroyView()
        cleanUpFragment()
    }

    fun cleanUpFragment() {
        binding.searchViewList.adapter = null
        binding.weatherList.adapter = null

        weatherListAdapter = null
        weatherListAdapter = null
    }

}