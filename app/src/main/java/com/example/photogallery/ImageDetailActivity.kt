
package com.example.photogallery

import android.app.Activity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView

/*
    Author: Breanna Gonzalez
    Assignment: Photo Gallery
    Purpose: Displays the selected gallery image in a larger format.
*/

class ImageDetailActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_image_detail)

        actionBar?.title = "Photo Details"
        actionBar?.setDisplayHomeAsUpEnabled(true)

        val selectedImage = intent.getIntExtra("imageResource", 0)
        val imageNumber = intent.getIntExtra("imageNumber", 0)

        val largeImage = findViewById<ImageView>(R.id.largeImage)
        val imageTitle = findViewById<TextView>(R.id.imageTitle)

        if (selectedImage != 0) {
            largeImage.setImageResource(selectedImage)
            imageTitle.text = "Photo $imageNumber"
        }
    }

    override fun onOptionsItemSelected(
        item: android.view.MenuItem
    ): Boolean {

        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }

        return super.onOptionsItemSelected(item)
    }
}
