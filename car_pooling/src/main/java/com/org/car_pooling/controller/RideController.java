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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.org.car_pooling.entity.Ride;
import com.org.car_pooling.service.RideService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/rides")
public class RideController {

	@Autowired
	RideService rideservice;
	
	@PostMapping("/create")
	public Ride createRide(@RequestBody Ride ride) {
		return rideservice.createRide(ride) ;
	}
	
	@GetMapping("/search")
	public List<Ride> searchRide(@RequestParam String source,@RequestParam String destination){
		return rideservice.searchRide(source, destination);
	}
	
	@DeleteMapping("/{rideId}")
	public void cancelRide(@PathVariable Long rideId) {
		rideservice.cancelRide(rideId);
	}
}
