package se.iths.grupparbete;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.grupparbete.model.Note;
import se.iths.grupparbete.repository.NoteRepository;

import java.util.List;

@SpringBootApplication
public class Main implements CommandLineRunner {
	private NoteRepository noteRepository;

	public Main(NoteRepository noteRepository) {
		this.noteRepository = noteRepository;
	}

	@Value("${app.run.enabled:true}")
	private boolean runEnabled;
	public static void main(String[] args) {
		SpringApplication.run(Main.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		if (!runEnabled) {
			return;
		}

		Note note1 = new Note("köpa mjölk",null);
		Note note2 = new Note("hämta dottern",false);
		noteRepository.save(note1);
		noteRepository.save(note2);
        List<Note> allNotes = noteRepository.findAll();
		for (Note note : allNotes) {
			IO.println(note);
		}
	}
}
