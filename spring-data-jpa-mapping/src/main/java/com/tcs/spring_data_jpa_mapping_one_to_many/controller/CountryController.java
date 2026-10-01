package com.tcs.spring_data_jpa_mapping_one_to_many.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.spring_data_jpa_mapping_one_to_many.dto.StatesRequestDTO;
import com.tcs.spring_data_jpa_mapping_one_to_many.entity.Country;
import com.tcs.spring_data_jpa_mapping_one_to_many.entity.States;
import com.tcs.spring_data_jpa_mapping_one_to_many.service.CountryService;
import com.tcs.spring_data_jpa_mapping_one_to_many.service.StatesService;

import org.springframework.web.bind.annotation.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/country")
public class CountryController {

	private final CountryService countryService;
	private final StatesService statesService;

	@PostMapping("/saveCountry")
	public Country saveCountry(@RequestBody Country country) {
		return countryService.saveCountry(country);
	}

	@PostMapping("/saveStates")
	public States saveStatesAndAssociatedWithCountry(@RequestBody StatesRequestDTO requestDTO) {
		return statesService.saveStatesAndAssociatedWithCountry(requestDTO);
	}
}

