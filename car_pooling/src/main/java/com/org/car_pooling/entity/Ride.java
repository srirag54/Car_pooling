package com.org.car_pooling.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="rides")
@Data
public class Ride {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String source;
	private String destination;
	private LocalDateTime departureTime;
	private Integer availableSeats;
	private Double price;
	
	@ManyToOne
	@JoinColumn(name = "driver_id")
	private User driver;
	
}
