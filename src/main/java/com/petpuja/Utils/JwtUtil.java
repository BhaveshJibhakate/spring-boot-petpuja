package com.petpuja.Utils;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;


@Component
public class JwtUtil {

	private final String SECRET_KEY = "MySuperSecretKeyForJWTToken12345";
	private final SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

	public String generateToken(String email,String role) {
		long expirationTime = 1000 * 60 * 60 * 10;
		return Jwts.builder().claim("role",role).subject(email)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + expirationTime))
				.signWith(key)
				.compact();

	}
	// Extract Username from token
	public String extractUsername(String token) {
		return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();
	}
	// Validate token
	public boolean validateToken(String token,String userEmail) {
		try {
			String usernameFromToken=extractUsername(token);
			return (usernameFromToken.equals(userEmail)) && !isTokenExpired(token);
		} catch (JwtException e) {
			 return false;
		}
	}
	// check if token is expired
	private boolean isTokenExpired(String token) {
		Date expiration =Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getExpiration();
		return expiration.before(new Date());
	}

}
