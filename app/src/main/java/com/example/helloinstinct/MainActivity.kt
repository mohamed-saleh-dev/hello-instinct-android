package com.example.helloinstinct

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val text = TextView(this).apply {
            text = "Hello from a local build!"
            textSize = 22f
            gravity = Gravity.CENTER
        }
        setContentView(text)
    }
}
