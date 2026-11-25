package weatherView.presentation.uiElements

import android.content.Context
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.util.Log
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.example.mainView.R
import com.example.mainView.databinding.WeatherHeaderViewBinding
import weatherView.domain.models.CurrentWeather
import weatherView.domain.models.Weather

class WeatherHeaderView : LinearLayout {

    private lateinit var binding: WeatherHeaderViewBinding
    private lateinit var locationTextView: TextView
    private lateinit var descriptionTextView: TextView
    private lateinit var imageView: ImageView
    private lateinit var temperature: TextView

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
        locationTextView.text = data.location
        descriptionTextView.text = data.condition
        temperature.text = data.temp

        val icon = data.icon ?: ContextCompat.getDrawable(context, R.drawable.d113)

        imageView.setImageDrawable(icon)
    }

    private fun setupView(context: Context) {
        val inflater = LayoutInflater.from(context)
        binding = WeatherHeaderViewBinding.inflate(inflater, this, true)

        locationTextView = binding.locationLabel
        descriptionTextView = binding.descriptionLabel
        imageView = binding.imageView
        temperature = binding.temperatureLabel
    }

}