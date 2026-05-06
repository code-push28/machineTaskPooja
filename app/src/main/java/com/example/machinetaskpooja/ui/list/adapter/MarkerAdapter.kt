package com.example.machinetaskpooja.ui.list.adapter

import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.machinetaskpooja.R
import com.example.machinetaskpooja.data.local.MarkerEntity

class MarkerAdapter(
    private val onDelete: (MarkerEntity) -> Unit
) : RecyclerView.Adapter<MarkerAdapter.VH>() {

    private var list = listOf<MarkerEntity>()

    fun submitList(newList: List<MarkerEntity>) {
        list = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = android.view.LayoutInflater.from(parent.context)
            .inflate(R.layout.item_marker, parent, false)

        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {

        private val tvLat: TextView = view.findViewById(R.id.tvLat)
        private val tvLng: TextView = view.findViewById(R.id.tvLng)
        private val ivDelete: ImageView = view.findViewById(R.id.ivDelete)

        fun bind(item: MarkerEntity) {

            tvLat.text = "Lat ${item.lat}"
            tvLng.text = "Lng ${item.lng}"

            ivDelete.setOnClickListener {
                onDelete(item)
            }
        }
    }
}