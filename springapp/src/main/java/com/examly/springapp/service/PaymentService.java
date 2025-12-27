package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Payment;

public interface PaymentService {
    Payment addPayment(Payment payment);
    List<Payment> getAllPayments();
    Payment getPaymentById(int id);
    Payment updatePayment(int id, Payment payment);
    void deletePayment(int id);
}
