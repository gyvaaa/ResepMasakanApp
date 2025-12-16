package com.example.resepmasakan

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(s: Bundle?) {
        super.onCreate(s)
        setContentView(R.layout.activity_detail)

        val img = findViewById<ImageView>(R.id.imgDetail)
        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvBahan = findViewById<TextView>(R.id.tvBahan)
        val tvCara = findViewById<TextView>(R.id.tvCara)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnFav = findViewById<ImageView>(R.id.btnFavorite)

        val title = intent.getStringExtra("title") ?: ""
        val bahan = intent.getStringExtra("ingredients") ?: ""
        val cara = intent.getStringExtra("steps") ?: ""
        val imgRes = intent.getIntExtra("imageRes", R.mipmap.ic_launcher)

        tvTitle.text = title
        tvBahan.text = bahan
        tvCara.text = cara
        img.setImageResource(imgRes)

        btnBack.setOnClickListener { finish() }

        var isFavorite = FavoriteManager.isFavorite(this, title)
        updateFavIcon(btnFav, isFavorite)

        btnFav.setOnClickListener {
            FavoriteManager.toggle(this, title)
            isFavorite = !isFavorite
            updateFavIcon(btnFav, isFavorite)
        }
    }

    private fun updateFavIcon(btn: ImageView, isFav: Boolean) {
        btn.setImageResource(
            if (isFav) R.drawable.ic_star
            else R.drawable.ic_nostar
        )
    }
}