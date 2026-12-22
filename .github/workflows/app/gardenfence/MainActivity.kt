package com.example.gardenfence

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etWidth: EditText
    private lateinit var etLength: EditText
    private lateinit var btnCalculate: Button
    private lateinit var btnClear: Button
    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etWidth = findViewById(R.id.etWidth)
        etLength = findViewById(R.id.etLength)
        btnCalculate = findViewById(R.id.btnCalculate)
        btnClear = findViewById(R.id.btnClear)
        tvResult = findViewById(R.id.tvResult)

        btnCalculate.setOnClickListener {
            calculateFence()
        }

        btnClear.setOnClickListener {
            clearAll()
        }
    }

    private fun calculateFence() {
        val width = etWidth.text.toString().trim().toIntOrNull()
        val length = etLength.text.toString().trim().toIntOrNull()

        if (width == null || width !in 1..1000 || length == null || length !in 1..1000) {
            clearOldResult()
            val message = "กรุณากรอกความกว้างและความยาวเป็นจำนวนเต็ม 1–1,000 เมตร"
            tvResult.text = message
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            return
        }

        val fenceLength = 2 * (width + length)
        tvResult.text = "ความยาวรั้ว: $fenceLength เมตร"
    }

    private fun clearOldResult() {
        tvResult.text = "ความยาวรั้ว: - เมตร"
    }

    private fun clearAll() {
        etWidth.text.clear()
        etLength.text.clear()
        clearOldResult()
        etWidth.requestFocus()
    }
}
