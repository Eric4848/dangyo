package com.ssafy.dangyo.food.service;

import com.ssafy.dangyo.food.dto.FoodRequestDto;
import com.ssafy.dangyo.food.dto.FoodResponseDto;
import com.ssafy.dangyo.food.entity.Food;
import com.ssafy.dangyo.food.repository.FoodRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodResponseDto saveFood(FoodRequestDto requestDto) {
        Food food = Food.builder()
                .foodName(requestDto.getFoodName())
                .carbs(requestDto.getCarbs())
                .netCarbs(requestDto.getNetCarbs())
                .dietaryFiber(requestDto.getDietaryFiber())
                .protein(requestDto.getProtein())
                .fat(requestDto.getFat())
                .calories(requestDto.getCalories())
                .amount(requestDto.getAmount())
                .build();

        Food saved = foodRepository.save(food);

        return FoodResponseDto.builder()
                .foodId(saved.getFoodId())
                .foodName(saved.getFoodName())
                .carbs(saved.getCarbs())
                .netCarbs(saved.getNetCarbs())
                .dietaryFiber(saved.getDietaryFiber())
                .protein(saved.getProtein())
                .fat(saved.getFat())
                .calories(saved.getCalories())
                .amount(saved.getAmount())
                .build();
    }
}