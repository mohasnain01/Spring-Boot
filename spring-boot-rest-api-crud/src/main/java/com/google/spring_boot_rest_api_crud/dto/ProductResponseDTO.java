package com.google.spring_boot_rest_api_crud.dto;

import com.google.spring_boot_rest_api_crud.entity.Product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDTO {

	private int id;
	private String name;
	private String color;
	private double price;
	private int quantity;
	
	public ProductResponseDTO(Product product) {
		this.id = product.getId();
		this.name = product.getName();
		this.color = product.getColor();
		this.price = product.getPrice();
		this.quantity = product.getQuantity();
		
	}
	
	public boolean pricegreaterThan() {
		return this.getPrice() > 30000;
	}
}
