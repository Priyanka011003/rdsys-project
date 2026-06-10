package rdsavvy.controller;

import java.time.LocalDate;
import jakarta.servlet.http.HttpSession;
import rdsavvy.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import rdsavvy.entity.Account;
import rdsavvy.entity.Payment;
import rdsavvy.repository.PaymentRepository;
import rdsavvy.service.AccountService;

@Controller
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private AccountService accountService;

    // OPEN PAYMENT PAGE

    @GetMapping("/payment")
    public String paymentPage(Model model) {

        model.addAttribute("payment", new Payment());

        return "payment/payment";
    }

    // FETCH ACCOUNT DETAILS

    @GetMapping("/get-account/{accountNumber}")
    @ResponseBody
    public Account getAccount(
            @PathVariable String accountNumber) {

        return accountService
                .findByAccountNumber(accountNumber);
    }

    // SAVE PAYMENT

   
    @PostMapping("/save-payment")
    public String savePayment(
            @ModelAttribute Payment payment,
            HttpSession session) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        payment.setUser(loggedUser);

        payment.setPaymentDate(LocalDate.now());

        Account account =
                accountService.findByAccountNumber(
                        payment.getAccountNumber());

        if (account != null) {

            Integer paid =
                    account.getPaidInstallments() == null
                    ? 0
                    : account.getPaidInstallments();

            Integer remaining =
                    account.getRemainingInstallments() == null
                    ? 0
                    : account.getRemainingInstallments();

            // Account already completed
            if (remaining <= 0) {

                return "redirect:/payment?error=completed";
            }

            // Update installment count
            account.setPaidInstallments(
                    paid + 1);

            account.setRemainingInstallments(
                    remaining - 1);

            // Close account when last installment paid
            if (account.getRemainingInstallments() == 0) {

                account.setStatus("CLOSED");

                account.setPaymentStatus("COMPLETED");
            }

            accountService.saveAccount(account);
        }

        paymentRepository.save(payment);

        return "redirect:/payment-history?success";
    }
    // PAYMENT HISTORY

    @GetMapping("/payment-history")
    public String paymentHistory(
            HttpSession session,
            Model model) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login/customer";
        }

        model.addAttribute(
                "payments",
                paymentRepository.findByUser(loggedUser));

        return "payment/payment-history";
    }
}