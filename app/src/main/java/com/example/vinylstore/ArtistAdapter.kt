package com.example.vinylstore

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.vinylstore.databinding.ItemArtistBinding

class ArtistAdapter(
    private val artists: List<Artist>
) : RecyclerView.Adapter<ArtistAdapter.ArtistViewHolder>() {

    class ArtistViewHolder(val binding: ItemArtistBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArtistViewHolder {
        val binding = ItemArtistBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ArtistViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ArtistViewHolder, position: Int) {
        val artist = artists[position]
        with(holder.binding) {
            tvName.text = artist.name
            tvGenre.text = artist.genre
            tvAlbums.text = "Альбоми: ${artist.albumsCount}"
        }
    }

    override fun getItemCount() = artists.size
}