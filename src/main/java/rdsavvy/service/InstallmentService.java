package rdsavvy.service;

import java.util.List;

import rdsavvy.entity.Installment;

public interface InstallmentService {

    void saveInstallment(Installment installment);

    List<Installment> getByAccountNumber(
            String accountNumber);
}