package com.tcs.spring_security.service;

import org.springframework.stereotype.Service;

import com.tcs.spring_security.entity.Role;
import com.tcs.spring_security.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleService {

	private final RoleRepository roleRepository;

	public Role saveRoleService(Role role) {
		return roleRepository.save(role);
	}
}
