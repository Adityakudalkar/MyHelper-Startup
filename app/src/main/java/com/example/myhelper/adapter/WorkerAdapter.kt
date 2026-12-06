package com.example.myhelper.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myhelper.R
import com.example.myhelper.model.Worker

/** Worker card with rating + distance (used under the map). */
class WorkerAdapter(
    private val items: List<Worker>,
    private val onClick: (Worker) -> Unit
) : RecyclerView.Adapter<WorkerAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val name: TextView = v.findViewById(R.id.tvWorkerName)
        val skill: TextView = v.findViewById(R.id.tvWorkerSkill)
        val rating: RatingBar = v.findViewById(R.id.ratingWorker)
        val ratingText: TextView = v.findViewById(R.id.tvWorkerRating)
        val distance: TextView = v.findViewById(R.id.tvWorkerDistance)
        val verified: TextView = v.findViewById(R.id.tvWorkerVerified)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_worker, parent, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val w = items[position]
        holder.name.text = w.name
        holder.skill.text = w.skill
        holder.rating.rating = w.rating
        holder.ratingText.text = "${w.rating} (${w.reviews})"
        holder.distance.text = "${w.distanceKm} km away"
        holder.verified.visibility = if (w.verified) View.VISIBLE else View.GONE
        holder.itemView.setOnClickListener { onClick(w) }
    }
}