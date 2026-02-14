package com.example.pam

import com.google.gson.GsonBuilder
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import java.time.LocalDateTime
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor



public data class WeatherResponse (val latitude: Double, val longitude: Double, val current: CurrentWeather) : java.io.Serializable
public data class CurrentWeather (@SerializedName("temperature_2m") val temperature: Double, @SerializedName("weather_code") val weatherCode: WeatherCode, @SerializedName("wind_speed_10m")val windSpeed: Double, @SerializedName("wind_direction_10m")val windDirectionInDegrees: Double) : java.io.Serializable
public interface WeatherApi {

    @GET("v1/forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String = "temperature_2m,weather_code,wind_speed_10m,wind_direction_10m"

        ): WeatherResponse

    companion object {




        val api: WeatherApi by lazy {

            val logging = HttpLoggingInterceptor()
            logging.level = HttpLoggingInterceptor.Level.BODY

            val client = OkHttpClient.Builder()
                .addInterceptor(logging)
                .build()

            var gson = GsonBuilder()
                .registerTypeAdapter(WeatherCode::class.java, WeatherCodeDeserializer())
                .create()

            Retrofit.Builder()
                .baseUrl("https://api.open-meteo.com")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build()
                .create(WeatherApi::class.java)
        }
    }



}

