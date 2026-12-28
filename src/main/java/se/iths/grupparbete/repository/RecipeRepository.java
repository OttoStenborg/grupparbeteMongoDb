package se.iths.grupparbete.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.grupparbete.model.Recipe;


public interface RecipeRepository extends MongoRepository<Recipe, String> {
}