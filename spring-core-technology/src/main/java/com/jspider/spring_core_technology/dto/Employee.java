package com.jspider.spring_core_technology.dto;

import org.springframework.stereotype.Component;

@Component(value = "empdto")
public class Employee {

	public String getEmployeeName() {
		return "employee Name is Mo-Hasnain";
	}
}
