package com.tcs.spring_data_jpa_mapping.service;

import org.springframework.stereotype.Service;

import com.tcs.spring_data_jpa_mapping.dto.AdharPersonRessponseDTO;
import com.tcs.spring_data_jpa_mapping.entity.Adhar;
import com.tcs.spring_data_jpa_mapping.entity.Person;
import com.tcs.spring_data_jpa_mapping.repository.AdharRepository;
import com.tcs.spring_data_jpa_mapping.repository.PersonRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonAdharService {

	private final PersonRepository personRepository;
	private final AdharRepository adharRepository;

	public Person savePersonAdharService(Person person) {
		System.out.println(person + " service wala method");
		return personRepository.save(person);
	}

	public Person getPersonByIdService(Integer personId) {
		return personRepository.findById(personId).orElseThrow(() -> new RuntimeException("given id not found"));
	}

	public AdharPersonRessponseDTO getAdharByIdService(Long adharId) {
		Adhar adhar = adharRepository.findById(adharId).orElseThrow(() -> new RuntimeException("given id not found"));
		Person person = adhar.getPerson();
		return new AdharPersonRessponseDTO(adhar, person.getId(), person.getName());
	}

}
