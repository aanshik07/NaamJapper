package com.example.naamjapper

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color

class MainActivity : Activity() {

    private var count = 0
    private lateinit var counter: TextView
    private lateinit var jaapButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.rgb(255, 240, 245))
        }

        val title = TextView(this).apply {
            text = "🌸 श्री राधे 🌸"
            textSize = 32f
            setTextColor(Color.rgb(170, 70, 110))
            gravity = Gravity.CENTER
        }

        counter = TextView(this).apply {
            text = "0 / 108"
            textSize = 42f
            setTextColor(Color.rgb(130, 60, 90))
            gravity = Gravity.CENTER
            setPadding(20, 50, 20, 50)
        }

        jaapButton = Button(this).apply {
            text = "राधे राधे"
            textSize = 26f
            setOnClickListener {
                if (count < 108) count++
                counter.text = "$count / 108"
                if (count == 108) {
                    text = "जय श्री राधे! ❤️"
                }
            }
        }

        layout.addView(title)
        layout.addView(counter)
        layout.addView(jaapButton)

        setContentView(layout)
    }
}
