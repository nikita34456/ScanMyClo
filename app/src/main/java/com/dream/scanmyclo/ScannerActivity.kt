package com.dream.scanmyclo

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.view.PreviewView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class ScannerActivity : AppCompatActivity() {

    private lateinit var scannerManager: TextScannerManager
    private lateinit var textResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.scanner_layout) // Твой XML с PreviewView

        val viewFinder: PreviewView = findViewById(R.id.viewFinder)
        textResult = findViewById(R.id.text_result)

        // Создаем менеджер, который будет прогонять кадры через нейросеть
        scannerManager = TextScannerManager(this, viewFinder) { result ->
            runOnUiThread {
                // Выводим название значка (например: "Бережная стирка 30°")
                textResult.text = result
            }
        }

        // Проверка разрешений при входе на экран
        if (allPermissionsGranted()) {
            scannerManager.startCamera(this)
        } else {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), 101)
        }
    }

    private fun allPermissionsGranted() = ContextCompat.checkSelfPermission(
        baseContext, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED

    override fun onRequestPermissionsResult(rc: Int, p: Array<String>, gr: IntArray) {
        super.onRequestPermissionsResult(rc, p, gr)
        if (rc == 101 && allPermissionsGranted()) {
            scannerManager.startCamera(this)
        } else {
            Toast.makeText(this, "Нужен доступ к камере!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        scannerManager.shutdown()
    }
}