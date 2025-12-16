package com.example.resepmasakan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RecipeAdapter(
    private val data: List<Item>,
    private val onClickItem: (Item) -> Unit
) : RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecipeViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recipe, parent, false)

        return RecipeViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: RecipeViewHolder,
        position: Int
    ) {
        val item = data[position]

        holder.imgRecipe.setImageResource(item.imageRes)
        holder.tvTitle.text = item.title

        holder.btnDetail.setOnClickListener {
            onClickItem(item)
        }
    }

    override fun getItemCount(): Int = data.size

    class RecipeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgRecipe: ImageView = view.findViewById(R.id.imgRecipe)
        val tvTitle: TextView = view.findViewById(R.id.resepTitle)
        val btnDetail: Button = view.findViewById(R.id.btnDetail)
    }
}