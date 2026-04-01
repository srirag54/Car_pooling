package com.org.car_pooling.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.org.car_pooling.entity.Ride;
import com.org.car_pooling.repo.RideRepo;
import com.org.car_pooling.repo.UserRepo;

@Service
public class RideService {

	@Autowired
	private RideRepo rideRepo;
	private UserRepo userRepo;
	
	public Ride createRide(Ride r) {
		return rideRepo.save(r);
	}
	
   public List<Ride> searchRide(String source,String destination){
	return rideRepo.findBySourceAndDestination(source, destination);
   }

   public void cancelRide(Long rideId){
       rideRepo.deleteById(rideId);
   }
	
}
