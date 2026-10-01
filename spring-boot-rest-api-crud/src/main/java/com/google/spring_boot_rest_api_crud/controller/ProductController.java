package com.google.spring_boot_rest_api_crud.controller;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.google.spring_boot_rest_api_crud.dto.ProductRequestDTO;
import com.google.spring_boot_rest_api_crud.dto.ProductResponseDTO;
import com.google.spring_boot_rest_api_crud.entity.Product;
import com.google.spring_boot_rest_api_crud.repository.ProductRepository;
import com.google.spring_boot_rest_api_crud.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "api/v1/products")
@RequiredArgsConstructor
@Tag(name = "PRODUCT-CONTROLLER", description = "REST API controller responsible for handling product management operations. "
		+ "It provides endpoints to create and register products individually or in bulk, retrieve products using "
		+ "different search criteria such as product ID and color, and remove products based on their price. "
		+ "The controller accepts and returns DTOs to maintain a clear separation between the API layer and the underlying "
		+ "domain model. Request validation is applied where required, while business logic is delegated to the ProductService layer. "
		+ "In addition, the controller exposes simple arithmetic endpoints for demonstrating path-variable and request-parameter handling "
		+ "in a Spring Boot REST API.")
public class ProductController {

	private  ProductService productService;

	@GetMapping("/getProducts")
	public String getProducts() {
		return "this is my first spring boot rest api";
	}

	@GetMapping("/addTwoNumber/{a}/{b}")
	public Integer addTwoNumber(@PathVariable Integer a, @PathVariable Integer b) {

		return a + b;
	}

	@GetMapping("/multiplyOfTwoNumbers")
	public Integer multipleOfTwoNumber(@RequestParam(name = "a1") Integer a, @RequestParam(name = "b1") Integer b) {
		return a * b;
	}

	@PostMapping("/registerProduct")
	public ProductResponseDTO registerProduct(@RequestBody @Valid ProductRequestDTO dto) {

		System.out.println(dto);

		return productService.saveProduct(dto);
	}

	@PostMapping("/registerMultipleProduct")
	@Operation(summary = "mutipleProductRegister", description = "jhagjysdgbuyguaydgsdhgfvhjafhvjhfehjvd")
	public List<ProductResponseDTO> registerMultipleProduct(@RequestBody List<ProductRequestDTO> dto) {

		return productService.saveMultipleProduct(dto);
	}

	@GetMapping("/getProductById/{id}")
	public ProductResponseDTO getProductById(@PathVariable int id) {
		return productService.getProductById(id);
	}

	@GetMapping("/getProductByColor/{color}")
	public List<ProductResponseDTO> getProductByColor(@PathVariable String color) {

		return productService.getProductByColor(color);
	}

	@DeleteMapping("/deleteProductByPrice/{price}")
	public ResponseEntity<String> deleteProductByPrice(@PathVariable Double price) {
		return productService.deleteProductByPrice(price);
	}
	

}
