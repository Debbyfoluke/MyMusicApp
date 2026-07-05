package com.example.mymusicapp

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface Apiinterface {

    @Headers("x-rapidapi-key: c2ac480105msh726261312b724b1p19054ejsnaf6b5e7d9644", "x-rapidapi-host: deezerdevs-deezer.p.rapidapi.com")
    @GET("search")
    fun getData(@Query("q") query: String): Call<MyData>
}