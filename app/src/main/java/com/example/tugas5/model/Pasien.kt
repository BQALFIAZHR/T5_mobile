package com.example.tugas5.model


data class Pasien(
    val id: Int,
    val nama: String,
    val jenis_kelamin: String,
    val alamat: String
)

data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T?
)


data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val data: LoginData?
)

data class LoginData(
    val token: String,
    val user: UserAccount
)

data class UserAccount(
    val id: Int,
    val name: String,
    val email: String
)