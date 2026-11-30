package weatherListView.presentation.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.SearchViewItemBinding
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class SearchViewListAdapter : RecyclerView.Adapter<SearchViewListAdapter.SearchViewItemViewHolder>() {

    private val _state = MutableSharedFlow<Int>(extraBufferCapacity = 1)

    val clickListener: SharedFlow<Int> = _state.asSharedFlow()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewItemViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = SearchViewItemBinding.inflate(inflater, parent, false)

        return SearchViewItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SearchViewItemViewHolder, position: Int) {
        holder.setData(location = "dd", region = "dddddd")
    }

    override fun getItemCount(): Int = 15

    inner class SearchViewItemViewHolder(
        private val binding: SearchViewItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val textView: TextView = binding.searchViewItemTextView
        private val secondaryTextView: TextView = binding.searchViewItemSecondaryTextView

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition

                if (position != RecyclerView.NO_POSITION) {
                    _state.tryEmit(position)
                }
            }
        }

        fun setData(location: String, region: String) {
            this.textView.text = location
            this.secondaryTextView.text = region
        }

    }

}