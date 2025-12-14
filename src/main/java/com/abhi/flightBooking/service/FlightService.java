package com.abhi.flightBooking.service;
import org.springframework.http.ResponseEntity;

import com.abhi.flightBooking.dto.FlightRequestDTO;
import com.abhi.flightBooking.dto.FlightResponseDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
import java.util.List;

public interface FlightService {
    ResponseEntity<ResponseStructure<FlightResponseDTO>> addFlight(FlightRequestDTO dto);
    ResponseEntity<ResponseStructure<List<FlightResponseDTO>>> getAllFlights();
    ResponseEntity<ResponseStructure<FlightResponseDTO>> getFlightById(Integer id);
    ResponseEntity<ResponseStructure<List<FlightResponseDTO>>> getFlightBySourceAndDestination(
            String source,String destination);
    ResponseEntity<ResponseStructure<List<FlightResponseDTO>>> getFlightByAirline(String airline);
    ResponseEntity<ResponseStructure<FlightResponseDTO>> updateFlight(Integer id, FlightRequestDTO dto);
    ResponseEntity<ResponseStructure<String>> deleteFlight(Integer id);
}
