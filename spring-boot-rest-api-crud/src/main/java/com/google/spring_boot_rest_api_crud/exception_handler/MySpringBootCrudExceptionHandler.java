package com.google.spring_boot_rest_api_crud.exception_handler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MySpringBootCrudExceptionHandler {

	@ExceptionHandler(value = NullPointerException.class)
	public String handleNullPointerException(NullPointerException ex) {
		return "Null pointer exception occurred: " + ex.getMessage();
	}

	@ExceptionHandler(value = ProductNotFoundException.class)
	public ResponseEntity<String> handleProductNotFoundException(ProductNotFoundException ex) {

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}

	@ExceptionHandler(value = MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {

		List<FieldError> fieldErrors = ex.getFieldErrors();

		Map<String, String> errorMessages = new HashMap();

		for (FieldError fieldError : fieldErrors) {

			String attributeName = fieldError.getField();
			String errorMessage = fieldError.getDefaultMessage();

			errorMessages.put(attributeName, errorMessage);
		}

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessages);
	}
}
