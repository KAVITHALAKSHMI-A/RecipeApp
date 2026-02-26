package com.example.recipeapp.repository;

import com.example.recipeapp.entity.Recipe;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Integer> {

    // get recipes sorted by rating (high → low) with limit
    List<Recipe> findAllByOrderByRatingDesc(Pageable pageable);
}