
package ao.co.isptec.aplm.composenotes.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ao.co.isptec.aplm.composenotes.ui.components.NoteInput
import ao.co.isptec.aplm.composenotes.ui.components.NoteItem
import ao.co.isptec.aplm.composenotes.viewmodel.NotesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(
    viewModel: NotesViewModel = viewModel()
) {
    val notes by viewModel.notes.collectAsState()
    val title by viewModel.title.collectAsState()
    val content by viewModel.content.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Minhas Notas")
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            NoteInput(
                title = title,
                content = content,
                onTitleChange = viewModel::onTitleChange,
                onContentChange = viewModel::onContentChange,
                onSaveClick = viewModel::saveNote
            )

            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Text(
                text = "Notas guardadas (${notes.size})",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp)
            )

            if (notes.isEmpty()) {
                Text(
                    text = "Ainda não existem notas.",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(
                        items = notes,
                        key = { note -> note.id }
                    ) { note ->
                        NoteItem(
                            note = note,
                            onDeleteClick = viewModel::deleteNote
                        )
                    }
                }
            }
        }
    }
}
