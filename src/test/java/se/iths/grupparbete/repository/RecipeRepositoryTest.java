package se.iths.grupparbete.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.grupparbete.model.Recipe;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DataMongoTest
class RecipeRepositoryTest {

    @Autowired
    private RecipeRepository repository;

    @BeforeEach
    void clearCollection() {
        repository.deleteAll();
    }

    @Test
    void saveAndFindRecipe() {
        repository.save(new Recipe("Pancakes", 20, 4));

        List<Recipe> recipes = repository.findAll();

        assertEquals(1, recipes.size());
        assertEquals("Pancakes", recipes.get(0).getTitle());
    }

    @Test
    void recipeWithoutTitleIsRejected() {
        Recipe noTitle = new Recipe(null, 10, 2);

        assertThrows(DataIntegrityViolationException.class, () -> repository.save(noTitle));
    }
}
