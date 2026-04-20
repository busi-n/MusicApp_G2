package com.example.musicapp_g2

import android.util.Log

class song (songName: String, songArtist: String, songYear: Int,songDuration: String){

    //adding variables for song object's attributes
    var name : String = ""
    var artist : String =""
    var year : Int = 0
    var Duration : String = ""

    //added secondary constructor, i user only have name and artist
    constructor(songName: String, songArtist: String): this(songName, songArtist, 0, "")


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

    //function to pause the song
    fun Pause(){
        Log.v("Song", "is paused")


    }
    //function to stop the song
    fun Stop(){
        Log.v("Song", "is stopped")


    }
    //function to favorite the song
    fun Favorite():Boolean{
        Log.v("Song", "is favorited")
        return true

    }
    //added function to display song attributes
    fun Display():String{
        return "$name - $artist - $year - ($Duration)"

    }

}