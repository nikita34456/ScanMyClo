package com.dream.scanmyclo

import android.os.Bundle
import androidx.activity.ComponentActivity

class Main: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val menu = HomeMenu(this)
        menu.setupMenu()

    }
}