package com.ssafy.dangyo.meal.repository;

import com.ssafy.dangyo.meal.entity.Meal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MealRepository extends JpaRepository<Meal, Integer> {
    List<Meal> findByUserId(int userId);
    @Query("SELECT m FROM Meal m WHERE m.userId = :userId AND m.mealTime LIKE CONCAT(:date, '%')")
    List<Meal> findAllByUserIdAndDate(@Param("userId") int userId, @Param("date") String date);

}
