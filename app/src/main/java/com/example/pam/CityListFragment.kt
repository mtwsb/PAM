package com.example.pam

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch



class CityListFragment : Fragment() {

    private lateinit var adapter: CityListAdapter
    private var geolocationResponse: GeolocationResponse? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            geolocationResponse = it.getSerializable(GeolocationResponse::class.simpleName) as? GeolocationResponse
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.fragment_city_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recyclerView = view.findViewById<RecyclerView>(R.id.cityView)

        adapter = CityListAdapter(geolocationResponse!!.results,{city : GeolocationItem ->
            run {
                val weatherApi = WeatherApi.api

                viewLifecycleOwner.lifecycleScope.launch {
                    val weatherResponse = weatherApi.getWeather(city.latitude, city.longitude)
                    val weather = weatherResponse.current

                    ForecastFragment.transitionTo(requireActivity(), weather)
                }

            }
        })
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }

    companion object{

        fun transitionTo(fragmentActivity: FragmentActivity, geolocationResponse: GeolocationResponse, containerViewId: Int = R.id.fragmentContainerView2){
            val fragment = newInstance(geolocationResponse)
            val transaction = fragmentActivity.supportFragmentManager.beginTransaction()
            transaction.replace(containerViewId, fragment)
            transaction.addToBackStack(null)
            transaction.commit()
        }

        @JvmStatic
        fun newInstance(geolocationResponse: GeolocationResponse) =
            CityListFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(GeolocationResponse::class.simpleName, geolocationResponse)
                }
            }
    }
}
