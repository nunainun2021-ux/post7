package com.ainun170.harrypotterbooks

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val book = intent.getSerializableExtra("BOOK_DATA") as Book

        Glide.with(this)
            .load(book.cover)
            .into(findViewById(R.id.imgCover))

        findViewById<TextView>(R.id.txtTitle).text = book.title
        findViewById<TextView>(R.id.txtDate).text = book.releaseDate
        findViewById<TextView>(R.id.txtDesc).text = book.description
        findViewById<TextView>(R.id.txtPages).text = "Pages: ${book.pages}"

        }
    }
