package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Payment;
import com.examly.springapp.repository.PaymentRepo;

@Service
public class PaymentServiceImpl implements PaymentService {
    
    private final PaymentRepo paymentRepo;
    public PaymentServiceImpl(PaymentRepo paymentRepo) {
        this.paymentRepo = paymentRepo;
    }

    @Override
    public Payment addPayment(Payment payment) {
        return paymentRepo.save(payment);
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepo.findAll();
    }

    @Override
    public Payment getPaymentById(int id) {
        return paymentRepo.findById(id).orElse(null);
    }

    @Override
    public Payment updatePayment(int id, Payment payment) {
        Payment existing = paymentRepo.findById(id).orElse(null);
        if(existing == null) {
            return null;
        }
        existing.setAmount(payment.getAmount());
        existing.setPaymentMethod(payment.getPaymentMethod());
        return paymentRepo.save(existing);
    }

    @Override
    public void deletePayment(int id) {
        paymentRepo.deleteById(id);
    }
}
