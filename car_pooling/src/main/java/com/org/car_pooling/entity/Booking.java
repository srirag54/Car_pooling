package com.org.car_pooling.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="booking")
@Data
public class Booking {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
    @JoinColumn(name = "ride_id")
    private Ride ride;
	
	@ManyToOne
    @JoinColumn(name = "passenger_id")
    private User passenger;
	
    private Integer seatsBooked;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;
}
