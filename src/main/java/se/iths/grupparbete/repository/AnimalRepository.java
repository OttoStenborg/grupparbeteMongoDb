package se.iths.grupparbete.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.grupparbete.model.Animal;

public interface AnimalRepository extends MongoRepository<Animal, String> {
}
