package com.ainun170.harrypotterbooks

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ainun170.harrypotterbooks.databinding.ItemBookBinding
import com.bumptech.glide.Glide

class BOOKADAPTER(
    private var list: List<Book>,
    private val onItemClick: (Book) -> Unit
) : RecyclerView.Adapter<BOOKADAPTER.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    inner class ViewHolder(private val binding: ItemBookBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {

            itemView.setOnClickListener {
                onItemClick(book)
            }

            binding.txtTitle.text = book.title
            binding.txtDate.text = book.releaseDate

            Glide.with(binding.imgCover.context)
                .load(book.cover)
                .into(binding.imgCover)

        }

    }
    }
