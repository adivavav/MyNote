package com.example.myapplicationnote

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddNoteActivity : AppCompatActivity() {
    //punya diva
    private lateinit var titleInput: EditText
    private lateinit var contentInput: EditText
    private lateinit var priorityInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        titleInput = findViewById(R.id.editTitle)
        contentInput = findViewById(R.id.editContent)
        priorityInput = findViewById(R.id.editPriority)
        val btnSave: Button = findViewById(R.id.btnSave)

        btnSave.setOnClickListener {
            val note = Note(
                title = titleInput.text.toString(),
                content = contentInput.text.toString(),
                priority = priorityInput.text.toString()
            )
            NoteData.addNote(note)
            finish()
        }
    }
}
