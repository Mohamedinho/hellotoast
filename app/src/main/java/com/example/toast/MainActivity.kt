package com.example.toast
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var count = 0
    private lateinit var textCount: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textCount = findViewById(R.id.text_count)
        val buttonToast = findViewById<Button>(R.id.button_toast)
        val buttonCount = findViewById<Button>(R.id.button_count)
        val buttonZero = findViewById<Button>(R.id.button_zero) // Nouveau bouton ZERO

        // Action TOAST
        buttonToast.setOnClickListener {
            Toast.makeText(this, "Hello Toast!", Toast.LENGTH_SHORT).show()
        }

        // Action COUNT (Incrémenter)
        buttonCount.setOnClickListener {
            count++
            textCount.text = count.toString()
            if (count % 10 == 0) {
                Toast.makeText(this, "Super ! $count clics", Toast.LENGTH_SHORT).show()
            }
        }

        // Action ZERO
        buttonZero.setOnClickListener {
            count = 0
            textCount.text = count.toString()
            Toast.makeText(this, "Compteur réinitialisé à 0", Toast.LENGTH_SHORT).show()
        }
    }
}