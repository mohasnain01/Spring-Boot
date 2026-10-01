package com.google.spring_boot_rest_api_crud.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import com.google.spring_boot_rest_api_crud.dto.ProductRequestDTO;
import com.google.spring_boot_rest_api_crud.dto.ProductResponseDTO;
import com.google.spring_boot_rest_api_crud.entity.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

	public Product toProduct(ProductRequestDTO requestDTO);

	public ProductResponseDTO toProductResponseDTO(Product product);

	public List<Product> toProduct(List<ProductRequestDTO> dtos);

	public List<ProductResponseDTO> toProductResponseDTO(List<Product> products);
	
	public Page<ProductResponseDTO> toProductPage(Page<Product> products);
}
