package se.iths.grupparbete;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.grupparbete.model.Animal;
import se.iths.grupparbete.model.Note;
import se.iths.grupparbete.repository.AnimalRepository;
import se.iths.grupparbete.repository.NoteRepository;

import java.util.List;

@SpringBootApplication
public class Main implements CommandLineRunner {
	private NoteRepository noteRepository;
	private AnimalRepository animalRepository;

	public Main(NoteRepository noteRepository, AnimalRepository animalRepository) {
		this.noteRepository = noteRepository;
		this.animalRepository = animalRepository;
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

		Animal animal1 = new Animal("Luna", "Cat", 3);
		Animal animal2 = new Animal("Max", "Dog", 5);
		animalRepository.save(animal1);
		animalRepository.save(animal2);
		List<Animal> allAnimals = animalRepository.findAll();
		for (Animal animal : allAnimals) {
			IO.println(animal);
		}
	}
}
