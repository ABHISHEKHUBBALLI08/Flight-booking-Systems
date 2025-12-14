package com.abhi.flightBooking.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.abhi.flightBooking.dto.PaymentResponseDTO;
import com.abhi.flightBooking.dto.ResponseStructure;
import com.abhi.flightBooking.entity.Payment;
import com.abhi.flightBooking.entity.PaymentMode;
import com.abhi.flightBooking.entity.PaymentStatus;
import com.abhi.flightBooking.exception.IdNotFoundException;
import com.abhi.flightBooking.exception.NoPassengerFoundException;
import com.abhi.flightBooking.exception.NoPaymentFoundException;
import com.abhi.flightBooking.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
@Service
public class PaymentServiceImpl implements PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;
    //get all payments
    @Override
    public ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getAllPayments() {
        List<Payment> payments = paymentRepository.findAll();
        if(payments==null) {
        	throw new NoPaymentFoundException("NO PAYMENT found exception");
        }
        List<PaymentResponseDTO> dtos = new ArrayList<>();
        for (Payment p : payments) {
            dtos.add(convertToDTO(p));
        }
        ResponseStructure<List<PaymentResponseDTO>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("All payments fetched successfully");
        response.setData(dtos);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //get payment by id
    @Override
    public ResponseEntity<ResponseStructure<PaymentResponseDTO>> getPaymentById(Integer id) {
        Optional<Payment> opt = paymentRepository.findById(id);
        if (opt.isEmpty()) {
            throw new IdNotFoundException("Payment not found with id: " + id);
        }
        PaymentResponseDTO dto = convertToDTO(opt.get());
        ResponseStructure<PaymentResponseDTO> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Payment fetched successfully");
        response.setData(dto);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    // get payment by status
    @Override
    public ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getPaymentsByStatus(PaymentStatus status) {
        List<Payment> payments = paymentRepository.findByStatus(status);
        if(payments==null) {
        	throw new NoPaymentFoundException("NO PAYMENT found exception");
        }
        List<PaymentResponseDTO> dtos = new ArrayList<>();
        for (Payment p : payments) {
            dtos.add(convertToDTO(p));
        }
        ResponseStructure<List<PaymentResponseDTO>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Payments fetched for status: " + status);
        response.setData(dtos);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //get payment based on mode of transaction
    @Override
    public ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getPaymentsByMode(PaymentMode mode) {
        List<Payment> payments = paymentRepository.findByModeOfTransaction(mode);
        if(payments==null) {
        	throw new NoPaymentFoundException("NO PAYMENT found exception");
        }
        List<PaymentResponseDTO> dtos = new ArrayList<>();
        for (Payment p : payments) {
            dtos.add(convertToDTO(p));
        }
        ResponseStructure<List<PaymentResponseDTO>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Payments fetched for mode: " + mode);
        response.setData(dtos);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    // get payment by booking
    @Override
    public ResponseEntity<ResponseStructure<PaymentResponseDTO>> getPaymentByBooking(Integer bookingId) {
        Payment payment = paymentRepository.findByBooking_Id(bookingId);
        if (payment == null) {
            throw new NoPaymentFoundException("Payment not found for booking: " + bookingId);
        }
        PaymentResponseDTO dto = convertToDTO(payment);
        ResponseStructure<PaymentResponseDTO> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Payment fetched for booking");
        response.setData(dto);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // get payment greater than a particular amount
    @Override
    public ResponseEntity<ResponseStructure<List<PaymentResponseDTO>>> getPaymentsGreaterThan(Double amount) {

        List<Payment> payments = paymentRepository.findByAmountGreaterThan(amount);
        if(payments==null) {
        	throw new NoPaymentFoundException("NO PAYMENT found exception");
        }
        List<PaymentResponseDTO> dtos = new ArrayList<>();

        for (Payment p : payments) {
            dtos.add(convertToDTO(p));
        }
        ResponseStructure<List<PaymentResponseDTO>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Payments greater than: " + amount);
        response.setData(dtos);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // update payment status
    @Override
    public ResponseEntity<ResponseStructure<PaymentResponseDTO>> updatePaymentStatus(Integer id, PaymentStatus status) {
        Optional<Payment> opt = paymentRepository.findById(id);
        if (opt.isEmpty()) {
            throw new IdNotFoundException("Payment not found with id: " + id);
        }
        Payment payment = opt.get();
        payment.setStatus(status);

        Payment updated = paymentRepository.save(payment);
        PaymentResponseDTO dto = convertToDTO(updated);

        ResponseStructure<PaymentResponseDTO> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Payment status updated");
        response.setData(dto);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // ------------------------- HELPER CONVERSION -------------------------
    private PaymentResponseDTO convertToDTO(Payment p) {
        PaymentResponseDTO dto = new PaymentResponseDTO();
        dto.setId(p.getId());
        dto.setAmount(p.getAmount());
        dto.setModeOfTransaction(p.getModeOfTransaction());
        dto.setStatus(p.getStatus());
        dto.setPaymentDate(p.getPaymentDate());
        return dto;
    }
}
