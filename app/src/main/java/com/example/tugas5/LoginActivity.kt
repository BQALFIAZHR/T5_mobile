package com.example.tugas5

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.tugas5.model.LoginRequest
import com.example.tugas5.network.RetrofitClient
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email dan Password tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            prosesLogin(email, password)
        }
    }

    private fun prosesLogin(emailInput: String, passwordInput: String) {
        lifecycleScope.launch {
            try {

                val request = LoginRequest(email = emailInput, password = passwordInput)


                val response = RetrofitClient.apiService.login(request)

                if (response.isSuccessful) {
                    val namaUser = response.body()?.data?.user?.name ?: "User"
                    val token = response.body()?.data?.token ?: ""


                    val sharedPref = getSharedPreferences("APP_PREFS", MODE_PRIVATE)
                    sharedPref.edit().putString("TOKEN", token).apply()

                    Toast.makeText(this@LoginActivity, "Selamat datang, $namaUser!", Toast.LENGTH_LONG).show()

                    val intent = Intent(this@LoginActivity, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {

                    Toast.makeText(this@LoginActivity, "Gagal: Email atau password salah", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@LoginActivity, "Koneksi Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}