package com.example.resepmasakan

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewRecipe)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val listRecipe = RecipeData.getAll()

        recyclerView.adapter = RecipeAdapter(RecipeData.getAll()) { item ->
            val intent = Intent(requireContext(), DetailActivity::class.java)
            intent.putExtra("title", item.title)
            intent.putExtra("ingredients", item.ingredients)
            intent.putExtra("steps", item.steps)
            intent.putExtra("imageRes", item.imageRes)
            startActivity(intent)
        }

        return view
    }
}