package se.iths.grupparbete.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.grupparbete.model.Note;

public interface NoteRepository extends MongoRepository<Note, String> {
}
