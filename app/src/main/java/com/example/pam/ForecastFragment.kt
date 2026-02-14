package com.example.pam

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.FragmentActivity



class ForecastFragment : Fragment() {
    private var weatherInfo : CurrentWeather? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            weatherInfo = it.getSerializable("weatherinfo") as? CurrentWeather
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_forecast, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val currentTempView = view.findViewById<TextView>(R.id.tvCurrentTemperature)
        currentTempView?.text = weatherInfo?.temperature.toString()

        val weatherIcon = view.findViewById<ImageView>(R.id.weatherIcon)
        val weatherIconResource = weatherInfo?.weatherCode?.iconResource ?: R.drawable.sunny
        weatherIcon.setImageResource(weatherIconResource)

        val windDirectionIcon = view.findViewById<ImageView>(R.id.windDirectionIcon)
        windDirectionIcon.rotation = weatherInfo?.windDirectionInDegrees?.toFloat() ?: 0f

        val windSpeedTextView = view.findViewById<TextView>(R.id.tvWindSpeed)
        windSpeedTextView.text = "${weatherInfo?.windSpeed} km/h"
    }

    companion object {

        fun transitionTo(fragmentActivity: FragmentActivity, weather: CurrentWeather, containerViewId: Int = R.id.fragmentContainerView2){
            val fragment = newInstance(weather)
            val transaction = fragmentActivity.supportFragmentManager.beginTransaction()
            transaction.replace(containerViewId, fragment)
            transaction.addToBackStack(null)
            transaction.commit()
        }
        @JvmStatic
        fun newInstance(weather: CurrentWeather) =
            ForecastFragment().apply {
                    arguments = Bundle().apply {
                        putSerializable("weatherinfo", weather)
                }
            }
    }
}