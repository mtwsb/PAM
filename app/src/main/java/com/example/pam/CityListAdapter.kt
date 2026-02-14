package com.example.pam

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CityListAdapter(private val cityList: List<GeolocationItem>, val onItemClick: (GeolocationItem) -> Unit) :
 RecyclerView.Adapter<CityListAdapter.CityListHolder>() {

    inner class CityListHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.tvName)
        val countryTextView: TextView = itemView.findViewById(R.id.tvCountry)
        fun bind(item: GeolocationItem) {
            nameTextView.text = item.name
            countryTextView.text = item.country

            itemView.setOnClickListener {
                onItemClick(item)
            }
        }

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CityListHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cityitem, parent, false)
        return CityListHolder(view)
    }

    override fun onBindViewHolder(holder: CityListHolder, position: Int) {
        holder.bind(cityList[position])
    }

    override fun getItemCount(): Int = cityList.size
}