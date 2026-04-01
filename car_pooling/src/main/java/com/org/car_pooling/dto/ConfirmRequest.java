package com.org.car_pooling.dto;

import lombok.Data;

@Data
public class ConfirmRequest {

	private Long bookingId;
	private Long driverId;
}
