package com.google.spring_boot_rest_api_crud.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.google.spring_boot_rest_api_crud.dto.ProductRequestDTO;
import com.google.spring_boot_rest_api_crud.dto.ProductResponseDTO;
import com.google.spring_boot_rest_api_crud.entity.Product;
import com.google.spring_boot_rest_api_crud.exception_handler.ProductNotFoundException;
import com.google.spring_boot_rest_api_crud.mapper.ProductMapper;
import com.google.spring_boot_rest_api_crud.repository.ProductRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	private final ProductRepository productRepository;

	private final ProductMapper productMapper ;

	public ProductResponseDTO saveProduct(ProductRequestDTO requestDTO) {
		/* convert requestDTO to Product entity */

		Product product = productMapper.toProduct(requestDTO);

		Product dbProduct = productRepository.save(product);

		/* convert dbProduct to ProductResponseDTO */

		ProductResponseDTO responseDTO = productMapper.toProductResponseDTO(dbProduct);

		return responseDTO;
	}

	/**
	 * 
	 * This method saves multiple products to the database and returns a list of
	 * ProductResponseDTOs.
	 * 
	 * @param requestDTOs
	 * @return List<ProductResponseDTO>
	 */
	public List<ProductResponseDTO> saveMultipleProduct(List<ProductRequestDTO> requestDTOs) {

		// convert requestDTOs to Product entities
		List<Product> products = productMapper.toProduct(requestDTOs);

		// save products to database
		List<Product> dbProducts = productRepository.saveAll(products);

		// convert dbProducts to ProductResponseDTOs
		return productMapper.toProductResponseDTO(dbProducts);
	}

	/**
	 * getProductById method retrieves a product from the database by its ID and
	 * returns a ProductResponseDTO.
	 * 
	 * @param id
	 * @return ProductResponseDTO
	 */
	public ProductResponseDTO getProductById(int id) {

		Optional<Product> optional = productRepository.findById(id);

		if (optional.isPresent()) {

			Product product = optional.get();

			return productMapper.toProductResponseDTO(product);

		}
		return null;
	}

	public List<ProductResponseDTO> getProductByColor(String color) {

//		List<Product> products=productRepository.findByColor(color);
//		
//		List<ProductResponseDTO> responseDTOs = new ArrayList<ProductResponseDTO>();
//		
//		responseDTOs=products.stream()
//				.map(ProductResponseDTO::new)
//				.filter(ProductResponseDTO::pricegreaterThan)
//				.collect(Collectors.toList());
//		
//		System.out.println(responseDTOs);
//		
//		return responseDTOs;

		return productRepository.findByColor(color).stream().map(ProductResponseDTO::new)
				.filter(ProductResponseDTO::pricegreaterThan).collect(Collectors.toList());
	}

	@Transactional
	public ResponseEntity<String> deleteProductByPrice(Double price) {

		if (productRepository.existsByPrice(price)) {
			productRepository.deleteByPrice(price);
			return new ResponseEntity<String>("data deleted successfully", HttpStatus.ACCEPTED);
		}
		throw new ProductNotFoundException("product not found for price: " + price);
	}

	public Page<ProductResponseDTO> pagingProduct(int pageNumber){
		Page<Product> page = productRepository.findAll(PageRequest.of(pageNumber, 5));
		
		return page.map(p->productMapper.toProductResponseDTO(p));
	}
}
