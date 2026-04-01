package com.org.car_pooling.controller;

import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.org.car_pooling.dto.BookingRequest;
import com.org.car_pooling.dto.ConfirmRequest;
import com.org.car_pooling.entity.Booking;
import com.org.car_pooling.service.BookingService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/booking")
public class BookingController {

	@Autowired
	BookingService bookingservice;
	
	@PostMapping("/book")
	public Booking bookRide(@RequestBody BookingRequest request) {
		return bookingservice.bookRide(request.getRideId(), request.getPassengerId(), request.getSeats());
	}
	
	@GetMapping("/user/{userId}")
	public List<Booking> getUserBookings(@PathVariable Long userId){
		return bookingservice.getUserBookings(userId);	
	}
	
	@GetMapping("/driver/{driverId}")
	public List<Booking> getDriverBookings(@PathVariable Long driverId){

	    return bookingservice.getDriverBookings(driverId);

	}
	
	@DeleteMapping("/{bookingId}")
	public void cancelBooking(@PathVariable Long bookingId) {
		bookingservice.cancelBooking(bookingId);
	}
	
	@PostMapping("/confirm")
	public Booking confirmBooking(@RequestBody ConfirmRequest request) {
		return bookingservice.confirmBooking(request.getBookingId(),request.getDriverId());
		
	}
}
