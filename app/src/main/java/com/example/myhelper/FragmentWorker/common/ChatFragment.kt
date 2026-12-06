package com.example.myhelper.FragmentWorker.common

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class ChatFragment : Fragment() {
    companion object {
        fun newInstance(name: String) = ChatFragment().apply {
            arguments = Bundle().apply { putString("name", name) }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val name = arguments?.getString("name") ?: "Chat"
        return TextView(requireContext()).apply {
            text = "Chat with $name"
            textSize = 20f
            setPadding(32, 32, 32, 32)
        }
    }
}
