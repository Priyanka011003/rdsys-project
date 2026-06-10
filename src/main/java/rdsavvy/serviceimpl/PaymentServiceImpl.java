package rdsavvy.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rdsavvy.entity.Payment;
import rdsavvy.entity.User;
import rdsavvy.repository.PaymentRepository;
import rdsavvy.service.PaymentService;

@Service
public class PaymentServiceImpl
        implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public void savePayment(Payment payment) {
        paymentRepository.save(payment);
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @Override
    public List<Payment> getRecentPaymentsByUser(User user) {
        return paymentRepository.findByUser(user);
    }
}