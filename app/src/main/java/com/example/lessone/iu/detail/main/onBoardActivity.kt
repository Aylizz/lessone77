package com.example.lessone.iu.detail.main

import com.example.lessone.iu.detail.main.on_boardd.onBoardingPreferences
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
class OnBoardActivity : AppCompatActivity() {


        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_onboard)

            findViewById<Button>(R.id.btnStart).setOnClickListener {

                OnBoardingPreferences.setOnboardShown(this)

                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }