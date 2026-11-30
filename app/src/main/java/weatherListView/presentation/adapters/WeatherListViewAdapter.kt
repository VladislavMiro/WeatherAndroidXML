package weatherListView.presentation.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.WeatherListViewItemBinding
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import weatherListView.domain.models.LocationWeather

class WeatherListViewAdapter : RecyclerView.Adapter<WeatherListViewAdapter.WeatherListViewHolder>() {

    private val selectedItemFlow = MutableSharedFlow<Int>(extraBufferCapacity = 1)
    private var data: List<LocationWeather> = emptyList()

    val selectedItemListener = selectedItemFlow.asSharedFlow()

    @SuppressLint("NotifyDataSetChanged")
    fun setData(data: List<LocationWeather>) {
        this.data = data
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WeatherListViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = WeatherListViewItemBinding.inflate(inflater, parent, false)

        return WeatherListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WeatherListViewHolder, position: Int) {
        val data = this.data[position]

        holder.setData(data)
    }

    override fun getItemCount(): Int = data.size

    inner class WeatherListViewHolder(
        private val binding: WeatherListViewItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition

                if (position != RecyclerView.NO_POSITION) {
                    selectedItemFlow.tryEmit(position)
                }
            }
        }

        fun setData(data: LocationWeather) {
            binding.weatherTextView.text = data.temperature
            binding.locationNameTextView.text = data.location
        }

    }

}