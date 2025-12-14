package com.abhi.flightBooking.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.flightBooking.entity.Passenger;

public interface PassengerRepository  extends JpaRepository<Passenger, Integer> {

	List<Passenger> findByContactInfo(String contactInfo);

	List<Passenger> findByBookingFlightId(Integer flightId);

}
