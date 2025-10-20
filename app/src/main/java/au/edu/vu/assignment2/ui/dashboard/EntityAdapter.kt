package au.edu.vu.assignment2.ui.dashboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import au.edu.vu.assignment2.data.model.Entity
import au.edu.vu.assignment2.databinding.ItemEntityBinding

class EntityAdapter(
    private val onClick: (Entity) -> Unit
) : RecyclerView.Adapter<EntityAdapter.VH>() {

    private val items = mutableListOf<Entity>()

    fun submit(list: List<Entity>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    inner class VH(val binding: ItemEntityBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Entity) = with(binding) {
            tvTitle.text = item.ticker
            tvSubtitle.text = item.assetType
            tvRight.text = "$" + String.format("%.2f", item.currentPrice)
            root.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemEntityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(items[position])

    override fun getItemCount(): Int = items.size
}
