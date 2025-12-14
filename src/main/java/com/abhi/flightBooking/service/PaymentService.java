package com.abhi.flightBooking.service;

import java.util.List;
import org.springframework.http.ResponseEntity;
import com.abhi.flightBooking.dto.PaymentResponseDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
import com.abhi.flightBooking.entity.PaymentMode;
import com.abhi.flightBooking.entity.PaymentStatus;
public interface PaymentService {
	ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getAllPayments();
	ResponseEntity<ResponseStructure<PaymentResponseDTO>> getPaymentById(Integer id);
	ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getPaymentsByStatus(PaymentStatus status);
	ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getPaymentsByMode(PaymentMode mode);
	ResponseEntity<ResponseStructure<PaymentResponseDTO>> getPaymentByBooking(Integer bookingId);
	ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getPaymentsGreaterThan(Double amount);
	ResponseEntity<ResponseStructure<PaymentResponseDTO>> updatePaymentStatus(Integer id, PaymentStatus status);
}
