package com.google.spring_boot_rest_api_crud.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.google.spring_boot_rest_api_crud.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

	List<Product> findByColor(String color);

	void deleteByPrice(Double price);

	boolean existsByPrice(Double price);

}
