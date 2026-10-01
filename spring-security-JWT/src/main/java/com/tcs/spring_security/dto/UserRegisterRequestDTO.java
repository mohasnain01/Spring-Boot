package com.tcs.spring_security.dto;

import lombok.Data;

@Data
public class UserRegisterRequestDTO {
	
	private String username;
	private String password;
	private String rolename;

}
