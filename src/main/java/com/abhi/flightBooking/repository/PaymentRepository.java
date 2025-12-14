package com.abhi.flightBooking.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhi.flightBooking.entity.Payment;
import com.abhi.flightBooking.entity.PaymentMode;
import com.abhi.flightBooking.entity.PaymentStatus;

public interface PaymentRepository  extends JpaRepository<Payment, Integer> {

	List<Payment> findByStatus(PaymentStatus status);

	List<Payment> findByModeOfTransaction(PaymentMode mode);

	Payment findByBooking_Id(Integer bookingId);


	List<Payment> findByAmountGreaterThan(Double amount);

}
