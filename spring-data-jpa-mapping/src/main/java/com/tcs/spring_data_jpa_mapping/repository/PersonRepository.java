package com.tcs.spring_data_jpa_mapping.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.spring_data_jpa_mapping.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Integer>{

}
