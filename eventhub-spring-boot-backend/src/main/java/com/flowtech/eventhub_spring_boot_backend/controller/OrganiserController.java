package com.flowtech.eventhub_spring_boot_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flowtech.eventhub_spring_boot_backend.entity.Event;
import com.flowtech.eventhub_spring_boot_backend.security.RoleDataInitializer;
import com.flowtech.eventhub_spring_boot_backend.service.EventService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/organiser")
@RequiredArgsConstructor
public class OrganiserController {

    private final RoleDataInitializer roleDataInitializer;

	private final EventService eventService;

	@PostMapping(value = "/register-event")
	public ResponseEntity<?> registerEvent(@RequestBody Event event){
		
		System.out.println("Event recived in controller: "+ event);
		return eventService.registerEvent(event);
		
	}
}
