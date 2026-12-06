package com.example.myhelper.ui.customer

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.myhelper.MainActivity
import com.example.myhelper.R
import com.example.myhelper.adapter.WorkerAdapter
import com.example.myhelper.model.DummyData
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import kotlin.comparisons.compareBy
import kotlin.getValue

class NearbyWorkersFragment : Fragment(R.layout.fragment_nearby_workers), OnMapReadyCallback {

    companion object {
        fun newInstance(service: String) = NearbyWorkersFragment().apply {
            arguments = Bundle().apply { putString("service", service) }
        }
    }

    private val service get() = arguments?.getString("service").orEmpty()
    private val workers by lazy {
        DummyData.workers.filter { it.skill == service }
            .sortedWith(compareBy({ it.distanceKm }, { -it.rating }))
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.tvNearbyTitle).text = "Nearby $service"
        view.findViewById<View>(R.id.btnNearbyBack).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        view.findViewById<RecyclerView>(R.id.rvWorkers).adapter = WorkerAdapter(workers) { w ->
            (requireActivity() as? MainActivity)?.navigate(WorkerProfileFragment.newInstance(w.id))
        }

        val mapFragment = childFragmentManager.findFragmentById(R.id.mapFragment) as? SupportMapFragment
        mapFragment?.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(LatLng(18.5204, 73.8567), 13f))
        workers.forEach { w ->
            map.addMarker(
                MarkerOptions()
                    .position(LatLng(w.lat, w.lng))
                    .title(w.name)
                    .snippet("★ ${w.rating} • ${w.distanceKm} km")
            )?.tag = w.id
        }
        map.setOnInfoWindowClickListener { marker ->
            (marker.tag as? String)?.let { workerId ->
                (requireActivity() as? MainActivity)?.navigate(WorkerProfileFragment.newInstance(workerId))
            }
        }
    }
}