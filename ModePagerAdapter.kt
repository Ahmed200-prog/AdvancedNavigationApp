// Student Name: Ahmed Alnajjar | Student ID: 1301215200
package com.example.advancednavigationapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.advancednavigationapp.databinding.ItemModePageBinding

class ModePagerAdapter(
    private val tabs: List<Pair<String, String>>
) : RecyclerView.Adapter<ModePagerAdapter.PageViewHolder>() {

    inner class PageViewHolder(val binding: ItemModePageBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PageViewHolder {
        val binding = ItemModePageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PageViewHolder, position: Int) {
        val (title, description) = tabs[position]
        holder.binding.tvTabTitle.text = title
        holder.binding.tvTabDescription.text = description
    }

    override fun getItemCount(): Int = tabs.size
}
