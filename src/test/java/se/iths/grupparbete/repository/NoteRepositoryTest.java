package se.iths.grupparbete.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.grupparbete.model.Note;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class NoteRepositoryTest {
    @Autowired
    private NoteRepository rp;

    @BeforeEach
    void removeAllNotes(){
        rp.deleteAll();
    }

    @DisplayName("Creates a Note object and checks if one has been created")
    @Test
    void createNote(){
        Note localNote = new Note("do the dishes",null);
        rp.save(localNote);
        Optional<Note> optionalNote = rp.findById(localNote.getId());

        assertTrue(optionalNote.isPresent());

        Note fromDatabaseNote = optionalNote.get();
        assertEquals(fromDatabaseNote.getId(),localNote.getId());
        assertEquals(fromDatabaseNote.getTitle(),localNote.getTitle());
    }

    @DisplayName("Test if validation rules in Mongo stops title from being null or empty")
    @Test
    void createNullTitle(){
        Note localNote = new Note(null,null);
        assertThrows(DataIntegrityViolationException.class, () -> rp.save(localNote));
    }
}
