package com.zoreno.browser

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.util.TypedValue
import android.view.Gravity
import android.widget.FrameLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val darkPurple = Color.parseColor("#190052")
        window.statusBarColor = darkPurple
        window.navigationBarColor = darkPurple
        window.decorView.setBackgroundColor(darkPurple)

        val rootLayout = FrameLayout(this).apply {
            setBackgroundColor(darkPurple)

            val paddingPx = TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                24f,
                resources.displayMetrics
            ).toInt()

            setPadding(paddingPx, paddingPx, paddingPx, paddingPx)
        }

        val messageView = TextView(this).apply {
            text = "Zoreno Browser - Coming Soon"
            setTextColor(Color.WHITE)
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 22f)
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            gravity = Gravity.CENTER
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.CENTER
            )
        }

        rootLayout.addView(messageView)
        setContentView(rootLayout)
    }
}
