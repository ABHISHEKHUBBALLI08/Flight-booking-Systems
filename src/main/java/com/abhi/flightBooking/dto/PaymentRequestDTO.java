package com.abhi.flightBooking.dto;
import com.abhi.flightBooking.entity.PaymentMode;
import com.abhi.flightBooking.entity.PaymentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequestDTO {
    @NotNull
    private Integer bookingId;
    @NotNull
    private Double amount;
    @NotNull
    private PaymentMode modeOfTransaction;
    @NotNull
    private PaymentStatus status;
}
