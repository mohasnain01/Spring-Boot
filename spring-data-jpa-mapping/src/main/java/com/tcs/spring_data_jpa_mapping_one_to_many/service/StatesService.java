package com.tcs.spring_data_jpa_mapping_one_to_many.service;

import org.springframework.stereotype.Service;

import com.tcs.spring_data_jpa_mapping_one_to_many.dto.StatesRequestDTO;
import com.tcs.spring_data_jpa_mapping_one_to_many.entity.Country;
import com.tcs.spring_data_jpa_mapping_one_to_many.entity.States;
import com.tcs.spring_data_jpa_mapping_one_to_many.repository.CountryRepository;
import com.tcs.spring_data_jpa_mapping_one_to_many.repository.StatesRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StatesService {

	private final StatesRepository statesRepository;
	private final CountryRepository countryrepository;

	public States saveStatesAndAssociatedWithCountry(StatesRequestDTO requestDTO) {
		Country country = countryrepository.findById(requestDTO.getCountryId())
				.orElseThrow(() -> new RuntimeException("given country id is not found"));

		States states = new States();

		states.setId(requestDTO.getStatesId());
		states.setName(requestDTO.getStatesName());
		states.setCountry(country);

		return statesRepository.save(states);
	}
}
