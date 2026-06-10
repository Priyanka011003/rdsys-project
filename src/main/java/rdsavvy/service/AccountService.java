package rdsavvy.service;

import java.util.List;

import rdsavvy.entity.Account;
import rdsavvy.entity.User;

public interface AccountService {
	
    // =========================
    // SAVE ACCOUNT
    // =========================

    Account saveAccount(Account account);

    // =========================
    // GET ALL ACCOUNTS
    // =========================

    List<Account> getAllAccounts();

    // =========================
    // GET ACCOUNT BY ID
    // =========================

    Account getAccountById(Long id);

    // =========================
    // DELETE ACCOUNT
    // =========================

    void deleteAccount(Long id);

    // =========================
    // SEARCH ACCOUNT
    // =========================

    List<Account> searchByCustomerName(String keyword);

    // =========================
    // FIND ACCOUNT NUMBER
    // =========================

    Account findByAccountNumber(String accountNumber);

    // =========================
    // OVERDUE ACCOUNTS
    // =========================

    List<Account> getOverdueAccounts();

    // =========================
    // USER WISE ACCOUNTS
    // =========================

    List<Account> getAccountsByUser(User user);

    // =========================
    // SEARCH USER ACCOUNTS
    // =========================

    List<Account> searchByCustomerNameAndUser(
            String keyword,
            User user
    );

    // =========================
    // TOTAL MONTHLY DEPOSIT
    // =========================

    Double getTotalMonthlyDeposit();
}