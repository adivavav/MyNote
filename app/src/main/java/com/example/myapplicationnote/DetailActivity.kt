package com.example.myapplicationnote

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val textTitle: TextView = findViewById(R.id.textTitleDetail)
        val textContent: TextView = findViewById(R.id.textContentDetail)
        val textPriority: TextView = findViewById(R.id.textPriorityDetail)

        val index = intent.getIntExtra("note_index", -1)
        if (index != -1) {
            val note = NoteData.getNoteAt(index)
            textTitle.text = note.title
            textContent.text = note.content
            textPriority.text = note.priority
        }
    }
}
