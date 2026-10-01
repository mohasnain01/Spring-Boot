package com.tcs.spring_security.controller;

import org.springframework.boot.security.autoconfigure.SecurityProperties.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.spring_security.dto.UserRegisterRequestDTO;
import com.tcs.spring_security.entity.Role;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping(value = "/auth")
public class AuthController {

	private final UserDetailsService userDetailsService;

	AuthController(UserDetailsService userDetailsService) {
		this.userDetailsService = userDetailsService;
	}

	@GetMapping("/getAuth")
	public String getString() {
		return "this is my Ayth controller";
	}

	@PostMapping("/saveRole")
	public ResponseEntity<?> saveRoleController(@RequestBody Role role) {
		return ResponseEntity.ok(roleService.saveRoleService(role));
	}

	@PostMapping("/registerUser")
	public ResponseEntity<?> registerUserController(@RequestBody UserRegisterRequestDTO requestDTO) {
		User user = userService.saveUserService(requestDTO);
		return ResponseEntity.ok(user);
	}

	@PostMapping("/loginUser")
	public ResponseEntity<?> loginUserController() {
		return null;
	}

}
