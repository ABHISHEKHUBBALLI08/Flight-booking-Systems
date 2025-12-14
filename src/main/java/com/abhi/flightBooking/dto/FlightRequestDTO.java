package com.abhi.flightBooking.dto;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FlightRequestDTO{
	
    @NotBlank
    private String airline;
    @NotBlank
    private String source;
    @NotBlank
    private String destination;
    @NotNull
    private LocalDateTime departureDateTime;
    @NotNull
    private LocalDateTime arrivalDateTime;
    @NotNull
    private Integer totalSeats;
    @NotNull
    private Double price;
}
