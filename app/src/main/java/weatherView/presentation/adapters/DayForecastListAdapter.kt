package weatherView.presentation.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.ForecastItemBinding
import weatherView.domain.models.DailyForecast

class DayForecastListAdapter : RecyclerView.Adapter<DayForecastListAdapter.DayForecastViewHolder>() {

    private var data: List<DailyForecast> = emptyList()

    @SuppressLint("NotifyDataSetChanged")
    fun setData(data: List<DailyForecast>) {
        this.data = data

        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DayForecastViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val itemBinding = ForecastItemBinding.inflate(inflater, parent, false)

        return DayForecastViewHolder(itemBinding)
    }

    override fun onBindViewHolder(holder: DayForecastViewHolder, position: Int) {
        val item = data[position]

        holder.setData(item)
    }

    override fun getItemCount(): Int = data.size

    class DayForecastViewHolder(
        binding: ForecastItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val timeTextView: TextView = binding.dayForecastTime
        private val imageView: ImageView = binding.dayForecastIcon
        private val temperatureTextView: TextView = binding.dayForecastTemperature

        fun setData(data: DailyForecast) {
            timeTextView.text = data.time
            temperatureTextView.text = data.temp

            data.icon?.let { icon ->
                imageView.setImageDrawable(icon)
            }
        }

    }

}