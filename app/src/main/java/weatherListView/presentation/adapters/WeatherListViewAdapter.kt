package weatherListView.presentation.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.WeatherListViewItemBinding
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class WeatherListViewAdapter : RecyclerView.Adapter<WeatherListViewAdapter.WeatherListViewHolder>() {

    private val selectedItemFlow = MutableSharedFlow<Int>(extraBufferCapacity = 1)

    val selectedItemListener = selectedItemFlow.asSharedFlow()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WeatherListViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = WeatherListViewItemBinding.inflate(inflater, parent, false)

        return WeatherListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WeatherListViewHolder, position: Int) {

    }

    override fun getItemCount(): Int = 15

    inner class WeatherListViewHolder(
        private val binding: WeatherListViewItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val weatherTextView = binding.weatherTextView
        private val locationTextView = binding.locationNameTextView
        private val imageView = binding.imageView

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition

                if (position != RecyclerView.NO_POSITION) {
                    selectedItemFlow.tryEmit(position)
                }
            }
        }

    }

}