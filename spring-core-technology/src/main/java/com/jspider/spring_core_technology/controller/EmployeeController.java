package com.jspider.spring_core_technology.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.jspider.spring_core_technology.config.MyApplicationConfig;
import com.jspider.spring_core_technology.entity.Employee;
import com.jspider.spring_core_technology.service.EmployeeService;

public class EmployeeController {

	public static void main(String[] args) {
		ApplicationContext applicationContext = new AnnotationConfigApplicationContext(MyApplicationConfig.class);
		
		Employee employee = (Employee) applicationContext.getBean("employee");
		
		EmployeeService employeeService = (EmployeeService) applicationContext.getBean("employeeService");
		employee.m2();
	}
}
