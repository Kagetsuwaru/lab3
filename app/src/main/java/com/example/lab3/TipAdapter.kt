package com.example.lab3

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class TipAdapter(
    private val tips: List<Tip>,
    private val onItemClick: (Tip) -> Unit
) : RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: CardView = itemView.findViewById(R.id.cardView)
        val tvDay: TextView = itemView.findViewById(R.id.tvDay)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvShortDescription: TextView = itemView.findViewById(R.id.tvShortDescription)
        val ivImage: ImageView = itemView.findViewById(R.id.ivImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]

        holder.tvDay.text = "Day ${tip.day}"
        holder.tvTitle.text = tip.title
        holder.tvShortDescription.text = tip.shortDescription
        holder.ivImage.setImageResource(tip.imageResId)

        holder.cardView.setOnClickListener {
            onItemClick(tip)
        }
    }

    override fun getItemCount() = tips.size
}