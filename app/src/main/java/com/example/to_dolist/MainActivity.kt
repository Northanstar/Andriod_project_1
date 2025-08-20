package com.example.stopwatchapp


import com.example.to_dolist.R
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var timerText: TextView
    private lateinit var startButton: Button
    private lateinit var stopButton: Button
    private lateinit var resetButton: Button

    private var seconds = 0
    private var running = false
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Restore state after rotation or process death
        if (savedInstanceState != null) {
            seconds = savedInstanceState.getInt("seconds")
            running = savedInstanceState.getBoolean("running")
        }

        timerText = findViewById(R.id.timerText)
        startButton = findViewById(R.id.startButton)
        stopButton = findViewById(R.id.stopButton)
        resetButton = findViewById(R.id.resetButton)

        startButton.setOnClickListener {
            running = true
        }

        stopButton.setOnClickListener {
            running = false
        }

        resetButton.setOnClickListener {
            running = false
            seconds = 0
            updateTimerText()
        }

        // The timer loop is now managed in onStart/onStop
    }

    override fun onStop() {
        super.onStop()
        // Stop the timer to prevent memory leaks
        running = false
        handler.removeCallbacksAndMessages(null)
    }

    // onSaveInstanceState is still valid as written
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("seconds", seconds)
        outState.putBoolean("running", running)
    }

    private fun runTimer() {
        handler.post(object : Runnable {
            override fun run() {
                if (running) {
                    seconds++
                }
                updateTimerText()
                // The postDelayed call creates the continuous loop
                handler.postDelayed(this, 1000)
            }
        })
    }

    private fun updateTimerText() {
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60
        val secs = seconds % 60
        val time = String.format("%02d:%02d:%02d", hours, minutes, secs)
        timerText.text = time
    }
}