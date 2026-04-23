import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.Table

object DatabaseFactory {
    fun init() {
        Database.connect(
            url = "jdbc:postgresql://localhost:5432/Practice_db",
            driver = "org.postgresql.Driver",
            user = "postgres",
            password = "Divya@2005"
        )
    }
}

object NotesTable : Table() {
    val id = integer("id").autoIncrement()
    val title = varchar("title", 255)
    val content = text("content")

    override val primaryKey = PrimaryKey(id)
}