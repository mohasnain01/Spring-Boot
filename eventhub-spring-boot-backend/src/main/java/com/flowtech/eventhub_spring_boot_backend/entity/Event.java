package com.flowtech.eventhub_spring_boot_backend.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.flowtech.eventhub_spring_boot_backend.enums.EventVerification;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Event {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@SequenceGenerator(name = "event", sequenceName = "event_seq", allocationSize = 98768)
	@Id
	private Integer id;
	private String name;
	private String description;
	private String location;
	private String dateTime;
	@CreationTimestamp
	private LocalDateTime createdAt;
	private double ticketPrice;
	private int availabeTickets;
	@Enumerated(EnumType.STRING)
	private EventVerification status = EventVerification.PENDING;
	
	@ManyToOne
	@JoinColumn(name = "Organiser_id")
	private User user;
	
}
