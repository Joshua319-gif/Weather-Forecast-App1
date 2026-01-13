package com.example.weatherforecastapp.network

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query
import com.example.weatherforecastapp.model.WeatherResponse


interface WeatherApi {

    @GET("weather")
    fun getWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): Call<WeatherResponse>
}
