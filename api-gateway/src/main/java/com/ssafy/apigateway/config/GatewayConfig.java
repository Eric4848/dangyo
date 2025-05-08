package com.ssafy.apigateway.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ssafy.apigateway.filter.JwtAuthenticationFilter;

@Configuration
public class GatewayConfig {

	@Autowired
	private JwtAuthenticationFilter jwtFilter;

	@Value("${urlprefix}")
	private String prefix;

	@Bean
	public RouteLocator customRoutes(RouteLocatorBuilder builder) {
		return builder.routes()
			.route("login", r -> r
				.path("/oauth2/**","/login/oauth2/**")
				.uri(prefix + ":8001")
			)
			.route("auth_user", r -> r
				.path("/api/v1/authuser/**")
				.filters(f -> f.filter(jwtFilter))
				.uri(prefix + ":8001")
			)
			.route("test", r -> r
				.path("/test/**")
				.filters(f -> f.filter(jwtFilter))
				.uri(prefix + ":9999")
			)
			.build();
	}
}
