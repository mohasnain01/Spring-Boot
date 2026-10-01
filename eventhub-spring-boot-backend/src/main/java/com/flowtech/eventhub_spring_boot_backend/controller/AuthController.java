package com.flowtech.eventhub_spring_boot_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flowtech.eventhub_spring_boot_backend.dto.UserRegisterRequestDTO;
import com.flowtech.eventhub_spring_boot_backend.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/auth")
public class AuthController<EventJwtCodeGenerater> {
	
	private final UserService userSerice;
	private final AuthenticationManager authenticationManager;
	private final EventJwtCodeGenerater eventJwtCodeGenerater;
	
	@PostMapping(value = "register")
	public ResponseEntity<?> registerUser(@RequestBody UserRegisterRequestDTO requestDto){
		return null;
	}
}
