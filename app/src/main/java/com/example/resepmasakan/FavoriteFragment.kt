package com.example.resepmasakan

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FavoriteFragment : Fragment() {

    private lateinit var adapter: FavoriteAdapter
    private val favoriteItems = mutableListOf<Item>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_favorite, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewFav)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = FavoriteAdapter(
            data = favoriteItems,

            onClickDetail = { item ->
                val intent = Intent(requireContext(), DetailActivity::class.java)
                intent.putExtra("title", item.title)
                intent.putExtra("ingredients", item.ingredients)
                intent.putExtra("steps", item.steps)
                intent.putExtra("imageRes", item.imageRes)
                startActivity(intent)
            },

            onToggleFavorite = { item ->
                FavoriteManager.toggle(requireContext(), item.title)
            }
        )

        recyclerView.adapter = adapter
        return view
    }

    override fun onResume() {
        super.onResume()
        loadFavorites()
    }

    private fun loadFavorites() {
        val favoriteTitles = FavoriteManager.getAll(requireContext())
        val allItems = RecipeData.getAll()

        favoriteItems.clear()
        favoriteItems.addAll(
            allItems.filter { favoriteTitles.contains(it.title) }
        )

        favoriteItems.forEach { it.isFavorite = true }
        adapter.notifyDataSetChanged()
    }
}