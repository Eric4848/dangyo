package com.ssafy.dangyo.meal.repository;

import com.ssafy.dangyo.meal.entity.Meal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MealRepository extends JpaRepository<Meal, Integer> {
    List<Meal> findByUserId(int userId);
}
