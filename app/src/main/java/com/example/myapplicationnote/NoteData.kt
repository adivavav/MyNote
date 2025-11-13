package com.example.myapplicationnote

object NoteData {
    val notesList = ArrayList<Note>()

    fun addNote(note: Note) {
        notesList.add(note)
    }

    fun getNoteAt(position: Int): Note {
        return notesList[position]
    }

    fun getAllNotes(): List<Note> {
        return notesList
    }
}
