
package ao.co.isptec.aplm.composenotes.data.repository

import ao.co.isptec.aplm.composenotes.data.model.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class NoteRepository {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())

    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    fun addNote(note: Note) {
        _notes.value = _notes.value + note
    }

    fun deleteNote(note: Note) {
        _notes.value = _notes.value.filter {
            it.id != note.id
        }
    }
}
