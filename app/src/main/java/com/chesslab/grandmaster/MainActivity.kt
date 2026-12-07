package com.chesslab.grandmaster

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val t = TextView(this)
        t.text = "ChessLab Grandmaster AI\nPhase 1 OK"
        t.textSize = 22f
        t.setTextColor(Color.WHITE)
        t.setBackgroundColor(Color.parseColor("#121212"))
        t.gravity = Gravity.CENTER
        setContentView(t)
    }
}
