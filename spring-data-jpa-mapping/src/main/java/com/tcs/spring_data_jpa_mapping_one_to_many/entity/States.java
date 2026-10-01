package com.tcs.spring_data_jpa_mapping_one_to_many.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
@Entity
@Getter
@Setter
public class States {
	@Id
	private Integer id;
	private String name;
	@ManyToOne
	@JsonManagedReference
	private Country country;
}
