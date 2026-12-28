package se.iths.grupparbete.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "recipe_data")
public class Recipe {
    @Id
    private String id;
    private String title;
    private Integer minutes;
    private Integer servings;

    public Recipe() {
    }

    public Recipe(String title, Integer minutes, Integer servings) {
        this.title = title;
        this.minutes = minutes;
        this.servings = servings;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getMinutes() {
        return minutes;
    }

    public void setMinutes(Integer minutes) {
        this.minutes = minutes;
    }

    public Integer getServings() {
        return servings;
    }

    public void setServings(Integer servings) {
        this.servings = servings;
    }

    @Override
    public String toString() {
        return "Recipe{id='" + id + "', title='" + title + "', minutes=" + minutes + ", servings=" + servings + "}";
    }
}
