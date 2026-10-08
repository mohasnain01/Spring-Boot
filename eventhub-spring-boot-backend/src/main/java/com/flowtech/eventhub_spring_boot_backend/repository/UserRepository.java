package com.flowtech.eventhub_spring_boot_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flowtech.eventhub_spring_boot_backend.entity.Role;
import com.flowtech.eventhub_spring_boot_backend.entity.User;
@Repository
public interface UserRepository extends JpaRepository<User, Integer>{

	Optional<User>findById(String name);
	
	boolean existsByEmail(String email);
	
	boolean existsByPhone(Long phone);

	Optional<User> findByEmail(String email);
		
}
