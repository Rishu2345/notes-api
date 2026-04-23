import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import org.jetbrains.exposed.sql.transactions.transaction

object NotesRepository {
    fun addNote(note: Note) {
        transaction {
            NotesTable.insert {
                it[title] = note.title
                it[content] = note.content
            }
        }
    }

    suspend fun getAllNotes(): List<Note> {
        return newSuspendedTransaction {
            NotesTable.selectAll().map {
                Note(
                    id = it[NotesTable.id],
                    title = it[NotesTable.title],
                    content = it[NotesTable.content]
                )
            }
        }
    }
}