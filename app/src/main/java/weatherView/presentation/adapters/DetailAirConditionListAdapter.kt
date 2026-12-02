package weatherView.presentation.adapters

import android.annotation.SuppressLint
import android.content.res.Resources
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mainView.databinding.DetailAirConditionItemBinding
import weatherView.domain.models.AirCondition

class DetailAirConditionListAdapter :
    RecyclerView.Adapter<DetailAirConditionListAdapter.DetailAirConditionDetailItemViewHolder>() {

        private var data: List<AirCondition> = emptyList()

        @SuppressLint("NotifyDataSetChanged")
        fun setData(data: List<AirCondition>) {
            this.data = data
            notifyDataSetChanged()
        }

        override fun onCreateViewHolder(
            parent: ViewGroup,
            viewType: Int
        ): DetailAirConditionDetailItemViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding = DetailAirConditionItemBinding.inflate(inflater)

            return DetailAirConditionDetailItemViewHolder(binding, parent.context.resources)
        }

    override fun onBindViewHolder(
        holder: DetailAirConditionDetailItemViewHolder,
        position: Int
    ) {
        val data = this.data[position]

        holder.setData(data)
    }

    override fun getItemCount(): Int = data.size


    class DetailAirConditionDetailItemViewHolder(
        private val binding: DetailAirConditionItemBinding,
        private val resources: Resources
    ) : RecyclerView.ViewHolder(binding.root) {

        fun setData(data: AirCondition) {
            val title = data.title.getStringResourceID()
            val icon = data.title.getIconResourceID()

            binding.imageView.setImageResource(icon)
            binding.detailAirConditionItemTitle.text = resources.getString(title)
            binding.detailAirConditionItemDataLabel.text = data.data
        }

    }

}