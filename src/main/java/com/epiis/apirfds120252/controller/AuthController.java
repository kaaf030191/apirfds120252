package com.epiis.apirfds120252.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.epiis.apirfds120252.JwtService;
import com.epiis.apirfds120252.auxobject.Users;

@RestController
@RequestMapping("auth")
public class AuthController {
	private final JwtService jwtService;

	public AuthController(
		JwtService jwtService
	) {
		this.jwtService = jwtService;
	}

	record LoginRequest(String userName, String password) {}
	record AuthResponse(String accessToken, String refreshToken) {}
	record RefreshRequest(String refreshToken) {}

	@PostMapping(path = "login", consumes = "multipart/form-data")
	public ResponseEntity<AuthResponse> login(@ModelAttribute LoginRequest request) {
		try {
			Optional<Map<String, String>> data = Users.listUser.stream()
				.filter(userMap -> request.userName().equals(userMap.get("userName")) && request.password().equals(userMap.get("password")))
				.findFirst();

			if(data.isPresent()) {
				Map<String, String> userDetails = data.get();

				String accessToken = jwtService.generateAccessToken(userDetails);
				String refreshToken = jwtService.generateRefreshToken(userDetails);

				return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken));
			} else {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}
	}

	@PostMapping(path = "refresh", consumes = "multipart/form-data")
	public ResponseEntity<AuthResponse> refreshToken(@ModelAttribute RefreshRequest request) {
		String oldRefreshToken = request.refreshToken();

		if(!jwtService.isTokenValidSignature(oldRefreshToken)) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.header("WWW-Authenticate", "Bearer error=\"invalid_grant\"", "error_description=\"Refresh Token inválido o expirado\"")
				.build();
		}

		try {
			String username = jwtService.extractUsername(oldRefreshToken);

			Optional<Map<String, String>> data = Users.listUser.stream()
				.filter(userMap -> username.equals(userMap.get("userName")))
				.findFirst();

			if(data.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			}

			Map<String, String> userDetails = data.get();

			String newAccessToken = jwtService.generateAccessToken(userDetails);
			String newRefreshToken = jwtService.generateRefreshToken(userDetails);

			return ResponseEntity.ok(new AuthResponse(newAccessToken, newRefreshToken));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}
	}
}