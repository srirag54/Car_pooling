package com.org.car_pooling.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.org.car_pooling.entity.Ride;

public interface RideRepo extends JpaRepository<Ride, Long> {

    List<Ride> findBySourceAndDestination(String source,String destination);

}
