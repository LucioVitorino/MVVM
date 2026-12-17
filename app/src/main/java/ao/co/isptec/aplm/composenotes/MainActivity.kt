
package ao.co.isptec.aplm.composenotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ao.co.isptec.aplm.composenotes.ui.screens.NotesScreen
import ao.co.isptec.aplm.composenotes.ui.theme.ComposeNotesTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ComposeNotesTheme {
                NotesScreen()
            }
        }
    }
}
