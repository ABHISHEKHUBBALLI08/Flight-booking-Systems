package com.abhi.flightBooking.service;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.abhi.flightBooking.dto.FlightRequestDTO;
import com.abhi.flightBooking.dto.FlightResponseDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
import com.abhi.flightBooking.entity.Flight;
import com.abhi.flightBooking.exception.FlightNotFoundException;
import com.abhi.flightBooking.exception.IdNotFoundException;
import com.abhi.flightBooking.repository.FlightsRepository;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightsRepository flightRepository;

    @Override
    public ResponseEntity<ResponseStructure<FlightResponseDTO>> addFlight(FlightRequestDTO dto) {
        Flight flight = new Flight();
        flight.setAirline(dto.getAirline());
        flight.setSource(dto.getSource());
        flight.setDestination(dto.getDestination());
        flight.setDepartureDateTime(dto.getDepartureDateTime());
        flight.setArrivalDateTime(dto.getArrivalDateTime());
        flight.setTotalSeats(dto.getTotalSeats());
        flight.setPrice(dto.getPrice());

        ResponseStructure<FlightResponseDTO> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Flight added successfully");
        response.setData(convertToResponseDTO((Flight)flightRepository.save(flight)));
        return new ResponseEntity< ResponseStructure<FlightResponseDTO>>(response, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ResponseStructure<List<FlightResponseDTO>>> getAllFlights() {
        List<Flight> flights = flightRepository.findAll();
        if(flights==null) {
        	throw new FlightNotFoundException("NO flight found");
        }
        List<FlightResponseDTO> dtos = new ArrayList<>();
        for (Flight f : flights) {
            dtos.add(convertToResponseDTO(f));
        }
        ResponseStructure<List<FlightResponseDTO>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("All flights fetched successfully");
        response.setData(dtos);
        return new ResponseEntity<ResponseStructure<List<FlightResponseDTO>>>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseStructure<FlightResponseDTO>> getFlightById(Integer id) {
        Optional<Flight> opt = flightRepository.findById(id);
        if (opt.isEmpty()) {
            throw new IdNotFoundException("Flight not found with id: " + id);
        }
        ResponseStructure<FlightResponseDTO> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Flight fetched successfully");
        response.setData(convertToResponseDTO(opt.get()));
        return new ResponseEntity<ResponseStructure<FlightResponseDTO>>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseStructure<List<FlightResponseDTO>>> getFlightBySourceAndDestination(String source,String destination) {
        List<Flight> flights = flightRepository.findBySourceAndDestination(source, destination);
        if(flights==null) {
        	throw new FlightNotFoundException("NO flight found exception");
        }
        List<FlightResponseDTO> dtos = new ArrayList<>();
        for (Flight f : flights) {
            dtos.add(convertToResponseDTO(f));
        }
        ResponseStructure<List<FlightResponseDTO>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Flights fetched by route");
        response.setData(dtos);
        return new ResponseEntity<ResponseStructure<List<FlightResponseDTO>> >(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseStructure<List<FlightResponseDTO>>> getFlightByAirline(String airline) {
        List<Flight> flights = flightRepository.findByAirline(airline);
        if(flights==null) {
        	throw new FlightNotFoundException("NO flight found exception");
        }
        List<FlightResponseDTO> dtos = new ArrayList<>();
        for (Flight f : flights) {
            dtos.add(convertToResponseDTO(f));
        }
        ResponseStructure<List<FlightResponseDTO>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Flights fetched by airline");
        response.setData(dtos);
        return new ResponseEntity<ResponseStructure<List<FlightResponseDTO>>>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseStructure<FlightResponseDTO>> updateFlight(Integer id, FlightRequestDTO dto) {
        Optional<Flight> opt = flightRepository.findById(id);
        if (opt.isEmpty()) {
            throw new IdNotFoundException("Flight not found with id: " + id);
        }
        Flight flight = opt.get();
        flight.setAirline(dto.getAirline());
        flight.setSource(dto.getSource());
        flight.setDestination(dto.getDestination());
        flight.setDepartureDateTime(dto.getDepartureDateTime());
        flight.setArrivalDateTime(dto.getArrivalDateTime());
        flight.setTotalSeats(dto.getTotalSeats());
        flight.setPrice(dto.getPrice());
        Flight updated = (Flight)flightRepository.save(flight);

        ResponseStructure<FlightResponseDTO> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Flight updated successfully");
        response.setData(convertToResponseDTO(updated));
        return new ResponseEntity<ResponseStructure<FlightResponseDTO>>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ResponseStructure<String>> deleteFlight(Integer id) {

        Optional<Flight> opt = flightRepository.findById(id);
        if (opt.isEmpty()) {
            throw new IdNotFoundException("Flight not found with id: " + id);
        }
        flightRepository.delete(opt.get());
        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Flight deleted successfully");
        response.setData("Removed flight with id " + id);
        return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
    }
    // ------------------------------------------------ Helper Method ------------------------------------------------
    private FlightResponseDTO convertToResponseDTO(Flight flight) {
        FlightResponseDTO dto = new FlightResponseDTO();

        dto.setId(flight.getId());
        dto.setAirline(flight.getAirline());
        dto.setSource(flight.getSource());
        dto.setDestination(flight.getDestination());
        dto.setDepartureDateTime(flight.getDepartureDateTime());
        dto.setArrivalDateTime(flight.getArrivalDateTime());
        dto.setTotalSeats(flight.getTotalSeats());
        dto.setPrice(flight.getPrice());

        return dto;
    }
}
