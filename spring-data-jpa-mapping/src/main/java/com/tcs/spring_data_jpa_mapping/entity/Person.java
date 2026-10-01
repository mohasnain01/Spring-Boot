package com.tcs.spring_data_jpa_mapping.entity;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@JsonPropertyOrder({"id","name","adhar"})
@ToString(exclude = {"adhar"})
public class Person {
	@Id
	private Integer id;
	private String name;
	@OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
	@JoinColumn(name ="adharNumber")
	private Adhar adhar;
}
