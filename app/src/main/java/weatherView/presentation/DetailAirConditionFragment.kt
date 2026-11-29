package weatherView.presentation

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.navGraphViewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.R
import com.example.mainView.databinding.FragmentDetailAirConditionBinding
import com.example.mainView.databinding.FragmentWeatherViewBinding
import dagger.hilt.android.AndroidEntryPoint
import weatherView.presentation.adapters.DetailAirConditionListAdapter
import weatherView.presentation.uiElements.WeatherHeaderView

@AndroidEntryPoint
class DetailAirConditionFragment : Fragment() {

    private lateinit var binding: FragmentDetailAirConditionBinding
    private lateinit var header: WeatherHeaderView
    private lateinit var airConditionList: RecyclerView
    private lateinit var toolbar: Toolbar
    private lateinit var navigationController: NavController
    private val adapter = DetailAirConditionListAdapter()

    private val viewModel: WeatherViewModel by activityViewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View {
        binding = FragmentDetailAirConditionBinding.inflate(inflater)

        setupFragment()

        return binding.root
    }

    override fun onStart() {
        super.onStart()
        setData()
    }

    fun setupFragment() {
        val layout = GridLayoutManager(
            context, 2,
            RecyclerView.VERTICAL, false
        )

        navigationController = findNavController()

        toolbar = binding.detailAirConditionToolBar
        header = binding.headerView
        airConditionList = binding.detailAirConditionList

        airConditionList.adapter = adapter
        airConditionList.layoutManager = layout


        toolbar.setNavigationOnClickListener {
            navigationController.popBackStack()
        }
    }

    fun setData() {
        viewModel.data?.let { data ->
            header.setData(data.current)
            adapter.setData(data.airCondition)
        }
    }

}