package com.example.recipeapp.controller;
import com.example.recipeapp.entity.Recipe;
import com.example.recipeapp.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    @Autowired
    private RecipeRepository recipeRepository;

    @PostMapping
    public Recipe addRecipe(@RequestBody Recipe recipe) {

        if (recipe.getTitle() == null ||
                recipe.getCuisine() == null ||
                recipe.getPrep_time() == null ||
                recipe.getCook_time() == null) {

            throw new RuntimeException("Missing required fields");
        }

        recipe.setTotal_time(
                recipe.getPrep_time() + recipe.getCook_time()
        );

        return recipeRepository.save(recipe);
    }

    @GetMapping("/top")
    public Map<String, List<Recipe>> getTopRecipes(
            @RequestParam(defaultValue = "5") int limit) {

        Pageable pageable = PageRequest.of(0, limit);

        List<Recipe> recipes =
                recipeRepository.findAllByOrderByRatingDesc(pageable);

        Map<String, List<Recipe>> response = new HashMap<>();
        response.put("data", recipes);

        return response;
    }
}