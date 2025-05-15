package com.ssafy.dangyo.bff.domain.meal.service;

import com.ssafy.dangyo.bff.domain.meal.dto.MealGoalRequest;
import com.ssafy.dangyo.bff.domain.meal.dto.MealGoalResponse;
import com.ssafy.dangyo.bff.domain.user.dto.UserInfoResponse;
import com.ssafy.dangyo.bff.global.util.UserGoalUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MealGoalService {

    private final WebClient mealWebClient;

    public MealGoalResponse setMealGoal(String token, Integer userId, UserInfoResponse userInfo, MealGoalRequest request) {
        float stdWeight = UserGoalUtil.calculateStandardWeight(userInfo.getHeight(), userInfo.getGender());
        float goalCalories = Optional.ofNullable(request.getGoalCalories()).orElse(stdWeight * 30);
        float carbs   = Optional.ofNullable(request.getGoalCarbs()).orElse((goalCalories * 0.5f) / 4f);
        float protein = Optional.ofNullable(request.getGoalProtein()).orElse((goalCalories * 0.3f) / 4f);
        float fat     = Optional.ofNullable(request.getGoalFat()).orElse((goalCalories * 0.2f) / 9f);
        float sugar   = Optional.ofNullable(request.getGoalSugar()).orElse((goalCalories * 0.1f) / 4f);

        MealGoalRequest completed = new MealGoalRequest();
        completed.setCreatedAt(request.getCreatedAt());
        completed.setGoalCalories(goalCalories);
        completed.setGoalCarbs(carbs);
        completed.setGoalProtein(protein);
        completed.setGoalFat(fat);
        completed.setGoalSugar(sugar);

        return mealWebClient.post()
                .uri("/meal-goal/set")
                .header("Authorization", token)
                .header("X-USER-ID", String.valueOf(userId))
                .bodyValue(completed)
                .retrieve()
                .bodyToMono(MealGoalResponse.class)
                .block();
    }


}
