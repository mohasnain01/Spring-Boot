package com.tcs.spring_data_jpa_mapping_one_to_many.service;

import org.springframework.stereotype.Service;

import com.tcs.spring_data_jpa_mapping_one_to_many.entity.Country;
import com.tcs.spring_data_jpa_mapping_one_to_many.repository.CountryRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class CountryService {

	private final CountryRepository countryRepository;
	public Country saveCountry(Country country) {
		return countryRepository.save(country);
	}
}
