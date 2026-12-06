package com.example.myhelper.FragmentWorker

import android.os.Bundle
import android.view.View
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.myhelper.MainActivity
import com.example.myhelper.R
import com.example.myhelper.data.DummyData
import com.example.myhelper.data.RowItem
import com.example.myhelper.FragmentWorker.common.ChatFragment
import com.example.myhelper.ui.common.RateWorkerDialog
import com.example.myhelper.ui.common.RowAdapter

/** Customer views a worker: experience, uploaded proof documents, reviews. */
class WorkerProfileFragment : Fragment(R.layout.fragment_worker_profile) {

    companion object {
        fun newInstance(workerId: String) = WorkerProfileFragment().apply {
            arguments = Bundle().apply { putString("id", workerId) }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val w = DummyData.workers.firstOrNull { it.id == arguments?.getString("id") } ?: return

        view.findViewById<TextView>(R.id.tvProfName).text = w.name
        view.findViewById<TextView>(R.id.tvProfSkill).text = "${w.skill} • ${w.distanceKm} km away"
        view.findViewById<RatingBar>(R.id.ratingProfile).rating = w.rating
        view.findViewById<TextView>(R.id.tvProfRating).text = "${w.rating} (${w.reviews} reviews)"
        view.findViewById<TextView>(R.id.tvProfVerified).visibility =
            if (w.verified) View.VISIBLE else View.GONE
        view.findViewById<TextView>(R.id.tvProfExperience).text = w.experience

        val docs = mutableListOf(
            RowItem("Brand Training Certificate", "Uploaded by worker", if (w.verified) "Verified" else "Pending"),
            RowItem("Diploma Certificate", "Uploaded by worker", if (w.verified) "Verified" else "Pending")
        )
        view.findViewById<RecyclerView>(R.id.rvProofDocs).adapter = RowAdapter(docs)
        view.findViewById<RecyclerView>(R.id.rvProfReviews).adapter =
            RowAdapter(DummyData.reviews.toMutableList())

        view.findViewById<View>(R.id.btnProfBack).setOnClickListener { parentFragmentManager.popBackStack() }
        view.findViewById<View>(R.id.btnProfChat).setOnClickListener {
            (requireActivity() as MainActivity).navigate(ChatFragment.newInstance(w.name))
        }
        view.findViewById<View>(R.id.btnProfBook).setOnClickListener {
            // TODO: create booking in backend
            Toast.makeText(requireContext(), "Request sent to ${w.name}", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<View>(R.id.btnProfRate).setOnClickListener {
            RateWorkerDialog.newInstance(w.name).show(childFragmentManager, "rate")
        }
    }
}