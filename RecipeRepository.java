package com.example.cookbook;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(String title, String category);
}
