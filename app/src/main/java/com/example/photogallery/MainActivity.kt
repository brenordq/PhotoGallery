package com.example.photogallery

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView

/*
    Author: Breanna Gonzalez
    Assignment: Photo Gallery
    Purpose: Displays six thumbnail images in a photo gallery.
*/

class MainActivity : Activity() {

    private fun openImage(imageResource: Int, imageNumber: Int) {

        val intent = Intent(this, ImageDetailActivity::class.java)

        intent.putExtra("imageResource", imageResource)
        intent.putExtra("imageNumber", imageNumber)

        startActivity(intent)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        actionBar?.title = "My Photo Gallery"
        actionBar?.setDisplayShowHomeEnabled(true)
        actionBar?.setIcon(R.drawable.ic_gallery)

        val images = arrayOf(
            R.drawable.photo1,
            R.drawable.photo2,
            R.drawable.photo3,
            R.drawable.photo4,
            R.drawable.photo5,
            R.drawable.photo6
        )

        val imageViews: Array<ImageView> = arrayOf(
            findViewById(R.id.image1),
            findViewById(R.id.image2),
            findViewById(R.id.image3),
            findViewById(R.id.image4),
            findViewById(R.id.image5),
            findViewById(R.id.image6)
        )

        imageViews[0].setOnClickListener {
            openImage(R.drawable.photo1, 1)
        }

        imageViews[1].setOnClickListener {
            openImage(R.drawable.photo2, 2)
        }

        imageViews[2].setOnClickListener {
            openImage(R.drawable.photo3, 3)
        }

        imageViews[3].setOnClickListener {
            openImage(R.drawable.photo4, 4)
        }

        imageViews[4].setOnClickListener {
            openImage(R.drawable.photo5, 5)
        }

        imageViews[5].setOnClickListener {
            openImage(R.drawable.photo6, 6)
        }
    }
}