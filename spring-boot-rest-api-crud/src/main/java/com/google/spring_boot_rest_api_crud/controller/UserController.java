package com.google.spring_boot_rest_api_crud.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "api/v1/users")
public class UserController {

	@GetMapping("/getUsers")
	public String getUsers() {

		String name = null;

		System.out.println(name.trim());

		return "this is my first spring boot rest api";
	}
}
