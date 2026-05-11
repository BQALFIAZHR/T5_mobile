package com.example.tugas5.network

import com.example.tugas5.model.ApiResponse
import com.example.tugas5.model.LoginRequest
import com.example.tugas5.model.LoginResponse
import com.example.tugas5.model.Pasien
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Header

interface ApiService {
    @POST("api/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("api/pasien")
    suspend fun getPasien(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<Pasien>>>
}