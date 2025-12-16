package com.example.resepmasakan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FavoriteAdapter(
    private val data: MutableList<Item>,
    private val onClickDetail: (Item) -> Unit,
    private val onToggleFavorite: (Item) -> Unit
) : RecyclerView.Adapter<FavoriteAdapter.FavoriteViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_fav, parent, false)
        return FavoriteViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        val item = data[position]

        holder.img.setImageResource(item.imageRes)
        holder.title.text = item.title

        holder.btnFav.setImageResource(
            if (item.isFavorite) R.drawable.ic_star
            else R.drawable.ic_nostar
        )

        holder.btnDetail.setOnClickListener {
            onClickDetail(item)
        }

        holder.btnFav.setOnClickListener {
            item.isFavorite = !item.isFavorite
            onToggleFavorite(item)
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = data.size

    class FavoriteViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgItem)
        val title: TextView = view.findViewById(R.id.tvItemTitle)
        val btnDetail: Button = view.findViewById(R.id.btnDetail)
        val btnFav: ImageView = view.findViewById(R.id.btnFav)
    }
}