package com.abhi.flightBooking.controller;
import com.abhi.flightBooking.dto.PaymentResponseDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
import com.abhi.flightBooking.entity.PaymentMode;
import com.abhi.flightBooking.entity.PaymentStatus;
import com.abhi.flightBooking.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/payments")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;
    //get->http://localhost:8080/payments
    @GetMapping
    public ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getAllPayments() {
        return paymentService.getAllPayments();
    }
    //get->http://localhost:8080/payments/2
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<PaymentResponseDTO>> getPaymentById(@PathVariable Integer id) {
        return paymentService.getPaymentById(id);
    }
    //get->http://localhost:8080/payments/status?value=SUCCESS
    @GetMapping("/status")
    public ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getPaymentsByStatus(@RequestParam PaymentStatus value) {
        return paymentService.getPaymentsByStatus(value);
    }
    //get->http://localhost:8080/payments/mode?value=UPI
    @GetMapping("/mode")
    public ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getPaymentsByMode(@RequestParam PaymentMode value) {
        return paymentService.getPaymentsByMode(value);
    }
    //get->http://localhost:8080/payments/booking?bookingId=2
    @GetMapping("/booking")
    public ResponseEntity<ResponseStructure<PaymentResponseDTO>> getPaymentByBooking(@RequestParam Integer bookingId) {
        return paymentService.getPaymentByBooking(bookingId);
    }
    //get->http://localhost:8080/payments/greater?amount=10000
    @GetMapping("/greater")
    public ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getPaymentsGreaterThan(
            @RequestParam Double amount) {
        return paymentService.getPaymentsGreaterThan(amount);
    }
    //put->http://localhost:8080/payments/5/status?status=FAILED
    @PutMapping("/{id}/status")
    public ResponseEntity<ResponseStructure<PaymentResponseDTO>> updatePaymentStatus(
            @PathVariable Integer id,
            @RequestParam PaymentStatus status) {
        return paymentService.updatePaymentStatus(id, status);
    }
}
