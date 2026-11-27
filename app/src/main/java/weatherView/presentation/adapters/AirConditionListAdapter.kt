package weatherView.presentation.adapters

import android.annotation.SuppressLint
import android.content.res.Resources
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.AirConditionItemBinding
import weatherView.domain.models.AirCondition

class AirConditionListAdapter : RecyclerView.Adapter<AirConditionListAdapter.AirConditionListViewHolder>() {

    private var data: List<AirCondition> = emptyList()

    @SuppressLint("NotifyDataSetChanged")
    fun setData(data: List<AirCondition>) {
        this.data = data
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AirConditionListViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = AirConditionItemBinding.inflate(inflater, parent, false)

        return AirConditionListViewHolder(binding, parent.context.resources)
    }

    override fun onBindViewHolder(holder: AirConditionListViewHolder, position: Int) {
        val item = data[position]

        holder.setData(item)
    }

    override fun getItemCount(): Int = data.size

    class AirConditionListViewHolder(
        binding: AirConditionItemBinding,
        private val resources: Resources
    ) : RecyclerView.ViewHolder(binding.root) {
        private val imageView: ImageView = binding.airConditionIcon
        private val titleTextView: TextView = binding.airConditionItemTitle
        private val dataTextView: TextView = binding.airConditionItemData

        fun setData(data: AirCondition) {
            val title = data.title.getStringResourceID()
            val icon = data.title.getIconResourceID()
            val symbolID = data.title.getSymbolResourceID()
            var symbol = ""

            if (symbolID != 0) {
                symbol = resources.getString(symbolID)
            }

            imageView.setImageResource(icon)
            titleTextView.text = resources.getString(title)
            dataTextView.text = data.data + " " + symbol
        }
    }
}