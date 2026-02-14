package com.example.pam

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch


class SearchCity : Fragment() {
    private lateinit var locationClient: FusedLocationProviderClient


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        locationClient = LocationServices.getFusedLocationProviderClient(requireActivity())

        return inflater.inflate(R.layout.fragment_search_city, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val geolocationApi = GeoLocationApi.api
        val button2 = view.findViewById<Button>(R.id.btnSearch)
        val editTextText2 = view.findViewById<EditText>(R.id.tvCity)
        val btnCurrentLocation = view.findViewById<Button>(R.id.btnCurrentLocation)
        btnCurrentLocation.setOnClickListener {
            checkPermissionAndGetLocation()
        }

        button2.setOnClickListener {
            handleButton2Click(editTextText2, geolocationApi)
        }
    }

    private fun checkPermissionAndGetLocation() {
        if (ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED) {

            requestPermissions(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 100)
        } else {
            getLocation()
        }
    }

    private fun getLocation() {
        if (ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED) {

            locationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, CancellationTokenSource().token).addOnSuccessListener { location: Location? ->
                if (location != null) {
                    val weatherApi = WeatherApi.api
                    viewLifecycleOwner.lifecycleScope.launch {
                        val weatherResponse = weatherApi.getWeather(location.latitude, location.longitude)
                        ForecastFragment.transitionTo(requireActivity(), weatherResponse.current)

                    }

                }
            }
        }
    }

    private fun handleButton2Click(
        tvCity: EditText?,
        geolocationApi: GeoLocationApi
    ) {
        val inputContent = tvCity?.text.toString()

        if (inputContent.isNotEmpty()) {
            viewLifecycleOwner.lifecycleScope.launch {
                try {
                    val response = geolocationApi.getLocation(inputContent)

                    CityListFragment.transitionTo(requireActivity(), response)
                } catch (e: Exception) {


                }
            }
        }
    }


}
