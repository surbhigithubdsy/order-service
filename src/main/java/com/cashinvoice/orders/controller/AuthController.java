package com.cashinvoice.orders.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cashinvoice.orders.dto.LoginRequest;
import com.cashinvoice.orders.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

	private final JwtUtil jwtUtil;

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest request) {

		if ("user".equals(request.getUsername()) && "password".equals(request.getPassword())) {
			String token = jwtUtil.generateToken("user", "ROLE_USER");
			return ResponseEntity.ok(Map.of("token", token));
		}

		if ("admin".equals(request.getUsername()) && "password".equals(request.getPassword())) {
			String token = jwtUtil.generateToken("admin", "ROLE_ADMIN");
			return ResponseEntity.ok(Map.of("token", token));
		}

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	}
}