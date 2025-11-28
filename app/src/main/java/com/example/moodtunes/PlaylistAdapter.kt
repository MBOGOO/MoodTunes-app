package com.example.moodtunes

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class PlaylistAdapter(context: Context, private val songs: List<Song>) :
    ArrayAdapter<Song>(context, 0, songs) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.song_item, parent, false)

        val song = songs[position]
        view.findViewById<TextView>(R.id.songTitle).text = song.title
        view.findViewById<TextView>(R.id.songArtist).text = song.artist

        return view
    }
}
