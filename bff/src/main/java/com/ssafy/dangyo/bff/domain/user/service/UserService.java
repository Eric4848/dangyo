package com.ssafy.dangyo.bff.domain.user.service;

import com.ssafy.dangyo.bff.domain.user.dto.UserInfoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class UserService {

    private final WebClient authUserWebClient;

    @Value("${external.service.authuser.userinfo-endpoint:/users/goals}")
    private String userInfoEndpoint;

    public UserInfoResponse getUserInfo(Integer userId) {
        return authUserWebClient.get()
                .uri("/users/{userId}", userId)
                .retrieve()
                .bodyToMono(UserInfoResponse.class)
                .block();
    }
}
