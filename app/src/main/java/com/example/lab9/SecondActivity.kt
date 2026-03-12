package com.example.lab9

import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.TransitionDrawable
import android.os.Bundle
import android.transition.Fade
import android.view.Window
import android.widget.RelativeLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.OnBackPressedCallback
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.requestFeature(Window.FEATURE_ACTIVITY_TRANSITIONS)
        window.enterTransition = Fade()
        window.exitTransition = Fade()

        enableEdgeToEdge()
        setContentView(R.layout.activity_second)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.second_layout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        animateBackgroundColorChange()

        onBackPressedDispatcher.addCallback(
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    finish()
                }
            }
        )
    }

    private fun animateBackgroundColorChange() {
        val layout = findViewById<RelativeLayout>(R.id.second_layout)

        val colors = arrayOf(
            ColorDrawable(ContextCompat.getColor(this, android.R.color.holo_blue_light)),
            ColorDrawable(ContextCompat.getColor(this, android.R.color.holo_green_light))
        )

        val transitionDrawable = TransitionDrawable(colors).apply {
            isCrossFadeEnabled = true
        }

        layout.background = transitionDrawable
        transitionDrawable.startTransition(2000)

        layout.postDelayed({
            transitionDrawable.reverseTransition(2000)
        }, 4000)
    }
}