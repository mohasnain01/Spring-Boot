package com.tcs.spring_data_jpa_mapping.dto;

import com.tcs.spring_data_jpa_mapping.entity.Adhar;
import com.tcs.spring_data_jpa_mapping.entity.Person;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class AdharPersonRessponseDTO {
	private Adhar adhar;
	private Integer id;
	private String name;	
}
