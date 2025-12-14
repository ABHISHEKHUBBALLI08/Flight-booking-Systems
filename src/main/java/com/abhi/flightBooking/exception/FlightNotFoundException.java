package com.abhi.flightBooking.exception;

public class FlightNotFoundException  extends RuntimeException{
	public FlightNotFoundException(String message) {
		super(message);
	}

}
