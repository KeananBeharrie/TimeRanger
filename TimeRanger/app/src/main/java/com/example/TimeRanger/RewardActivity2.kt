package com.example.TimeRanger

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class RewardActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reward2)

        val buttonClick = findViewById<Button>(R.id.process)
        buttonClick.setOnClickListener {
            val intent = Intent(this, RollActivity::class.java)
            startActivity(intent)
        }

    }


}