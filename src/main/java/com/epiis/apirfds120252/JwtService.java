package com.epiis.apirfds120252;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	public String generateAccessToken(Map<String, String> userDetails) {
		return buildToken(new HashMap<>(), userDetails, JwtProperties.timeAuthMs);
	}

	public String generateRefreshToken(Map<String, String> userDetails) {
		return buildToken(new HashMap<>(), userDetails, JwtProperties.timeRefreshMs);
	}

	private String buildToken(Map<String, Object> extraClaims, Map<String, String> userDetails, long expirationTimeMs) {
		return Jwts
			.builder()
			.setClaims(extraClaims)
			.setSubject(userDetails.get("userName"))
			.setIssuedAt(new Date(System.currentTimeMillis()))
			.setExpiration(new Date(System.currentTimeMillis() + expirationTimeMs))
			.signWith(getSignInKey(), SignatureAlgorithm.HS256)
			.compact();
	}

	public String extractUsername(String token) {
		return extractClaim(token, Claims::getSubject);
	}

	public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
		final Claims claims = extractAllClaims(token);

		return claimsResolver.apply(claims);
	}

	private Claims extractAllClaims(String token) {
		return Jwts
			.parserBuilder()
			.setSigningKey(getSignInKey())
			.build()
			.parseClaimsJws(token)
			.getBody();
	}

	public boolean isTokenValid(String token, Map<String, String> userDetails) {
		final String username = extractUsername(token);

		return (username.equals(userDetails.get("userName"))) && !isTokenExpired(token);
	}

	public boolean isTokenValidSignature(String token) {
		try {
			extractAllClaims(token);

			return !isTokenExpired(token);
		} catch (Exception e) {
			return false;
		}
	}

	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}

	private Date extractExpiration(String token) {
		return extractClaim(token, Claims::getExpiration);
	}

	private Key getSignInKey() {
		byte[] keyBytes = Decoders.BASE64.decode(JwtProperties.secretKey);

		return Keys.hmacShaKeyFor(keyBytes);
	}
}