package com.ssafy.dangyo.common.util;

import java.util.Date;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.RequiredArgsConstructor;


@Component
@RequiredArgsConstructor
public class JwtUtil {
	@Value("${jwt.secret}")
	private String secretKey;

	@Value("${jwt.access_expiration_time}")
	private Long tokenExpiry;

	@Value("${jwt.refresh_expiration_time}")
	private Long refreshTokenExpiry;

	// public String createToken(MemberAuthDto memberDto) {
	public String createToken() {
		return Jwts.builder()
			.setSubject(String.valueOf(1))
			.claim("nickname", "nickname")
			.setIssuedAt(new Date())
			.setExpiration(new Date(System.currentTimeMillis() + tokenExpiry))
			.signWith(SignatureAlgorithm.HS256, secretKey)
			.compact();
	}

	public String createRefreshToken() {
		return Jwts.builder()
			.setSubject(UUID.randomUUID().toString())
			.setIssuedAt(new Date())
			.setExpiration(new Date(System.currentTimeMillis() + refreshTokenExpiry))
			.signWith(SignatureAlgorithm.HS256, secretKey)
			.compact();
	}

	public void validateToken(String token) {
		try {
			Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token);
		} catch (JwtException e) {

			// throw new BusinessException(AuthErrorCode.INVALID_AUTHORIZATION_TOKEN);
		}
	}

	public String getClaims(String token) {
		try {
			return Jwts.parserBuilder()
				.setSigningKey(secretKey)
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getSubject();
		} catch (JwtException e) {
			System.out.println(e.getMessage());
			// throw new BusinessException(AuthErrorCode.INVALID_AUTHORIZATION_TOKEN);
		}
		return null;
	}
}