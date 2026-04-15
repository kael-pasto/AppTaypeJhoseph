package com.example.apptaypejhoseph.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.apptaypejhoseph.retrofit.model.Photo
import com.example.apptaypejhoseph.databinding.ItemPhotoBinding


class PhotoAdapter(private var lista: List<Photo>) :
    RecyclerView.Adapter<PhotoAdapter.PhotoViewHolder>() {

    inner class PhotoViewHolder(val binding: ItemPhotoBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PhotoViewHolder {
        val binding = ItemPhotoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PhotoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PhotoViewHolder, position: Int) {
        val foto = lista[position]

        holder.binding.tvAlbumId.text = "Album ID: ${foto.albumId}"
        holder.binding.tvId.text = "ID: ${foto.id}"
        holder.binding.tvTitle.text = foto.title

        Glide.with(holder.itemView.context)
            .load(foto.thumbnailUrl)
            .into(holder.binding.imgThumbnail)
    }

    override fun getItemCount(): Int = lista.size

    fun actualizar(nuevaLista: List<Photo>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}