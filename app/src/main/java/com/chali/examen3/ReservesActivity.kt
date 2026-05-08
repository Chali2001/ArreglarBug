package com.chali.examen3

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ReservesActivity : AppCompatActivity() {
    private lateinit var btnLogout: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reserves)
        btnLogout = findViewById(R.id.btnLogout)

        btnLogout.setOnClickListener {
            Toast.makeText(this, "Tancant sessio", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}