package com.example.moodtunes

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val allSongs = listOf(
        Song("My Happy Song", "Me", "happy1.mp3"),
        Song("School Focus Beat", "LoFi Mix", "focus1.mp3"),
        Song("Chill Evening", "Relaxer", "calm1.mp3"),
        Song("Power Mode", "Energy", "energetic1.mp3")
    )


    private val playlist = mutableListOf<Song>()
    private var player: MediaPlayer? = null
    private lateinit var adapter: PlaylistAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spinner = findViewById<Spinner>(R.id.moodSpinner)
        val playlistView = findViewById<ListView>(R.id.playlistView)
        val generateBtn = findViewById<Button>(R.id.generateBtn)
        val playBtn = findViewById<Button>(R.id.playBtn)

        val moods = listOf("Happy", "Calm", "Energetic", "Focus")
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, moods)

        adapter = PlaylistAdapter(this, playlist)
        playlistView.adapter = adapter

        generateBtn.setOnClickListener {
            playlist.clear()
            val mood = spinner.selectedItem.toString()

            val picked = allSongs.filter {
                it.fileName.contains(mood.lowercase())
            }.shuffled().take(3)

            playlist.addAll(picked)
            adapter.notifyDataSetChanged()

            Toast.makeText(this, "$mood playlist ready! ✅", Toast.LENGTH_SHORT).show()
        }

        playBtn.setOnClickListener {
            if (playlist.isEmpty()) {
                Toast.makeText(this, "Generate a playlist first!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            playSong(playlist[0])
        }

        playlistView.setOnItemClickListener { _, _, pos, _ ->
            playSong(playlist[pos])
        }
    }

    private fun playSong(song: Song) {
        player?.release()
        val fd = assets.openFd(song.fileName)
        player = MediaPlayer().apply {
            setDataSource(fd.fileDescriptor, fd.startOffset, fd.length)
            prepare()
            start()
        }

        Toast.makeText(this, "Now playing: ${song.title} 🎧", Toast.LENGTH_SHORT).show()
    }
}
