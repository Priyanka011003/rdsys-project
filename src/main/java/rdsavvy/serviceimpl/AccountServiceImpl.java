package rdsavvy.serviceimpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rdsavvy.entity.Account;
import rdsavvy.entity.User;
import rdsavvy.repository.AccountRepository;
import rdsavvy.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository repository;

    // =========================
    // SAVE ACCOUNT
    // =========================

    @Override
    public Account saveAccount(Account account) {

        // AUTO ACCOUNT NUMBER

        if(account.getAccountNumber() == null
                || account.getAccountNumber().isEmpty()) {

            String accountNumber =
                    "RD" +
                    (1000000000000L +
                    Math.abs(
                    new Random().nextLong()
                    % 9000000000000L));

            account.setAccountNumber(accountNumber);
        }

        return repository.save(account);
    }

    // =========================
    // GET ALL ACCOUNTS
    // =========================

    @Override
    public List<Account> getAllAccounts() {

        return repository.findAll();
    }

    // =========================
    // GET ACCOUNT BY ID
    // =========================

    @Override
    public Account getAccountById(Long id) {

        return repository
                .findById(id)
                .orElse(null);
    }

    // =========================
    // DELETE ACCOUNT
    // =========================

    @Override
    public void deleteAccount(Long id) {

        repository.deleteById(id);
    }

    // =========================
    // SEARCH ACCOUNT
    // =========================

    @Override
    public List<Account> searchByCustomerName(
            String keyword) {

        return repository
                .findByCustomerNameContainingIgnoreCase(
                        keyword);
    }

    // =========================
    // FIND ACCOUNT NUMBER
    // =========================

    @Override
    public Account findByAccountNumber(
            String accountNumber) {

        return repository
                .findByAccountNumber(accountNumber)
                .orElse(null);
    }

    // =========================
    // OVERDUE ACCOUNTS
    // =========================

    @Override
    public List<Account> getOverdueAccounts() {

        List<Account> allAccounts =
                repository.findAll();

        return allAccounts.stream()
                .filter(account ->

                        account.getNextDueDate() != null

                        &&

                        account.getNextDueDate()
                        .isBefore(LocalDate.now()))

                .collect(Collectors.toList());
    }

    // =========================
    // USER WISE ACCOUNTS
    // =========================

    @Override
    public List<Account> getAccountsByUser(User user) {

        return repository.findByUser(user);
    }

    // =========================
    // SEARCH USER ACCOUNTS
    // =========================

    @Override
    public List<Account> searchByCustomerNameAndUser(
            String keyword,
            User user) {

        return repository
                .findByCustomerNameContainingIgnoreCaseAndUser(
                        keyword,
                        user);
    }

    // =========================
    // TOTAL MONTHLY DEPOSIT
    // =========================

    @Override
    public Double getTotalMonthlyDeposit() {

        List<Account> accounts =
                repository.findAll();

        double total = 0;

        for(Account account : accounts) {

            if(account.getMonthlyDeposit() != null) {

                total += account.getMonthlyDeposit();
            }
        }

        return total;
    }
}