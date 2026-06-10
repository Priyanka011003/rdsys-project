package rdsavvy.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rdsavvy.entity.Installment;
import rdsavvy.repository.InstallmentRepository;
import rdsavvy.service.InstallmentService;

@Service
public class InstallmentServiceImpl
        implements InstallmentService {

    @Autowired
    private InstallmentRepository repository;

    @Override
    public void saveInstallment(
            Installment installment) {

        repository.save(installment);
    }

    @Override
    public List<Installment> getByAccountNumber(
            String accountNumber) {

        return repository
                .findByAccountNumber(accountNumber);
    }
}