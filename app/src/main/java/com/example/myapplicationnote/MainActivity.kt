package com.example.myapplicationnote

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        val fabAdd: FloatingActionButton = findViewById(R.id.fabAdd)

        if (NoteData.getAllNotes().isEmpty()) {
            NoteData.addNote(Note("Belajar Kotlin", "Mempelajari dasar bahasa Kotlin di Android Studio", "Tinggi"))
            NoteData.addNote(Note("Belanja Bulanan", "Beli beras, minyak, telur, dan sayur", "Sedang"))
            NoteData.addNote(Note("Jadwal Kuliah", "Pemrograman Mobile setiap Senin & Rabu", "Rendah"))
        }

        adapter = NoteAdapter(NoteData.getAllNotes()) { position ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("note_index", position)
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        fabAdd.setOnClickListener {
            startActivity(Intent(this, AddNoteActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged()
    }
}
