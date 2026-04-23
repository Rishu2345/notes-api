import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Notes API is running")
        }
        noteRoutes()
    }
}

fun Route.noteRoutes(){
    route("/notes") {
        post{
            val note = call.receive<Note>()
            NotesRepository.addNote(note)
            call.respond(HttpStatusCode.Created)
        }
        get{
            val notes = NotesRepository.getAllNotes()
            call.respond(notes)
        }
    }
}
