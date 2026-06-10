package rdsavvy.repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import rdsavvy.entity.Payment;
import rdsavvy.entity.User;

public interface PaymentRepository
extends JpaRepository<Payment, Long> {

List<Payment> findByUser(User user);

@Transactional
void deleteByUser(User user);
}