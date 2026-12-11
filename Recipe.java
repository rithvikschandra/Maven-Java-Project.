package com.example.cookbook;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Recipe {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 100)
    private String title;

    @NotBlank @Size(max = 60)
    private String category;

    @NotBlank @Column(length = 3000)
    private String ingredients;

    @NotBlank @Column(length = 5000)
    private String instructions;

    @Min(1) @Max(1440)
    private int prepMinutes;

    @Min(1) @Max(1440)
    private int cookMinutes;

    @Size(max = 500)
    private String imageUrl;

    public Recipe() {}
    public Recipe(String title, String category, String ingredients, String instructions,
                  int prepMinutes, int cookMinutes, String imageUrl) {
        this.title = title; this.category = category; this.ingredients = ingredients;
        this.instructions = instructions; this.prepMinutes = prepMinutes;
        this.cookMinutes = cookMinutes; this.imageUrl = imageUrl;
    }
    public Long getId() { return id; }\n    public void setIdForForm(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }
    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }
    public int getPrepMinutes() { return prepMinutes; }
    public void setPrepMinutes(int prepMinutes) { this.prepMinutes = prepMinutes; }
    public int getCookMinutes() { return cookMinutes; }
    public void setCookMinutes(int cookMinutes) { this.cookMinutes = cookMinutes; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
