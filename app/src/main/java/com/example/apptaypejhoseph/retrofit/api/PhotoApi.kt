package com.example.apptaypejhoseph.retrofit.api

import com.example.apptaypejhoseph.retrofit.model.Photo
import retrofit2.Call
import retrofit2.http.GET

interface PhotoApi {
    @GET("photos")
    fun obtenerFotos(): Call<List<Photo>>
}