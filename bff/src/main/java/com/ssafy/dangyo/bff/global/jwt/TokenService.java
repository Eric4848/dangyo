package com.ssafy.dangyo.bff.global.jwt;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final WebClient authUserWebClient;

    public Integer extractUserId(String token) {
        TokenInfoResponse response = authUserWebClient.post()
                .uri("/token/parse")
                .header("Authorization", token)
                .retrieve()
                .bodyToMono(TokenInfoResponse.class)
                .block();

        return response.getUserId();
    }
}
