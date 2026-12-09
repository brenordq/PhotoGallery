package com.example.photogallery

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper


/*
    Author: Breanna Gonzalez
    Assignment: Photo Gallery
    Purpose: Displays the splash screen before opening the photo gallery.
*/

class SplashActivity : Activity() {

    private val splashTime: Long = 2500

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        actionBar?.hide()

        Handler(Looper.getMainLooper()).postDelayed({

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()

        }, splashTime)
    }
}