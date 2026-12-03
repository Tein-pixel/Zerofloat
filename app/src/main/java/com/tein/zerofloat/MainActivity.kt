package com.tein.zerofloat

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        render()
    }

    override fun onResume() {
        super.onResume()
        if (::status.isInitialized) updateStatus()
    }

    private fun render() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 36, 28, 28)
            setBackgroundColor(Color.rgb(15, 18, 25))
        }

        val title = TextView(this).apply {
            text = "ZeroFloat"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        root.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "Floating notes, sederhana dan transparan."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 28)
        }
        root.addView(subtitle, matchWrap())

        status = TextView(this).apply {
            textSize = 14f
            setTextColor(Color.rgb(170, 195, 235))
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 24)
        }
        root.addView(status, matchWrap())

        root.addView(actionButton("Izinkan tampil di atas aplikasi lain") {
            if (!Settings.canDrawOverlays(this)) {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                )
            } else {
                updateStatus()
            }
        }, matchWrap())

        root.addView(actionButton("Mulai floating bubble") {
            if (!Settings.canDrawOverlays(this)) {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                )
            } else {
                startService(Intent(this, FloatingService::class.java).setAction(FloatingService.ACTION_START))
                updateStatus()
            }
        }, matchWrap())

        root.addView(actionButton("Hentikan floating bubble") {
            stopService(Intent(this, FloatingService::class.java))
            updateStatus()
        }, matchWrap())

        val note = TextView(this).apply {
            text = "Bubble tetap terlihat saat aktif. Geser untuk memindahkan, ketuk untuk membuka catatan."
            textSize = 12f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 0)
        }
        root.addView(note, matchWrap())
        setContentView(root)
        updateStatus()
    }

    private fun updateStatus() {
        if (!::status.isInitialized) return
        status.text = if (Settings.canDrawOverlays(this)) {
            "Izin overlay: aktif"
        } else {
            "Izin overlay: belum diberikan"
        }
    }

    private fun actionButton(label: String, action: () -> Unit): Button =
        Button(this).apply {
            text = label
            isAllCaps = false
            setOnClickListener { action() }
        }

    private fun matchWrap() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )
}
