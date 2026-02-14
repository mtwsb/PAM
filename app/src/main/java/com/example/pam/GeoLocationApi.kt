package com.example.pam

import kotlinx.serialization.Serializable
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

public data class GeolocationResponse (val results: List<GeolocationItem>) : java.io.Serializable


public data class GeolocationItem (val latitude: Double, val longitude: Double, val name : String, val country : String) : java.io.Serializable

public interface GeoLocationApi {

    @GET("v1/search")
    suspend fun getLocation(
        @Query("name") name: String,

    ): GeolocationResponse

    companion object {

        val api: GeoLocationApi by lazy {
            Retrofit.Builder()
                .baseUrl("https://geocoding-api.open-meteo.com")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(GeoLocationApi::class.java)
        }
    }
}

