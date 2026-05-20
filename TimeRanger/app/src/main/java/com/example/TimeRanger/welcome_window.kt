package com.example.TimeRanger

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import com.example.TimeRanger.databinding.ActivityWelcomeWindowBinding

class welcome_window : AppCompatActivity() {
    private lateinit var bind: ActivityWelcomeWindowBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bind= ActivityWelcomeWindowBinding.inflate(layoutInflater)
        setContentView(bind.root)
        var value=intent.getStringExtra("name")
        bind.uname.text=value

        bind.logout.setOnClickListener {
            startActivity(Intent(this,LoginActivity::class.java))
        }

        val buttonClick = findViewById<Button>(R.id.home)
        buttonClick.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

    }
}