package com.abhi.flightBooking.dto;

import com.abhi.flightBooking.entity.BookingStatus;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDTO {
    @NotNull
    private Integer flightId;
    @NotNull
    private BookingStatus status; 
    @NotNull
    private List<PassengerDTO> passengers;
	@NotNull
	private PaymentRequestDTO payment;
}
