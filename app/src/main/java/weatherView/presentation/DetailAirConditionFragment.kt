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
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.FragmentDetailAirConditionBinding
import dagger.hilt.android.AndroidEntryPoint
import weatherView.presentation.adapters.DetailAirConditionListAdapter
import weatherView.presentation.uiElements.WeatherHeaderView

@AndroidEntryPoint
class DetailAirConditionFragment : Fragment() {

    private lateinit var binding: FragmentDetailAirConditionBinding
    private var adapter: DetailAirConditionListAdapter? = null

    private val viewModel: AirConditionViewModel by viewModels()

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
        this.adapter = DetailAirConditionListAdapter()

        val layout = GridLayoutManager(
            context, 2,
            RecyclerView.VERTICAL, false
        )

        val navigationController = findNavController()

        binding.detailAirConditionList.adapter = adapter
        binding.detailAirConditionList.layoutManager = layout


        binding.detailAirConditionToolBar.setNavigationOnClickListener {
            navigationController.popBackStack()
        }
    }

    fun setData() {
        viewModel.data?.let { data ->
            binding.headerView.setData(data.current)
            adapter?.setData(data.airCondition)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        adapter = null
        binding.detailAirConditionList.adapter = null
    }

}