package com.abhi.flightBooking.dto;
import com.abhi.flightBooking.entity.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDTO {
    private Integer id;
    private LocalDateTime bookingDate;
    private BookingStatus status;
    private FlightResponseDTO flight;
    private List<PassengerDTO> passengers;
    private PaymentResponseDTO payment; 
}
