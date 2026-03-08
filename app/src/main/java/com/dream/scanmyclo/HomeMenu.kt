package com.dream.scanmyclo

import android.app.Activity
import android.content.Intent
import android.widget.Button
import android.widget.LinearLayout
import kotlin.jvm.java

class HomeMenu (private val activity: Activity){
    fun setupMenu() {
        val btnStart: LinearLayout = activity.findViewById(R.id.btnStartScan)

        btnStart.setOnClickListener {
            // Когда нажали на кнопку, открываем экран сканера
            val intent = Intent(activity, ScannerActivity::class.java)
            activity.startActivity(intent)
        }
    }
}