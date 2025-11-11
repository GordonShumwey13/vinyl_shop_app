package com.example.vinylstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VinylAdapter(
    private val vinyls: List<Vinyl>,
    private val onVinylClick: (Vinyl) -> Unit
) : RecyclerView.Adapter<VinylAdapter.VinylViewHolder>() {

    inner class VinylViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        private val tvArtist: TextView = itemView.findViewById(R.id.tvArtist)
        private val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)

        fun bind(vinyl: Vinyl) {
            tvTitle.text = vinyl.title
            tvArtist.text = vinyl.artist
            tvPrice.text = "${vinyl.price} ₴"

            itemView.setOnClickListener {
                onVinylClick(vinyl)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VinylViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vinyl, parent, false)
        return VinylViewHolder(view)
    }

    override fun onBindViewHolder(holder: VinylViewHolder, position: Int) {
        holder.bind(vinyls[position])
    }

    override fun getItemCount() = vinyls.size
}