package com.flowtech.eventhub_spring_boot_backend.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;
@Entity
@Getter
@Setter
public class Booking {
	@Id
	@GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY, generator = "booking")
	private int bookingId;
	private int quantity;
	private double totalPrice1;
	private String paymentStatus;
	private LocalDateTime eventDateTime;
	@CreationTimestamp
	private LocalDateTime bookingDateTime;
	@ManyToOne
	private Event event;
	@OneToOne
	private User user;
 
}
