package com.ssafy.dangyo.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import com.ssafy.dangyo.security.handler.OAuth2SuccessHandler;
import com.ssafy.dangyo.security.service.OAuthService;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

	private final OAuthService oauthService;
	private final OAuth2SuccessHandler oAuth2SuccessHandler;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http
			.csrf(AbstractHttpConfigurer::disable) // ✅ 최신 방식으로 CSRF 비활성화
			.formLogin(AbstractHttpConfigurer::disable) // 기본 form login 비활성화 가능
			.httpBasic(AbstractHttpConfigurer::disable) // 기본 HTTP Basic도 꺼줄 수 있음

			.authorizeHttpRequests(auth -> auth
				.requestMatchers("/", "/login", "/css/**", "/js/**", "/oauth2/**", "/api/oauth2/**").permitAll()
				.anyRequest().authenticated()
			)

			.oauth2Login(oauth2 -> oauth2
				.loginPage("/login")
				.userInfoEndpoint(userInfo -> userInfo
					.userService(oauthService)
				)
				.redirectionEndpoint(redir ->
					redir.baseUri("/api/oauth2/code/*")
				)
				.successHandler(oAuth2SuccessHandler)
			)

			.build();
	}
}
