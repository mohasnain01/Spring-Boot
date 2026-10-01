package com.tcs.spring_data_jpa_mapping_one_to_many.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class Country {
	@Id
	private Integer id;
	private String name;
	private String capital;
	@OneToMany(mappedBy = "country")
	private List<States> states;
}
