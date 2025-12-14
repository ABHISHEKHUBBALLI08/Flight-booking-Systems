package com.abhi.flightBooking.service;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.ResponseEntity;
import com.abhi.flightBooking.dto.BookingRequestDTO;
import com.abhi.flightBooking.dto.BookingResponseDTO;
import com.abhi.flightBooking.dto.PassengerDTO;
import com.abhi.flightBooking.dto.PaymentResponseDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
import com.abhi.flightBooking.entity.BookingStatus;

public interface BookingService {
    ResponseEntity<ResponseStructure<BookingResponseDTO>> createBooking(BookingRequestDTO dto);
    ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getAllBookings();
    ResponseEntity<ResponseStructure<BookingResponseDTO>> getBookingById(Integer id);
    ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getBookingsByFlight(Integer flightId);
    ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getBookingsByDate(LocalDate date);
    ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getBookingsByStatus(BookingStatus status);
    ResponseEntity<ResponseStructure<List<PassengerDTO>>> getAllPassengersInBooking(Integer bookingId);
    ResponseEntity<ResponseStructure<PaymentResponseDTO>> getPaymentDetailsInBooking(Integer bookingId);
    ResponseEntity<ResponseStructure<BookingResponseDTO>> updateBookingStatus(Integer bookingId, BookingStatus status);
    ResponseEntity<ResponseStructure<String>> deleteBooking(Integer bookingId);
	
}
