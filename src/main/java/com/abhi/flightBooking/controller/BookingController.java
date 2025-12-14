package com.abhi.flightBooking.controller;

import com.abhi.flightBooking.dto.BookingRequestDTO;
import com.abhi.flightBooking.dto.BookingResponseDTO;
import com.abhi.flightBooking.dto.PassengerDTO;
import com.abhi.flightBooking.dto.PaymentResponseDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
import com.abhi.flightBooking.entity.BookingStatus;
import com.abhi.flightBooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {
	@Autowired
	private BookingService bookingService;

	// post->http://localhost:8080/bookings
	/*
	  { "flightId": 3, "status": "CONFIRMED", "passengers": [ { "name": "Abhi",
	  "age": 22, "gender": "MALE", "contactInfo": "9998887776", "seatNumber": "A12"
	 } ], "payment": { "amount": 9000, "modeOfTransaction": "UPI", "status":
	  "SUCCESS" } }
	 * 
	 */
	@PostMapping
	public ResponseEntity<ResponseStructure<BookingResponseDTO>> createBooking(@RequestBody BookingRequestDTO dto) {
		return bookingService.createBooking(dto);
	}
	//get->http://localhost:8080/bookings
	@GetMapping
	public ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getAllBookings() {
		return bookingService.getAllBookings();
	}
   //get->http://localhost:8080/bookings/5
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<BookingResponseDTO>> getBookingById(@PathVariable Integer id) {
		return bookingService.getBookingById(id);
	}
	//get->http://localhost:8080/bookings/search/flight?flightId=3
	@GetMapping("/search/flight")
	public ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getBookingsByFlight(
			@RequestParam Integer flightId) {
		return bookingService.getBookingsByFlight(flightId);
	}
	//get->http://localhost:8080/bookings/search/date?date=2025-02-10
	@GetMapping("/search/date")
	public ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getBookingsByDate(@RequestParam String date) {
		LocalDate localDate = LocalDate.parse(date); // expects format: 2025-02-10
		return bookingService.getBookingsByDate(localDate);
	}
	//get->http://localhost:8080/bookings/search/status?status=CONFIRMED
	@GetMapping("/search/status")
	public ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getBookingsByStatus(
			@RequestParam BookingStatus status) {
		return bookingService.getBookingsByStatus(status);
	}
	//get->http://localhost:8080/bookings/3/passengers
	@GetMapping("/{bookingId}/passengers")
	public ResponseEntity<ResponseStructure<List<PassengerDTO>>> getAllPassengersInBooking(
			@PathVariable Integer bookingId) {
		return bookingService.getAllPassengersInBooking(bookingId);
	}
	//get->http://localhost:8080/bookings/2/payment
	@GetMapping("/{bookingId}/payment")
	public ResponseEntity<ResponseStructure<PaymentResponseDTO>> getPaymentDetailsInBooking(
			@PathVariable Integer bookingId) {
		return bookingService.getPaymentDetailsInBooking(bookingId);
	}
	//put->http://localhost:8080/bookings/4/status?status=CANCELLED
	@PutMapping("/{bookingId}/status")
	public ResponseEntity<ResponseStructure<BookingResponseDTO>> updateBookingStatus(@PathVariable Integer bookingId,
			@RequestParam BookingStatus status) {
		return bookingService.updateBookingStatus(bookingId, status);
	}
	//delete->http://localhost:8080/bookings/4
	@DeleteMapping("/{bookingId}")
	public ResponseEntity<ResponseStructure<String>> deleteBooking(@PathVariable Integer bookingId) {
		return bookingService.deleteBooking(bookingId);
	}
}
