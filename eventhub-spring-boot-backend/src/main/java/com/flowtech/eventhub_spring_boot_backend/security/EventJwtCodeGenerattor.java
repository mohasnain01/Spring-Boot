package com.flowtech.eventhub_spring_boot_backend.security;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventJwtCodeGenerattor {

	private final JwtEncoder JwtEncoder;

	public String generateJwtCode(Authentication authentication) {
		Instant instantNow = Instant.now();
		
		List<String> roles = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
		//define the Jwt claims or token//
		
		JwtClaimsSet claims = JwtClaimsSet.builder().issuer("event-hub").subject(authentication.getName()) // Or
				// authenticator.getName()
				.issuedAt(instantNow).expiresAt(instantNow.plus(1, ChronoUnit.HOURS)) // Set expiration time
				.claim("scope", roles) // Custom claims if needed
				.build();
		return JwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
	}

	

}
