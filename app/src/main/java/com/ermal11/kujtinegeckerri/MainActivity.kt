package com.ermal11.kujtinegeckerri

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ProgressBar

class MainActivity : Activity() {
    private val handler = Handler(Looper.getMainLooper())
    private var progress = 0
    private lateinit var progressBar: ProgressBar
    private lateinit var percent: TextView
    private val tick = object : Runnable {
        override fun run() {
            if (progress < 100) {
                progress = (progress + 2).coerceAtMost(100)
                progressBar.progress = progress
                percent.text = "$progress%"
                handler.postDelayed(this, 80)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(10, 18, 38)
        window.navigationBarColor = Color.rgb(10, 18, 38)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(10, 18, 38))
        }
        val title = TextView(this).apply {
            text = "Kujt i ngec Kerri"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            typeface = android.graphics.Typeface.create("sans-serif-medium", android.graphics.Typeface.BOLD)
        }
        val loading = TextView(this).apply {
            text = "Loading..."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 22, 0, 14)
        }
        progressBar = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply {
            max = 100
            progress = 0
            progressTintList = android.content.res.ColorStateList.valueOf(Color.rgb(64, 145, 255))
            progressBackgroundTintList = android.content.res.ColorStateList.valueOf(Color.rgb(39, 53, 78))
        }
        percent = TextView(this).apply {
            text = "0%"
            textSize = 14f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 0)
        }
        root.addView(title, LinearLayout.LayoutParams(-1, -2))
        root.addView(loading, LinearLayout.LayoutParams(-1, -2))
        root.addView(progressBar, LinearLayout.LayoutParams(-1, 8))
        root.addView(percent, LinearLayout.LayoutParams(-1, -2))
        setContentView(root)
        handler.postDelayed(tick, 80)
    }

    override fun onDestroy() {
        handler.removeCallbacks(tick)
        super.onDestroy()
    }
}
