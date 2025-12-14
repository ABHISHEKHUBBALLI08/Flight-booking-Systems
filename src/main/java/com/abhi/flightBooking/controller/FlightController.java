package com.abhi.flightBooking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.abhi.flightBooking.dto.FlightRequestDTO;
import com.abhi.flightBooking.dto.FlightResponseDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
import com.abhi.flightBooking.service.FlightService;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {
	@Autowired
	private FlightService flightService;

	// post->http://localhost:8080/flights
//  {
//  	  "airline": "Indigo",
//  	  "source": "Bengaluru",
//  	  "destination": "Delhi",
//  	  "departureDateTime": "2025-03-02T10:30:00",
//  	  "arrivalDateTime": "2025-03-02T13:00:00",
//  	  "totalSeats": 180,
//  	  "price": 5500.0
//  	}
	@PostMapping
	public ResponseEntity<ResponseStructure<FlightResponseDTO>> addFlight(@RequestBody FlightRequestDTO dto) {
		return flightService.addFlight(dto);
	}
	//get-> http://localhost:8080/flights
	@GetMapping
	public ResponseEntity<ResponseStructure<List<FlightResponseDTO>>> getAllFlights() {
		return flightService.getAllFlights();
	}
	//get->http://localhost:8080/flights/5
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<FlightResponseDTO>> getFlightById(@PathVariable Integer id) {
		return flightService.getFlightById(id);
	}
	//get->http://localhost:8080/flights/search?source=Bengaluru&destination=Mumbai
	@GetMapping("/search/route")
	public ResponseEntity<ResponseStructure<List<FlightResponseDTO>>> getBySourceAndDestination(
			@RequestParam String source, @RequestParam String destination) {
		return flightService.getFlightBySourceAndDestination(source, destination);
	}
	//get->http://localhost:8080/flights/airline?name=Indigo
	@GetMapping("/search/airline")
	public ResponseEntity<ResponseStructure<List<FlightResponseDTO>>> getFlightByAirline(@RequestParam String airline) {
		return flightService.getFlightByAirline(airline);
	}
	//put->http://localhost:8080/flights/5
//	{
//		  "airline": "Air India",
//		  "source": "Bengaluru",
//		  "destination": "Chennai",
//		  "departureDateTime": "2025-03-05T09:15:00",
//		  "arrivalDateTime": "2025-03-05T10:50:00",
//		  "totalSeats": 160,
//		  "price": 4200.0
//		}
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<FlightResponseDTO>> updateFlight(@PathVariable Integer id,
			@RequestBody FlightRequestDTO dto) {
		return flightService.updateFlight(id, dto);
	}
	//delete->http://localhost:8080/flights/5
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteFlight(@PathVariable Integer id) {
		return flightService.deleteFlight(id);
	}
}
