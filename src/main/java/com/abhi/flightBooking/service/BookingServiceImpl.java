package com.abhi.flightBooking.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.abhi.flightBooking.dto.BookingRequestDTO;
import com.abhi.flightBooking.dto.BookingResponseDTO;
import com.abhi.flightBooking.dto.PassengerDTO;
import com.abhi.flightBooking.dto.PaymentRequestDTO;
import com.abhi.flightBooking.dto.PaymentResponseDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
import com.abhi.flightBooking.entity.Booking;
import com.abhi.flightBooking.entity.BookingStatus;
import com.abhi.flightBooking.entity.Flight;
import com.abhi.flightBooking.entity.Passenger;
import com.abhi.flightBooking.entity.Payment;
import com.abhi.flightBooking.exception.IdNotFoundException;
import com.abhi.flightBooking.exception.NoBookingFoundException;
import com.abhi.flightBooking.exception.NoPassengerFoundException;
import com.abhi.flightBooking.exception.NoPaymentFoundException;
import com.abhi.flightBooking.exception.StatusNotFoundException;
import com.abhi.flightBooking.repository.BookingRepository;
import com.abhi.flightBooking.repository.FlightsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class BookingServiceImpl implements BookingService {
	@Autowired
	private BookingRepository bookingRepository;
	@Autowired
	private FlightsRepository flightRepository;

	// 1)createBooking
	@Override
	public ResponseEntity<ResponseStructure<BookingResponseDTO>> createBooking(BookingRequestDTO dto) {
		// we need to first find the flight through flight id if it exist then proceed
		// to booking
		Optional<Flight> optFlight = flightRepository.findById(dto.getFlightId());
		if (optFlight.isEmpty()) {
			throw new IdNotFoundException("Flight not found with id: " + dto.getFlightId());
		}
		Flight flight = optFlight.get();
		// create Booking entity to proceed with booking and initialize the member of
		// booking
		Booking booking = new Booking();
		booking.setStatus(dto.getStatus());
		booking.setFlight(flight);
		// set the passengers using using requestDto
		List<Passenger> passengers = new ArrayList<>();
		if (dto.getPassengers() != null) {
			for (PassengerDTO pDto : dto.getPassengers()) {
				Passenger passenger = new Passenger();
				passenger.setName(pDto.getName());
				passenger.setAge(pDto.getAge());
				passenger.setGender(pDto.getGender());
				passenger.setContactInfo(pDto.getContactInfo());
				passenger.setSeatNumber(pDto.getSeatNumber());
				passenger.setBooking(booking);
				passengers.add(passenger);
			}
		} else {
			throw new NoPassengerFoundException("passenger not found");
		}
		booking.setPassengers(passengers);
		//
		PaymentRequestDTO payReq = dto.getPayment();
		if (payReq != null) {
			Payment payment = new Payment();
			payment.setAmount(payReq.getAmount());
			payment.setModeOfTransaction(payReq.getModeOfTransaction());
			payment.setStatus(payReq.getStatus());
			payment.setBooking(booking);
			booking.setPayment(payment);
		} else {
			throw new NoPaymentFoundException("payment is not not done");
		}
		// Save booking which saves passenger and payment too
		Booking saved = bookingRepository.save(booking);
		// send response
		BookingResponseDTO responseDTO = convertToBookingResponseDTO(saved);
		ResponseStructure<BookingResponseDTO> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Booking created successfully");
		response.setData(responseDTO);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	// 2)get all booking using findAll() method
	@Override
	public ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getAllBookings() {
		List<Booking> bookings = bookingRepository.findAll();
		List<BookingResponseDTO> dtos = new ArrayList<>();
		for (Booking b : bookings) {
			dtos.add(convertToBookingResponseDTO(b));
		}
		ResponseStructure<List<BookingResponseDTO>> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All bookings fetched successfully");
		response.setData(dtos);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	// 3)get particular booking using findById() method
	@Override
	public ResponseEntity<ResponseStructure<BookingResponseDTO>> getBookingById(Integer id) {
		Optional<Booking> opt = bookingRepository.findById(id);
		if (opt.isEmpty()) {
			throw new IdNotFoundException("Booking not found with id: " + id);
		}
		BookingResponseDTO dto = convertToBookingResponseDTO(opt.get());
		ResponseStructure<BookingResponseDTO> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Booking fetched successfully");
		response.setData(dto);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	// 4)find by flight id
	@Override
	public ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getBookingsByFlight(Integer flightId) {
		Optional<Flight> opt = flightRepository.findById(flightId);
		if (opt.isEmpty()) {
			throw new IdNotFoundException("Flight not found with id: " + flightId);
		}	
		Flight flight = opt.get();
		List<Booking> bookings = bookingRepository.findByFlightId(flight.getId());
		List<BookingResponseDTO> dtos = new ArrayList<>();
		for (Booking b : bookings) {
			dtos.add(convertToBookingResponseDTO(b));
		}
		ResponseStructure<List<BookingResponseDTO>> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Bookings fetched for flight id: " + flightId);
		response.setData(dtos);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	// 5) find by date ,here we can perform user can enter date and using
	// date.atStartOfDay(); date.atTime we can get the particular date +
	// time and using
	@Override
	public ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getBookingsByDate(LocalDate date) {
		LocalDateTime start = date.atStartOfDay();
		LocalDateTime end = date.atTime(LocalTime.MAX);
		List<Booking> bookings = bookingRepository.findByBookingDateBetween(start, end);
		if(bookings==null) {
			throw new NoBookingFoundException("no booking found exception");
		}
		List<BookingResponseDTO> dtos = new ArrayList<>();
		for (Booking b : bookings) {
			dtos.add(convertToBookingResponseDTO(b));
		}
		ResponseStructure<List<BookingResponseDTO>> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Bookings fetched for date: " + date);
		response.setData(dtos);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	// 6)find by status
	@Override
	public ResponseEntity<ResponseStructure<List<BookingResponseDTO>>> getBookingsByStatus(BookingStatus status) {
		List<Booking> bookings = bookingRepository.findByStatus(status);
		if(bookings==null) {
			throw new StatusNotFoundException("status is empty");
		}
		List<BookingResponseDTO> dtos = new ArrayList<>();
		for (Booking b : bookings) {
			dtos.add(convertToBookingResponseDTO(b));
		}
		ResponseStructure<List<BookingResponseDTO>> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Bookings fetched with status: " + status);
		response.setData(dtos);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	// 7)get passenger by booking
	@Override
	public ResponseEntity<ResponseStructure<List<PassengerDTO>>> getAllPassengersInBooking(Integer bookingId) {
		Optional<Booking> opt = bookingRepository.findById(bookingId);
		if (opt.isEmpty()) {
			throw new IdNotFoundException("Booking not found with id: " + bookingId);
		}
		Booking booking = opt.get();
		List<PassengerDTO> passengerDTOS = new ArrayList<>();
		if (booking.getPassengers() != null) {
			for (Passenger p : booking.getPassengers()) {
				passengerDTOS.add(convertToPassengerDTO(p));
			}
		}else {
			throw new NoPassengerFoundException("NO Passanger found");
		}
		ResponseStructure<List<PassengerDTO>> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passengers fetched for booking id: " + bookingId);
		response.setData(passengerDTOS);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	// 8)get payment details by booking
	@Override
	public ResponseEntity<ResponseStructure<PaymentResponseDTO>> getPaymentDetailsInBooking(Integer bookingId) {
		Optional<Booking> opt = bookingRepository.findById(bookingId);
		if (opt.isEmpty()) {
			throw new IdNotFoundException("Booking not found with id: " + bookingId);
		}
		Booking booking = opt.get();
		Payment payment = booking.getPayment();
		if (payment == null) {
			throw new NoPaymentFoundException("No payment found for booking id: " + bookingId);
		}
		PaymentResponseDTO dto = convertToPaymentResponseDTO(payment);
		ResponseStructure<PaymentResponseDTO> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payment details fetched for booking id: " + bookingId);
		response.setData(dto);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	// 9)update booking status
	@Override
	public ResponseEntity<ResponseStructure<BookingResponseDTO>> updateBookingStatus(Integer bookingId,
			BookingStatus status) {
		Optional<Booking> opt = bookingRepository.findById(bookingId);
		if (opt.isEmpty()) {
			throw new IdNotFoundException("Booking not found with id: " + bookingId);
		}
		Booking booking = opt.get();
		booking.setStatus(status);
		Booking updated = bookingRepository.save(booking);
		BookingResponseDTO dto = convertToBookingResponseDTO(updated);
		ResponseStructure<BookingResponseDTO> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Booking status updated successfully");
		response.setData(dto);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	// 10)delete booking
	@Override
	public ResponseEntity<ResponseStructure<String>> deleteBooking(Integer bookingId) {
		Optional<Booking> opt = bookingRepository.findById(bookingId);
		if (opt.isEmpty()) {
			throw new IdNotFoundException("Booking not found with id: " + bookingId);
		}
		bookingRepository.delete(opt.get());
		ResponseStructure<String> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Booking deleted successfully");
		response.setData("Booking with id " + bookingId + " removed");
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	private BookingResponseDTO convertToBookingResponseDTO(Booking booking) {
		BookingResponseDTO dto = new BookingResponseDTO();
		dto.setId(booking.getId());
		dto.setBookingDate(booking.getBookingDate());
		dto.setStatus(booking.getStatus());
		// Flight info
		Flight flight = booking.getFlight();
		if (flight != null) {
			com.abhi.flightBooking.dto.FlightResponseDTO fDto = new com.abhi.flightBooking.dto.FlightResponseDTO(
					flight.getId(), flight.getAirline(), flight.getSource(), flight.getDestination(),
					flight.getDepartureDateTime(), flight.getArrivalDateTime(), flight.getTotalSeats(),
					flight.getPrice());
			dto.setFlight(fDto);
		}
		// Passengers
		List<PassengerDTO> passengerDTOS = new ArrayList<>();
		if (booking.getPassengers() != null) {
			for (Passenger p : booking.getPassengers()) {
				passengerDTOS.add(convertToPassengerDTO(p));
			}
		}
		dto.setPassengers(passengerDTOS);
		// Payment
		Payment payment = booking.getPayment();
		if (payment != null) {
			dto.setPayment(convertToPaymentResponseDTO(payment));
		} else {
			dto.setPayment(null);
		}
		return dto;
	}

	private PassengerDTO convertToPassengerDTO(Passenger passenger) {
		PassengerDTO dto = new PassengerDTO();
		dto.setId(passenger.getId());
		dto.setName(passenger.getName());
		dto.setAge(passenger.getAge());
		dto.setGender(passenger.getGender());
		dto.setContactInfo(passenger.getContactInfo());
		dto.setSeatNumber(passenger.getSeatNumber());
		return dto;
	}

	private PaymentResponseDTO convertToPaymentResponseDTO(Payment payment) {
		PaymentResponseDTO dto = new PaymentResponseDTO();
		dto.setId(payment.getId());
		dto.setPaymentDate(payment.getPaymentDate());
		dto.setAmount(payment.getAmount());
		dto.setModeOfTransaction(payment.getModeOfTransaction());
		dto.setStatus(payment.getStatus());
		dto.setBookingId(payment.getBooking().getId());
		return dto;
	}
}
