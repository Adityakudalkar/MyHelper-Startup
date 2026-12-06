package com.example.myhelper

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.myhelper.databinding.ActivityMainBinding
import com.example.myhelper.Fragment.CustomerHomeFragment
import com.example.myhelper.Fragment.CustomerBookingsFragment
import com.example.myhelper.Fragment.CustomerProfileFragment
import com.example.myhelper.FragmentWorker.ProviderHomeFragment
import com.example.myhelper.FragmentWorker.ProviderEarningsFragment
import com.example.myhelper.FragmentWorker.ProviderProfileFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var userRole: String = "CUSTOMER"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences("AppSession", Context.MODE_PRIVATE)
        userRole = prefs.getString("USER_ROLE", "CUSTOMER") ?: "CUSTOMER"

        setupRoleBasedNavigation()
    }

    private fun setupRoleBasedNavigation() {
        binding.bottomNavigation.menu.clear()

        if (userRole == "PROVIDER") {
            // Load Mechanic Partner Navigation
            binding.bottomNavigation.inflateMenu(R.menu.menu_bottom_provider)
            loadFragment(ProviderHomeFragment())

            binding.bottomNavigation.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_provider_dashboard -> loadFragment(ProviderHomeFragment())
                    R.id.nav_provider_earnings -> loadFragment(ProviderEarningsFragment())
                    R.id.nav_provider_profile -> loadFragment(ProviderProfileFragment())
                    else -> false
                }
            }
        } else {
            // Load Customer Navigation
            binding.bottomNavigation.inflateMenu(R.menu.menu_bottom_customer)
            loadFragment(CustomerHomeFragment())

            binding.bottomNavigation.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_customer_home -> loadFragment(CustomerHomeFragment())
                    R.id.nav_customer_bookings -> loadFragment(CustomerBookingsFragment())
                    R.id.nav_customer_profile -> loadFragment(CustomerProfileFragment())
                    else -> false
                }
            }
        }
    }

    private fun loadFragment(fragment: Fragment): Boolean {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
        return true
    }

    fun navigate(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }
}