package com.abhi.flightBooking.repository;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.flightBooking.entity.Booking;
import com.abhi.flightBooking.entity.BookingStatus;

public interface BookingRepository  extends JpaRepository<Booking, Integer> {

	List<Booking> findByFlightId(Integer flightId);

	List<Booking> findByBookingDateBetween(LocalDateTime start, LocalDateTime end);

	List<Booking> findByStatus(BookingStatus status);

}
