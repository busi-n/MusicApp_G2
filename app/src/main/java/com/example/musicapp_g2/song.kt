package com.example.musicapp_g2

import android.util.Log

class song (songName: String, songArtist: String, songYear: Int,songDuration: String){

    //adding variables for song object's attributes
    var name : String = ""
    var artist : String =""
    var year : Int = 0
    var Duration : String = ""

    //added secondary constructor, i useronly have name and artist

    //initilaizing variables
    init{
        this.name = songName
        this.artist = songArtist
        this.year = songYear
        this.Duration = songDuration
    }
    //function to play the song
    fun Play(){
        Log.v("Song", "is playing")

        
    }

}