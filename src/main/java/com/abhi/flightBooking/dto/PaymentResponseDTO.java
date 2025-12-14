package com.abhi.flightBooking.dto;
import com.abhi.flightBooking.entity.PaymentMode;
import com.abhi.flightBooking.entity.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponseDTO {

    private Integer id;
    private LocalDateTime paymentDate;
    private Double amount;
    private PaymentMode modeOfTransaction;
    private PaymentStatus status;
    private Integer bookingId;
}
