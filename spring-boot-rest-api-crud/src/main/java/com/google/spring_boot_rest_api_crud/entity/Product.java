package com.google.spring_boot_rest_api_crud.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
@Data
@Entity
public class Product {
	@Id
	private Integer id;
	private String name;
	private String color;
	private Double price;
	private Integer quantity;
	private LocalDate mfd;
}
