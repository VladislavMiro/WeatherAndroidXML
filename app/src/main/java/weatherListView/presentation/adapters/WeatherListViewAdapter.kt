package weatherListView.presentation.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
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
    private val deleteButtonFlow = MutableSharedFlow<Int>(extraBufferCapacity = 1)
    private var data: List<LocationWeather> = emptyList()
    private var isEditMode = false
    val selectedItemListener = selectedItemFlow.asSharedFlow()
    val deleteButtonClickListener = deleteButtonFlow.asSharedFlow()

    @SuppressLint("NotifyDataSetChanged")
    fun setData(data: List<LocationWeather>) {
        this.data = data
        notifyDataSetChanged()
    }

    fun setIsEditMode(isEditMode: Boolean) {
        this.isEditMode = isEditMode

        notifyItemRangeChanged(0, itemCount, editMode)
    }

    fun isEpmty(): Boolean = data.isEmpty()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WeatherListViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = WeatherListViewItemBinding.inflate(inflater, parent, false)

        return WeatherListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WeatherListViewHolder, position: Int) {
        val data = this.data[position]

        holder.setData(data)
    }

    override fun onBindViewHolder(holder: WeatherListViewHolder, position: Int, payloads: MutableList<Any>) {
        if (payloads.contains(editMode)) {
            holder.showDeleteButton(isEditMode)
        } else {
            super.onBindViewHolder(holder, position, payloads)
        }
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

            binding.deleteButton.setOnClickListener {
                val position = bindingAdapterPosition

                if (position != RecyclerView.NO_POSITION) {
                    deleteButtonFlow.tryEmit(position)
                }
            }
        }

        fun setData(data: LocationWeather) {
            binding.weatherTextView.text = data.temperature
            binding.locationNameTextView.text = data.location
        }

        fun showDeleteButton(isShow: Boolean) {
            binding.deleteButton.animate().cancel()

            if (isShow) {
                binding.deleteButton.apply {
                    if (visibility != View.VISIBLE) {
                        alpha = 0f
                        scaleX = 0.5f
                        scaleY = 0.5f
                        visibility = View.VISIBLE
                    }
                    animate()
                        .alpha(1f)
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(200)
                        .start()
                }
            } else {
                binding.deleteButton.apply {
                    if (visibility == View.VISIBLE) {
                        animate()
                            .alpha(0f)
                            .scaleX(0.5f)
                            .scaleY(0.5f)
                            .setDuration(150)
                            .withEndAction {
                                visibility = View.GONE
                            }
                            .start()
                    }
                }
            }
        }

    }

    companion object {
        const val editMode: String = "EDIT_MODE"
    }

}