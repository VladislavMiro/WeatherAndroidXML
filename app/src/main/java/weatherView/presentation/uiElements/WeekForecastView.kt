package weatherView.presentation.uiElements

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.Drawable
import android.icu.util.LocaleData
import android.text.TextPaint
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.R
import com.example.mainView.databinding.WeekForecastViewBinding
import weatherView.domain.models.WeekForecast
import weatherView.presentation.adapters.WeekForecastListAdapter

class WeekForecastView : LinearLayout {

    private lateinit var weekForecastList: RecyclerView
    private lateinit var binding: WeekForecastViewBinding
    private var adapter: WeekForecastListAdapter = WeekForecastListAdapter()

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

    fun setData(data: List<WeekForecast>) {
        adapter.setData(data)
    }

    fun setupView(context: Context) {
        val inflater = LayoutInflater.from(context)
        val layout = LinearLayoutManager(context)

        layout.orientation = RecyclerView.VERTICAL

        binding = WeekForecastViewBinding.inflate(inflater, this, true)

        weekForecastList = binding.weekForecastList

        weekForecastList.layoutManager = layout
        weekForecastList.adapter = adapter
    }

}