package com.tcs.spring_data_jpa_mapping.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.spring_data_jpa_mapping.dto.AdharPersonRessponseDTO;
import com.tcs.spring_data_jpa_mapping.entity.Person;
import com.tcs.spring_data_jpa_mapping.service.PersonAdharService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/personAdhar")
public class PersonAdharController {

	private final PersonAdharService personAdharService;

	@PostMapping(value = "/savePersonAdhar")
	public Person savePersonAdharController(@RequestBody Person person) {
		return personAdharService.savePersonAdharService(person);
	}

	@GetMapping(value = "/getPersonById/{personId}")
	public Person getPersonByIdService(@PathVariable Integer personId) {
		return personAdharService.getPersonByIdService(personId);
	}

	@GetMapping(value = "/getAdharById/{adharId}")
	public AdharPersonRessponseDTO getAdharByIdService(@PathVariable Long adharId) {
		return personAdharService.getAdharByIdService(adharId);

	}
}