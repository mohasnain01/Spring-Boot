package com.google.spring_boot_rest_api_crud.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class ProductRequestDTO {

	private int id;
	@Size(min = 3, max = 16, message = "Product name must be between 3 and 20 characters")
	private String name;
	
	private String color;
	@Max(value = 350, message = "Price cannot be greater than 350")
	private double price;
	@Max(value = 100, message = "Quantity cannot be greater than 100")
	@Min(value = 1, message = "Quantity cannot be less than 1")
	private int quantity;
	@PastOrPresent(message = "Manufacturing date cannot be in the future")
	@Schema($schema = "your mfd fromate must be YYYY-MM-DD")
	private LocalDate mfd;
	
}
