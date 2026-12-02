package weatherView.presentation.uiElements

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.example.mainView.databinding.WeatherHeaderViewBinding
import weatherView.domain.models.CurrentWeather

class WeatherHeaderView : LinearLayout {

    private lateinit var binding: WeatherHeaderViewBinding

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

    fun setData(data: CurrentWeather) {
        binding.locationLabel.text = data.location
        binding.descriptionLabel.text = data.condition
        binding.temperatureLabel.text = data.temp

        data.icon?.let { icon ->
            val iconID = context.resources.getIdentifier(
                icon,
                "drawable",
                context.packageName
            )

            if (iconID != 0) {
                binding.imageView.setImageResource(iconID)
            }
        }
    }

    private fun setupView(context: Context) {
        val inflater = LayoutInflater.from(context)

        binding = WeatherHeaderViewBinding.inflate(inflater, this, true)
    }

}