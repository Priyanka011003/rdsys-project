package rdsavvy.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rdsavvy.entity.Account;
import rdsavvy.entity.User;
import org.springframework.transaction.annotation.Transactional;
@Repository
public interface AccountRepository
        extends JpaRepository<Account, Long> {

    // SEARCH CUSTOMER NAME

    List<Account> findByCustomerNameContainingIgnoreCase(
            String keyword);

    // FIND ACCOUNT NUMBER

    Optional<Account> findByAccountNumber(
            String accountNumber);

    // USER WISE ACCOUNTS

    List<Account> findByUser(User user);

    // SEARCH USER ACCOUNTS

    List<Account>
    findByCustomerNameContainingIgnoreCaseAndUser(
            String keyword,
            User user);
    @Transactional
    void deleteByUser(User user);
}