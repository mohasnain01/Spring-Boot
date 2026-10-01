package com.tcs.spring_data_jpa_mapping.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@Entity@ToString(exclude = {"person"})
public class Adhar {	
	@Id
	private Long adharNumber;
	private String fatherName;
	@OneToOne(mappedBy = "adhar")
	@JsonBackReference
	private Person person;
}
