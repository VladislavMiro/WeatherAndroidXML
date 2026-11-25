package weatherView.presentation.uiElements

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.DayForecastViewBinding
import weatherView.domain.models.DailyForecast
import weatherView.presentation.adapters.DayForecastListAdapter

class DayForecastView : LinearLayout {

    private lateinit var binding: DayForecastViewBinding
    private lateinit var forecastList: RecyclerView
    private val adapter = DayForecastListAdapter()

    constructor(context: Context) : super(context) {
        setupView(context)
    }

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) {
        setupView(context)
    }

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(
        context,
        attrs,
        defStyle
    ) {
        setupView(context)
    }

    fun setData(data: List<DailyForecast>) {
        adapter.setData(data)
    }

    private fun setupView(context: Context) {
        val inflater = LayoutInflater.from(context)
        val layoutManager = LinearLayoutManager(context)
        binding = DayForecastViewBinding.inflate(inflater, this, true)

        forecastList = binding.dayForecastList

        layoutManager.orientation = RecyclerView.HORIZONTAL

        forecastList.adapter = adapter
        forecastList.layoutManager = layoutManager
    }

}