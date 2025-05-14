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

	@Value("${baseurl}")
	private String baseurl;

	@Bean
	public RouteLocator customRoutes(RouteLocatorBuilder builder) {
		return builder.routes()
			.route("login", r -> r
				.path("/oauth2/**","/login/oauth2/**", "/v3/api-docs/api/v1/authuser/**", "**/swagger-ui/**", "/webjars/**")
				.uri(baseurl + ":8001")
			)
			.route("auth_user", r -> r
				.path("/api/v1/authuser/**")
				.filters(f -> f.filter(jwtFilter))
				.uri(baseurl + ":8001")
			)
			.route("notification", r -> r
				.path("/api/v1/notification/**")
				// .filters(f -> f.filter(jwtFilter))
				.uri(baseurl + ":8009")
			)
			.route("notification-swagger", r -> r
				.path("/v3/api-docs/api/v1/notification/**")
				.uri(baseurl + ":8009")
			)
			.route("test", r -> r
				.path("/test/**")
				.filters(f -> f.filter(jwtFilter))
				.uri(baseurl + ":9999")
			)
			.route("test", r -> r
				.path("/v3/api-docs/test/**")
				.uri(baseurl + ":9999")
			)
			.build();
	}
}
