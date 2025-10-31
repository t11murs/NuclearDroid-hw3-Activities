package com.example.nucleardroid_hw3_activities

import android.content.Intent
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ActivityB : AppCompatActivity() {

    companion object { private const val STATE_BG = "state_bg" }

    private var bgColor: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_b)

        val root: View = findViewById(R.id.rootB)

        bgColor = if (savedInstanceState == null) {
            intent.getStringExtra(ActivityA.EXTRA_HEX)?.let { hex ->
                try { android.graphics.Color.parseColor(hex) } catch (_: IllegalArgumentException) { null }
            }
        } else {
            if (savedInstanceState.containsKey(STATE_BG)) savedInstanceState.getInt(STATE_BG) else null
        }

        bgColor?.let(root::setBackgroundColor)

        findViewById<Button>(R.id.btnOpenC).setOnClickListener {
            startActivity(Intent(this, ActivityC::class.java))
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        val root: View = findViewById(R.id.rootB)
        val color = (root.background as? ColorDrawable)?.color ?: bgColor
        if (color != null) outState.putInt(STATE_BG, color)
    }
}