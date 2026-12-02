package weatherView.presentation.adapters

import android.annotation.SuppressLint
import android.content.Context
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

        return DayForecastViewHolder(itemBinding, parent.context)
    }

    override fun onBindViewHolder(holder: DayForecastViewHolder, position: Int) {
        val item = data[position]

        holder.setData(item)
    }

    override fun getItemCount(): Int = data.size

    class DayForecastViewHolder(
        private val binding: ForecastItemBinding,
        private val context: Context
    ) : RecyclerView.ViewHolder(binding.root) {

        fun setData(data: DailyForecast) {
            binding.dayForecastTime.text = data.time
            binding.dayForecastTemperature.text = data.temp

            data.icon?.let { icon ->
                val iconID = context.resources.getIdentifier(
                    icon,
                    "drawable",
                    context.packageName
                )

                if (iconID != 0) {
                    binding.dayForecastIcon.setImageResource(iconID)
                }
            }
        }

    }

}