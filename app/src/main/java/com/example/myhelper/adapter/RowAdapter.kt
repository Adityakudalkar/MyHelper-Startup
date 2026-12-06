package com.example.myhelper.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myhelper.R
import com.example.myhelper.model.RowItem

class RowAdapter(
    private val items: List<RowItem>,
    private val onClick: ((RowItem) -> Unit)? = null
) : RecyclerView.Adapter<RowAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val title: TextView = v.findViewById(R.id.tvRowTitle)
        val subtitle: TextView = v.findViewById(R.id.tvRowSubtitle)
        val trailing: TextView = v.findViewById(R.id.tvRowTrailing)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_row, parent, false))

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.title.text = item.title
        holder.subtitle.text = item.subtitle
        holder.trailing.text = item.trailing
        holder.trailing.visibility = if (item.trailing.isNotEmpty()) View.VISIBLE else View.GONE
        holder.itemView.setOnClickListener { onClick?.invoke(item) }
    }
}
