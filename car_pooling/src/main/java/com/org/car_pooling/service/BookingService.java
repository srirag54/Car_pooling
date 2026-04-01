package com.org.car_pooling.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.org.car_pooling.entity.Booking;
import com.org.car_pooling.entity.BookingStatus;
import com.org.car_pooling.entity.Ride;
import com.org.car_pooling.entity.User;
import com.org.car_pooling.repo.BookingRepo;
import com.org.car_pooling.repo.RideRepo;
import com.org.car_pooling.repo.UserRepo;

@Service
public class BookingService {

	@Autowired
	private BookingRepo bookingRepo;
	@Autowired
    private RideRepo rideRepo;
	@Autowired
    private UserRepo userRepo;
    
	public Booking bookRide(Long rideId,Long passengerId,Integer seats) {
		
		Ride ride=rideRepo.findById(rideId).orElseThrow(() -> new RuntimeException("Ride not found"));
		User passenger = userRepo.findById(passengerId).orElseThrow(() -> new RuntimeException("User not found"));
		
		
		
		Booking booking=new Booking();
		booking.setRide(ride);
		booking.setPassenger(passenger);
        booking.setSeatsBooked(seats);
        booking.setStatus(BookingStatus.PENDING);
//        if(ride.getAvailableSeats()<seats) {
//			throw new RuntimeException("Not enough seats available");
//			}
//        ride.setAvailableSeats(ride.getAvailableSeats()-seats);
//		rideRepo.save(ride);
//        booking.setStatus(BookingStatus.CONFIRMED);
		
        return bookingRepo.save(booking);
		
	}
	
	public Booking confirmBooking(Long bookingId,Long driverId) {

	    Booking booking = bookingRepo.findById(bookingId)
	            .orElseThrow(() -> new RuntimeException("Booking not found"));
	    
	    if (booking.getStatus() == BookingStatus.CANCELLED) {
	        throw new RuntimeException("Booking already cancelled");
	    }

	    Ride ride = booking.getRide();
	    
	    if (!ride.getDriver().getId().equals(driverId)) {
	        throw new RuntimeException("Only driver can confirm booking");
	    }


	    if (ride.getAvailableSeats() < booking.getSeatsBooked()) {
	        throw new RuntimeException("Not enough seats");
	    }

	    ride.setAvailableSeats(
	            ride.getAvailableSeats() - booking.getSeatsBooked()
	    );

	    rideRepo.save(ride);

	    booking.setStatus(BookingStatus.CONFIRMED);

	    return bookingRepo.save(booking);
	}
	
	public List<Booking> getUserBookings(Long userId){
        return bookingRepo.findByPassenger_Id(userId);
    }
	
	public List<Booking> getDriverBookings(Long driverId){

	    return bookingRepo.findByRide_Driver_Id(driverId);

	}
	
	public void cancelBooking(Long bookingId) {
		Booking booking=bookingRepo.findById(bookingId).orElseThrow(()->new RuntimeException("Booking not found"));
		 if (booking.getStatus() == BookingStatus.CONFIRMED) {
		Ride ride=booking.getRide();
		ride.setAvailableSeats(ride.getAvailableSeats()+booking.getSeatsBooked());
		rideRepo.save(ride);
		}
		   booking.setStatus(BookingStatus.CANCELLED);

		bookingRepo.save(booking);
	}
	

	
	
}
