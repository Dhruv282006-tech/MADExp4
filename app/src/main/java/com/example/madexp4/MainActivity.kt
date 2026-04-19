package com.example.madexp4

import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var gestureDetector: GestureDetector

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnClick = findViewById<Button>(R.id.btnClick)
        val btnLong = findViewById<Button>(R.id.btnLong)
        val btnMulti = findViewById<Button>(R.id.btnMulti)
        val tvGesture = findViewById<TextView>(R.id.tvGesture)

        // 🔹 Click Event
        btnClick.setOnClickListener {
            Toast.makeText(this, "Button Clicked!", Toast.LENGTH_SHORT).show()
        }

        // 🔹 Long Press Event
        btnLong.setOnLongClickListener {
            Toast.makeText(this, "Long Press Detected!", Toast.LENGTH_SHORT).show()
            true
        }

        // 🔹 Multiple Action Button
        btnMulti.setOnClickListener {
            Toast.makeText(this, "Multi Button Click", Toast.LENGTH_SHORT).show()
        }

        btnMulti.setOnLongClickListener {
            Toast.makeText(this, "Multi Button Long Press", Toast.LENGTH_SHORT).show()
            true
        }

        // 🔹 Gesture Detector
        gestureDetector = GestureDetector(this,
            object : GestureDetector.SimpleOnGestureListener() {

                override fun onDoubleTap(e: MotionEvent): Boolean {
                    Toast.makeText(this@MainActivity, "Double Tap", Toast.LENGTH_SHORT).show()
                    return true
                }

                override fun onFling(
                    e1: MotionEvent?,
                    e2: MotionEvent,
                    velocityX: Float,
                    velocityY: Float
                ): Boolean {

                    if (e1 != null) {
                        if (e2.x > e1.x) {
                            Toast.makeText(this@MainActivity, "Swipe Right", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(this@MainActivity, "Swipe Left", Toast.LENGTH_SHORT).show()
                        }
                    }
                    return true
                }
            })

        // 🔹 Attach Gesture to View
        tvGesture.setOnTouchListener { _, event ->
            gestureDetector.onTouchEvent(event)
            true
        }
    }
}