package weatherView.presentation.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.WeekForecastItemBinding
import weatherView.domain.models.WeekForecast

class WeekForecastListAdapter : RecyclerView.Adapter<WeekForecastListAdapter.WeekForecastViewHolder>() {

    private var data: List<WeekForecast> = emptyList()

    @SuppressLint("NotifyDataSetChanged")
    fun setData(data: List<WeekForecast>) {
        this.data = data

        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WeekForecastViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = WeekForecastItemBinding.inflate(inflater, parent, false)

        return WeekForecastViewHolder(binding, parent.context)
    }

    override fun onBindViewHolder(
        holder: WeekForecastViewHolder,
        position: Int
    ) {
        val data = data[position]

        holder.setData(data)
    }

    override fun getItemCount(): Int = data.size

    class WeekForecastViewHolder(
        binding: WeekForecastItemBinding,
        private val context: Context
    ) : RecyclerView.ViewHolder(binding.root) {

        private val dayTextView = binding.weekForecastItemWeekDayLabel
        private val imageView = binding.weekForecastItemIcon
        private val conditionTextView = binding.weekForecastItemConditionLabel
        private val temperatureTextView = binding.weekForecastItemTempLabel

        fun setData(data: WeekForecast) {
            dayTextView.text = data.day
            conditionTextView.text = data.condition
            temperatureTextView.text = data.temperature

            data.icon?.let { icon ->
                val iconID = context.resources.getIdentifier(
                    icon,
                    "drawable",
                    context.packageName
                )

                if (iconID != 0) {
                    imageView.setImageResource(iconID)
                }

            }
        }

    }
}