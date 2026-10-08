package com.flowtech.eventhub_spring_boot_backend.service;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.flowtech.eventhub_spring_boot_backend.dto.UserRegisterRequestDTO;
import com.flowtech.eventhub_spring_boot_backend.entity.Role;
import com.flowtech.eventhub_spring_boot_backend.entity.User;
import com.flowtech.eventhub_spring_boot_backend.mapper.UserMapper;
import com.flowtech.eventhub_spring_boot_backend.repository.RoleRepository;
import com.flowtech.eventhub_spring_boot_backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	
	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;
	private final UserMapper userMapper;

	public ResponseEntity<?> registerUser(UserRegisterRequestDTO requestDTO) {

		Role role = roleRepository.findByName(requestDTO.getRoleName())
				.orElseThrow(() -> new RuntimeException("Role not found"));

		User user = userMapper.toUser(requestDTO);

		user.setRole(role);

		user.setPassword(passwordEncoder.encode(user.getPassword()));

		if (userRepository.existsByEmail(user.getEmail())) {

			return ResponseEntity.badRequest().body("Email already exists");
		}

		if (userRepository.existsByPhone(user.getPhone())) {

			return ResponseEntity.badRequest().body("Phone number already exists");
		}

		User savedUser = userRepository.save(user);
		

		if (savedUser != null) {

			return ResponseEntity.ok("User registered successfully");
		}

		return ResponseEntity.badRequest().body("User registration failed");
	}

	public User findUserByEmail(String email) {
		return userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("User not found with email:"+email) );
	}	
	
	
}