package se.iths.grupparbete.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "animal")
public class Animal {
    @Id
    private String id;
    private String name;
    private String species;
    private Integer age;

    public Animal() {
    }

    public Animal(String name, String species, Integer age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Animal{id='" + id + "', name='" + name + "', species='" + species + "', age=" + age + "}";
    }
}
