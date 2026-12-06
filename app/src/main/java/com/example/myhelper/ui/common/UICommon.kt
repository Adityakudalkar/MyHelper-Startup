package com.example.myhelper.ui.common

import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import androidx.recyclerview.widget.RecyclerView
import com.example.myhelper.data.RowItem

class RowAdapter(private val items: List<RowItem>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return object : RecyclerView.ViewHolder(TextView(parent.context).apply {
            setPadding(16, 16, 16, 16)
        }) {}
    }
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {}
    override fun getItemCount() = items.size
}

class RateWorkerDialog : DialogFragment() {
    companion object {
        fun newInstance(name: String) = RateWorkerDialog()
    }
}
