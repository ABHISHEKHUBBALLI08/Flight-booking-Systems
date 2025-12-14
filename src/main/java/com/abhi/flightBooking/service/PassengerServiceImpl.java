package com.abhi.flightBooking.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.abhi.flightBooking.dto.PassengerDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
import com.abhi.flightBooking.entity.Passenger;
import com.abhi.flightBooking.exception.FlightNotFoundException;
import com.abhi.flightBooking.exception.IdNotFoundException;
import com.abhi.flightBooking.exception.NoPassengerFoundException;
import com.abhi.flightBooking.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
@Service
public class PassengerServiceImpl implements PassengerService {
    @Autowired
    private PassengerRepository passengerRepository;
    // 2)get all passengers
    @Override
    public ResponseEntity<ResponseStructure<List<PassengerDTO>>> getAllPassengers() {
        List<Passenger> passengers = passengerRepository.findAll();
        if(passengers==null) {
        	throw new NoPassengerFoundException("NO passanger found exception");
        }
        List<PassengerDTO> dtos = new ArrayList<>();
        for (Passenger p : passengers) {
            dtos.add(convertToDTO(p));
        }
        ResponseStructure<List<PassengerDTO>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("All passengers fetched successfully");
        response.setData(dtos);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    // get passenger by id
    @Override
    public ResponseEntity<ResponseStructure<PassengerDTO>> getPassengerById(Integer id) {
        Optional<Passenger> opt = passengerRepository.findById(id);
        if (opt.isEmpty()) {
            throw new IdNotFoundException("Passenger not found with id: " + id);
        }
        PassengerDTO dto = convertToDTO(opt.get());
        ResponseStructure<PassengerDTO> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Passenger fetched successfully");
        response.setData(dto);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    // get passenger by contact
    @Override
    public ResponseEntity<ResponseStructure<List<PassengerDTO>>> getPassengerByContactInfo(String contactInfo) {
        List<Passenger> passengers = passengerRepository.findByContactInfo(contactInfo);
        if(passengers==null) {
        	throw new NoPassengerFoundException("NO passanger found exception");
        }
        List<PassengerDTO> dtos = new ArrayList<>();
        for (Passenger p : passengers) {
            dtos.add(convertToDTO(p));
        }
        ResponseStructure<List<PassengerDTO>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Passengers fetched with contact: " + contactInfo);
        response.setData(dtos);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    // get passenger by flight
    @Override
    public ResponseEntity<ResponseStructure<List<PassengerDTO>>> getPassengersByFlight(Integer flightId) {

        List<Passenger> passengers = passengerRepository.findByBookingFlightId(flightId);
        if(passengers==null) {
        	throw new NoPassengerFoundException("NO passanger found exception");
        }
        List<PassengerDTO> dtos = new ArrayList<>();
        for (Passenger p : passengers) {
            dtos.add(convertToDTO(p));
        }
        ResponseStructure<List<PassengerDTO>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Passengers fetched for flight id: " + flightId);
        response.setData(dtos);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    // update passenger info
    @Override
    public ResponseEntity<ResponseStructure<PassengerDTO>> updatePassenger(Integer id, PassengerDTO dto) {

        Optional<Passenger> opt = passengerRepository.findById(id);
        if (opt.isEmpty()) {
            throw new IdNotFoundException("Passenger not found with id: " + id);
        }
        Passenger passenger = opt.get();
        passenger.setName(dto.getName());
        passenger.setAge(dto.getAge());
        passenger.setGender(dto.getGender());
        passenger.setContactInfo(dto.getContactInfo());
        passenger.setSeatNumber(dto.getSeatNumber());
        Passenger updated = passengerRepository.save(passenger);
        PassengerDTO updatedDTO = convertToDTO(updated);
        ResponseStructure<PassengerDTO> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Passenger updated successfully");
        response.setData(updatedDTO);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //Helper method 
    private PassengerDTO convertToDTO(Passenger passenger) {
        PassengerDTO dto = new PassengerDTO();
        dto.setId(passenger.getId());
        dto.setName(passenger.getName());
        dto.setAge(passenger.getAge());
        dto.setGender(passenger.getGender());
        dto.setContactInfo(passenger.getContactInfo());
        dto.setSeatNumber(passenger.getSeatNumber());
        return dto;
    }
}
