package com.abhi.flightBooking.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.abhi.flightBooking.entity.Flight;

public interface FlightsRepository extends JpaRepository<Flight, Integer> {

	List<Flight> findBySourceAndDestination(String source, String destination);
	List<Flight> findByAirline(String airline);

}
