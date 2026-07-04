package com.example.kostmanager

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var tvGreeting: TextView
    private lateinit var tvTotalRoom: TextView
    private lateinit var tvAvailableRoom: TextView
    private lateinit var btnRoomManagement: Button
    private lateinit var btnTenantManagement: Button
    private lateinit var btnPayment: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        tvGreeting = findViewById(R.id.tvGreeting)
        tvTotalRoom = findViewById(R.id.tvTotalRoom)
        tvAvailableRoom = findViewById(R.id.tvAvailableRoom)
        btnRoomManagement = findViewById(R.id.btnRoomManagement)
        btnTenantManagement = findViewById(R.id.btnTenantManagement)
        btnPayment = findViewById(R.id.btnPayment)

        loadDashboardData()
        setupButtonAction()
    }

    private fun loadDashboardData() {
        tvGreeting.text = "Halo, Pemilik Kost"
        tvTotalRoom.text = "20"
        tvAvailableRoom.text = "5"
    }

    private fun setupButtonAction() {
        btnRoomManagement.setOnClickListener {
            Toast.makeText(this, "Menu Manajemen Kamar dibuka", Toast.LENGTH_SHORT).show()
        }

        btnTenantManagement.setOnClickListener {
            Toast.makeText(this, "Menu Data Penyewa dibuka", Toast.LENGTH_SHORT).show()
        }

        btnPayment.setOnClickListener {
            Toast.makeText(this, "Menu Pembayaran dibuka", Toast.LENGTH_SHORT).show()
        }
    }
}