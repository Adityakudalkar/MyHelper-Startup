package com.example.myhelper.ui.customer

import android.os.Bundle
import android.view.View
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.myhelper.MainActivity
import com.example.myhelper.R
import com.example.myhelper.adapter.RowAdapter
import com.example.myhelper.model.DummyData
import com.example.myhelper.model.RowItem
import com.example.myhelper.ui.common.ChatFragment
import com.example.myhelper.ui.common.RateWorkerDialog

/** Customer views a worker: experience, uploaded proof documents, reviews. */
class WorkerProfileFragment : Fragment(R.layout.fragment_worker_profile) {

    companion object {
        fun newInstance(workerId: String) = WorkerProfileFragment().apply {
            arguments = Bundle().apply { putString("id", workerId) }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val worker = DummyData.workers.firstOrNull { it.id == arguments?.getString("id") } ?: return

        view.findViewById<TextView>(R.id.tvProfName).text = worker.name
        view.findViewById<TextView>(R.id.tvProfSkill).text = "${worker.skill} • ${worker.distanceKm} km away"
        view.findViewById<RatingBar>(R.id.ratingProfile).rating = worker.rating
        view.findViewById<TextView>(R.id.tvProfRating).text = "${worker.rating} (${worker.reviews} reviews)"
        view.findViewById<TextView>(R.id.tvProfVerified).visibility =
            if (worker.verified) View.VISIBLE else View.GONE
        view.findViewById<TextView>(R.id.tvProfExperience).text = worker.experience

        val status = if (worker.verified) "Verified" else "Pending"
        val docs = mutableListOf(
            RowItem("Brand Training Certificate", "Uploaded by worker", status),
            RowItem("Diploma Certificate", "Uploaded by worker", status)
        )
        view.findViewById<RecyclerView>(R.id.rvProofDocs).adapter = RowAdapter(docs)
        view.findViewById<RecyclerView>(R.id.rvProfReviews).adapter =
            RowAdapter(DummyData.reviews.toMutableList() as MutableList<RowItem>)

        view.findViewById<View>(R.id.btnProfBack).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        view.findViewById<View>(R.id.btnProfChat).setOnClickListener {
            (requireActivity() as MainActivity).navigate(ChatFragment.newInstance(worker.name))
        }
        view.findViewById<View>(R.id.btnProfBook).setOnClickListener {
            // TODO: create booking in backend
            Toast.makeText(requireContext(), "Request sent to ${worker.name}", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<View>(R.id.btnProfRate).setOnClickListener {
            RateWorkerDialog.newInstance(worker.name).show(childFragmentManager, "rate")
        }
    }
}