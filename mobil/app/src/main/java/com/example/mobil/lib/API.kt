package com.example.mobil.lib

import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Body
import retrofit2.http.Path

interface API {
    @GET("/api/poszt")
    suspend fun getPosztok(): List<Poszt>

    @POST("/api/poszt")
    suspend fun createPoszt(@Body ujPoszt: UjPoszt): Poszt
}