package com.abhi.flightBooking.controller;
import com.abhi.flightBooking.dto.PassengerDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
import com.abhi.flightBooking.service.PassengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/passengers")
public class PassengerController {
    @Autowired
    private PassengerService passengerService;
    //get-> http://localhost:8080/passengers
    @GetMapping
    public ResponseEntity<ResponseStructure<List<PassengerDTO>>> getAllPassengers() {
        return passengerService.getAllPassengers();
    }
    //get->http://localhost:8080/passengers/5
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<PassengerDTO>> getPassengerById(@PathVariable Integer id) {
        return passengerService.getPassengerById(id);
    }
    //get->http://localhost:8080/passengers/contact?value=9998887776
    @GetMapping("/contact")
    public ResponseEntity<ResponseStructure<List<PassengerDTO>>> getPassengerByContact(
            @RequestParam String value) {
        return passengerService.getPassengerByContactInfo(value);
    }
    //get->http://localhost:8080/passengers/flight?flightId=3
    @GetMapping("/flight")
    public ResponseEntity<ResponseStructure<List<PassengerDTO>>> getPassengersByFlight(
            @RequestParam Integer flightId) {
        return passengerService.getPassengersByFlight(flightId);
    }
    //put->http://localhost:8080/passengers/5
    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<PassengerDTO>> updatePassenger(
            @PathVariable Integer id,
            @RequestBody PassengerDTO dto) {
        return passengerService.updatePassenger(id, dto);
    }
}
