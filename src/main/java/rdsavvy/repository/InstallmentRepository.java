package rdsavvy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import rdsavvy.entity.Installment;

public interface InstallmentRepository
        extends JpaRepository<Installment, Long> {

    List<Installment> findByAccountNumber(
            String accountNumber);
}