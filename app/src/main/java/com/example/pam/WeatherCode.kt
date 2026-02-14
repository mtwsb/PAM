package com.example.pam

import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import java.lang.reflect.Type


enum class WeatherCode(val range: IntRange, val iconResource: Int) {
    NO_PRECIPITATION(0..19, R.drawable.sunny),
    PAST_HOUR(20..29, R.drawable.sunny),
    DUSTSNOW(30..39, R.drawable.misty),
    FOG(40..49, R.drawable.misty),
    RAIN(50..80, R.drawable.rainy),
    THUNDER(81..99,R.drawable.storm);

    companion object {
        fun fromCode(code: Int): WeatherCode? {
            return WeatherCode.entries.find{ code in it.range}
        }
    }
}

class WeatherCodeDeserializer : JsonDeserializer<WeatherCode> {
    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext?
    ): WeatherCode? {
        val weatherCodeValue = json?.asInt

        if (weatherCodeValue != null)
            return WeatherCode.fromCode(weatherCodeValue)

        return null

    }
}