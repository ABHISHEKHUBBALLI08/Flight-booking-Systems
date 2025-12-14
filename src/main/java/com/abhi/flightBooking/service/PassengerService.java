package com.abhi.flightBooking.service;
import java.util.List;
import org.springframework.http.ResponseEntity;
import com.abhi.flightBooking.dto.PassengerDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
public interface PassengerService {
    ResponseEntity<ResponseStructure<List<PassengerDTO>>> getAllPassengers();
    ResponseEntity<ResponseStructure<PassengerDTO>> getPassengerById(Integer id);
    ResponseEntity<ResponseStructure<List<PassengerDTO>>> getPassengerByContactInfo(String contactInfo);
    ResponseEntity<ResponseStructure<List<PassengerDTO>>> getPassengersByFlight(Integer flightId);
    ResponseEntity<ResponseStructure<PassengerDTO>> updatePassenger(Integer id, PassengerDTO dto);
}
