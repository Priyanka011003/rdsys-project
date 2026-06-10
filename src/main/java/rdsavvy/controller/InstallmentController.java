package rdsavvy.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import rdsavvy.entity.Account;
import rdsavvy.entity.Installment;
import rdsavvy.service.AccountService;
import rdsavvy.service.InstallmentService;

@Controller
public class InstallmentController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private InstallmentService installmentService;

    // INSTALLMENT PAGE
    @GetMapping("/installment/{id}")
    public String installmentPage(
            @PathVariable Long id,
            Model model) {

        Account account =
                accountService.getAccountById(id);

        if (account == null) {
            return "redirect:/admin/view-accounts";
        }

        List<Installment> installments =
                installmentService.getByAccountNumber(
                        account.getAccountNumber());

        System.out.println("=================================");
        System.out.println("Account No = "
                + account.getAccountNumber());
        System.out.println("Total Installments = "
                + installments.size());
        System.out.println("Installments = "
                + installments);
        System.out.println("=================================");

        model.addAttribute(
                "account",
                account);

        model.addAttribute(
                "installments",
                installments);

        return "payment/installment-history";
    }
    // PAY INSTALLMENT

    @PostMapping("/pay-installment/{id}")
    public String payInstallment(
            @PathVariable Long id){

        Account account =
                accountService.getAccountById(id);

        Installment installment =
                new Installment();

        installment.setAccountNumber(
                account.getAccountNumber());

        installment.setCustomerName(
                account.getCustomerName());

        installment.setAmount(
                account.getMonthlyDeposit());

        installment.setPaymentMonth(
                LocalDate.now().getMonth().toString());

        installment.setStatus("PAID");

        installment.setPaymentDate(
                LocalDate.now());

        installmentService.saveInstallment(
                installment);

        return "redirect:/installment/" + id;
    }
}