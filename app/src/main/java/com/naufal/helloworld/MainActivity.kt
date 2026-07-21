package com.naufal.helloworld

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import com.google.android.material.card.MaterialCardView

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val resultCard = findViewById<MaterialCardView>(R.id.resultCard)

        btnSubmit.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val nim = etNim.text.toString().trim()

            if (nama.isEmpty() || nim.isEmpty()) {
                Toast.makeText(this, getString(R.string.error_empty), Toast.LENGTH_SHORT).show()
            } else {
                val result = getString(
                    R.string.result_format,
                    getString(R.string.label_nama),
                    nama,
                    getString(R.string.label_nim),
                    nim
                )
                tvResult.text = result
                
                if (resultCard.visibility != android.view.View.VISIBLE) {
                    resultCard.alpha = 0f
                    resultCard.visibility = android.view.View.VISIBLE
                    resultCard.animate()
                        .alpha(1f)
                        .setDuration(500)
                        .setListener(null)
                }

                etNama.clearFocus()
                etNim.clearFocus()
            }
        }
    }
}
