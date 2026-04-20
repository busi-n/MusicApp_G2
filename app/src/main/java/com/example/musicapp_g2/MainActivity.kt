package com.example.musicapp_g2

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var songDisplayTxt = findViewById<TextView>(R.id.songDisplay)
        var song1 = song("Let Alone The One You Love", "Olivia Dean",2026, "3.6")
        var song2 = song("Take You Down","SZA",2025,"2.39")
        var song3 = song("Itadakumasu", "Sailorr")



        //crating array to hold songs
        var songs =arrayOf<song>(song1, song2, song3)

        //for to loop through and display items to song array

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}