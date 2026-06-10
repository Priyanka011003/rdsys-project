package rdsavvy.service;

import java.util.List;

import rdsavvy.entity.Payment;
import rdsavvy.entity.User;

public interface PaymentService {

    void savePayment(Payment payment);

    List<Payment> getAllPayments();

    List<Payment> getRecentPaymentsByUser(User user);
}