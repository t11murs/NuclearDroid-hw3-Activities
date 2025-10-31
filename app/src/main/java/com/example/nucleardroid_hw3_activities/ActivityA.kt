package com.example.nucleardroid_hw3_activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ActivityA : AppCompatActivity() {

    private lateinit var etColor: EditText
    private var currentHex: String? = null

    companion object {
        const val EXTRA_HEX = "extra_hex"
        private const val STATE_HEX = "state_hex"
        private val HEX_REGEX = Regex("^#[0-9A-Fa-f]{6}$")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_a)

        etColor = findViewById(R.id.etColor)

        currentHex = savedInstanceState?.getString(STATE_HEX)
        currentHex?.let(etColor::setText)

        findViewById<Button>(R.id.btnGenerate).setOnClickListener {
            val hex = randomColor().toHex()
            currentHex = hex
            etColor.setText(hex)
        }

        findViewById<Button>(R.id.btnOpenB).setOnClickListener {
            val typed = etColor.text?.toString()?.trim().orEmpty()
            val valid = typed.takeIf { HEX_REGEX.matches(it) }
            if (typed.isNotEmpty() && valid == null) {
                etColor.error = "Формат #RRGGBB"
                Toast.makeText(this, "Невалидный HEX, используем предыдущий (если был)", Toast.LENGTH_SHORT).show()
            }
            currentHex = valid ?: currentHex

            startActivity(
                Intent(this, ActivityB::class.java).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                    currentHex?.let { putExtra(EXTRA_HEX, it) }
                }
            )
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(STATE_HEX, etColor.text.toString())
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        Toast.makeText(this, "ActivityA.onNewIntent()", Toast.LENGTH_SHORT).show()
    }
}