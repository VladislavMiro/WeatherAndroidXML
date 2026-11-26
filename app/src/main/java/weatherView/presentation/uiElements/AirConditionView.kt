package weatherView.presentation.uiElements

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.Drawable
import android.text.TextPaint
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.R
import com.example.mainView.databinding.AirConditionViewBinding
import com.google.android.material.button.MaterialButton
import weatherView.domain.models.AirCondition
import weatherView.presentation.adapters.AirConditionListAdapter

class AirConditionView : LinearLayout {

    private lateinit var binding: AirConditionViewBinding
    private lateinit var airConditionList: RecyclerView
    private lateinit var seeMoreButton: MaterialButton

    private val adapter: AirConditionListAdapter = AirConditionListAdapter()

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

    fun setData(data: List<AirCondition>) {
        adapter.setData(data)
    }

    fun onClickSeeMoreButton(handler: () -> Unit) {
        seeMoreButton.setOnClickListener {
            handler()
        }
    }

    fun setupView(context: Context) {
        val inflater = LayoutInflater.from(context)
        val gridLayout = GridLayoutManager(context, 2,
            GridLayoutManager.VERTICAL, false)

        binding = AirConditionViewBinding.inflate(inflater, this, true)

        airConditionList = binding.airConditionList

        airConditionList.layoutManager = gridLayout
        airConditionList.adapter = adapter

        seeMoreButton = binding.seeMoreButton
    }
}