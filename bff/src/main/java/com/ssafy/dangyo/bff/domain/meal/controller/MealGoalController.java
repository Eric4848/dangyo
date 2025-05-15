package com.ssafy.dangyo.bff.domain.meal.controller;

import com.ssafy.dangyo.bff.domain.meal.dto.MealGoalRequest;
import com.ssafy.dangyo.bff.domain.meal.dto.MealGoalResponse;
import com.ssafy.dangyo.bff.domain.meal.service.MealGoalService;
import com.ssafy.dangyo.bff.domain.user.dto.UserInfoResponse;
import com.ssafy.dangyo.bff.domain.user.service.UserService;
import com.ssafy.dangyo.bff.global.jwt.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bff/meal-goal")
@RequiredArgsConstructor
public class MealGoalController {

    private final TokenService tokenService;
    private final UserService userService;
    private final MealGoalService mealGoalService;

    @PostMapping("/set")
    public MealGoalResponse setGoal(@RequestHeader("Authorization") String token,
                                    @RequestBody MealGoalRequest request) {
        Integer userId = tokenService.extractUserId(token);
        UserInfoResponse userInfo = userService.getUserInfo(token);
        return mealGoalService.setMealGoal(token, userId, userInfo, request);
    }


}
