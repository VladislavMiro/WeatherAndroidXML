package weatherListView.presentation.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.SearchViewItemBinding
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import weatherListView.domain.Region

class SearchViewListAdapter : RecyclerView.Adapter<SearchViewListAdapter.SearchViewItemViewHolder>() {

    private val _state = MutableSharedFlow<Int>(extraBufferCapacity = 1)
    private var data: List<Region> = emptyList()

    val clickListener: SharedFlow<Int> = _state.asSharedFlow()

    @SuppressLint("NotifyDataSetChanged")
    fun setData(data: List<Region>) {
        this.data = data
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewItemViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = SearchViewItemBinding.inflate(inflater, parent, false)

        return SearchViewItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SearchViewItemViewHolder, position: Int) {
        val data = data[position]

        holder.setData(data)
    }

    override fun getItemCount(): Int = data.size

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

        fun setData(data: Region) {
            this.textView.text = data.name
            this.secondaryTextView.text = data.country
        }

    }

}