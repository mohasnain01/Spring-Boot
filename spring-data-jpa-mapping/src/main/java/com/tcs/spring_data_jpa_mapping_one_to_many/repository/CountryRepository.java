package com.tcs.spring_data_jpa_mapping_one_to_many.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.spring_data_jpa_mapping_one_to_many.entity.Country;

public interface CountryRepository  extends JpaRepository<Country, Integer>{

}
