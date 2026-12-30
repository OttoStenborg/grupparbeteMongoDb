package se.iths.grupparbete.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.grupparbete.model.Animal;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DataMongoTest
class AnimalRepositoryTest {

    @Autowired
    private AnimalRepository repository;

    @BeforeEach
    void clearCollection() {
        repository.deleteAll();
    }

    @Test
    void saveAndFindAnimal() {
        repository.save(new Animal("Luna", "Cat", 3));

        List<Animal> animals = repository.findAll();

        assertEquals(1, animals.size());
        assertEquals("Luna", animals.get(0).getName());
        assertEquals("Cat", animals.get(0).getSpecies());
        assertEquals(3, animals.get(0).getAge());
    }

    @Test
    void animalWithoutNameIsRejected() {
        Animal noName = new Animal(null, "Dog", 5);

        assertThrows(DataIntegrityViolationException.class, () -> repository.save(noName));
    }
}
