package com.tcs.spring_security.service;

import org.hibernate.mapping.Set;
import org.springframework.boot.security.autoconfigure.SecurityProperties.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tcs.spring_security.dto.UserRegisterRequestDTO;
import com.tcs.spring_security.entity.Role;
import com.tcs.spring_security.repository.RoleRepository;
import com.tcs.spring_security.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;

	public User saveUserService(UserRegisterRequestDTO requestDTO) {
		Role role = roleRepository.findByRolename(requestDTO.getRolename())
				.orElseThrow(() -> new RuntimeException("role is not found"));

		User user = new User();

		user.setName(requestDTO.getUsername());
		user.setPassword(passwordEncoder.encode(requestDTO.getPassword()));
		user.setRoles(Set.of(role));

		return userRepository.save(role);
	}
}

