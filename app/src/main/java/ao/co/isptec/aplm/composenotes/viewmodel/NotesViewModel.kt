
package ao.co.isptec.aplm.composenotes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ao.co.isptec.aplm.composenotes.data.model.Note
import ao.co.isptec.aplm.composenotes.data.repository.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn

class NotesViewModel : ViewModel() {

    private val repository = NoteRepository()

    val notes: StateFlow<List<Note>> =
        repository.notes.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _title = MutableStateFlow("")

    val title: StateFlow<String> = _title.asStateFlow()

    private val _content = MutableStateFlow("")

    val content: StateFlow<String> = _content.asStateFlow()

    fun onTitleChange(newTitle: String) {
        _title.value = newTitle
    }

    fun onContentChange(newContent: String) {
        _content.value = newContent
    }

    fun saveNote() {
        val currentTitle = _title.value.trim()
        val currentContent = _content.value.trim()

        if (currentTitle.isBlank() || currentContent.isBlank()) {
            return
        }

        val note = Note(
            title = currentTitle,
            content = currentContent
        )

        repository.addNote(note)

        _title.value = ""
        _content.value = ""
    }

    fun deleteNote(note: Note) {
        repository.deleteNote(note)
    }
}
