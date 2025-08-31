package com.example.qrcreater

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.qrcreater.databinding.ActivityMainBinding
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter
import com.google.zxing.common.BitMatrix
import com.journeyapps.barcodescanner.BarcodeEncoder

class MainActivity : AppCompatActivity() {

    private lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/

        binding.btnSubmit.setOnClickListener {
            val content = binding.etLinkText.text.toString()
            if (content.isBlank()) {
                Toast.makeText(this, "Please enter text to generate QR code", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                val qrBitmap = qrGenerator(content)
                binding.ivQRCode.setImageBitmap(qrBitmap)
            } catch (e: Exception) {
                Toast.makeText(this, "Error in QR Generation: ${e.message}", Toast.LENGTH_SHORT).show()
                e.printStackTrace()
            }
        }
    }

    private fun overlayIconOnQrCode(bitmap: Bitmap, iconBitmap: Bitmap) : Bitmap{
        val combineBitmap = Bitmap.createBitmap(bitmap.width, bitmap.height, bitmap.config?:Bitmap.Config.ARGB_8888)
        val canvas = Canvas(combineBitmap)
        val paint = Paint()

        canvas.drawBitmap(bitmap, 0f, 0f , paint)
        val iconSize = bitmap.width/7
        val left = (bitmap.width - iconSize) /2
        val top = (bitmap.height - iconSize) /2

        val iconRect = Rect(left, top, left+iconSize, top+iconSize)
        canvas.drawBitmap(iconBitmap, null, iconRect, paint)
        return combineBitmap
    }
    private fun qrGenerator(content : String) : Bitmap{
        val writer = MultiFormatWriter()
        val bitMatrix : BitMatrix = writer.encode(content, BarcodeFormat.QR_CODE, 512, 512)

        val barCodeEncoder = BarcodeEncoder()
        return barCodeEncoder.createBitmap(bitMatrix)

    }
}