package com.example.tugas5

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tugas5.adapter.PasienAdapter
import com.example.tugas5.network.RetrofitClient
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        fetchPasienData()
    }

    private fun fetchPasienData() {
        lifecycleScope.launch {
            try {
                val sharedPref = getSharedPreferences("APP_PREFS", MODE_PRIVATE)
                val token = sharedPref.getString("TOKEN", "") ?: ""


                val response = RetrofitClient.apiService.getPasien("Bearer $token")

                if (response.isSuccessful) {
                    val data = response.body()?.data ?: emptyList()
                    recyclerView.adapter = PasienAdapter(data)


                    if (data.isEmpty()) {
                        Toast.makeText(this@MainActivity, "Data pasien di server masih kosong", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Log.e("API_ERROR", "Gagal ambil data: ${response.code()}")
                    Toast.makeText(this@MainActivity, "Gagal memuat data. Sesi mungkin habis.", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", e.message.toString())
            }
        }
    }
}