package com.org.car_pooling.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.org.car_pooling.entity.Booking;

public interface BookingRepo extends JpaRepository<Booking, Long> {

	List<Booking> findByPassenger_Id(Long passengerId);
	
    List<Booking> findByRide_Driver_Id(Long driverId);

}
