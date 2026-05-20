package com.example.TimeRanger

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import kotlinx.android.synthetic.main.activity_progress.*

class ProgressActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_progress)

    var increment_number=0;

    button_increment.setOnClickListener{
        increment_number++
        increment_textview.text=increment_number.toString()
    }


        val buttonClick = findViewById<Button>(R.id.button2)
        buttonClick.setOnClickListener {
            val intent = Intent(this, RewardActivity2::class.java)
            startActivity(intent)
        }

    }
}