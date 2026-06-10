package rdsavvy.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import rdsavvy.entity.Account;
import rdsavvy.entity.User;
import rdsavvy.service.AccountService;

@Controller
public class AccountController {
	@Autowired
	private AccountService service;
	@PostMapping("/save-account")
	public String saveAccount(
	        @ModelAttribute Account account,
	        HttpSession session) {

	    User user = (User) session.getAttribute("loggedUser");

	    if (user == null) {
	        return "redirect:/login";
	    }

	    // Check duration first
	    if (account.getDuration() == null) {
	        System.out.println("Duration is NULL");
	        return "redirect:/user/add-account";
	    }

	    account.setUser(user);

	    account.setPaidInstallments(0);

	    account.setRemainingInstallments(
	            account.getDuration());

	    account.setStatus("ACTIVE");

	    // Maturity Amount
	    if (account.getMonthlyDeposit() != null) {

	        Double maturityAmount =
	                account.getMonthlyDeposit()
	                * account.getDuration();

	        account.setMaturityAmount(maturityAmount);
	    }

	    account.setMaturityDate(
	            LocalDate.now()
	                    .plusMonths(account.getDuration()));

	    account.setNextDueDate(
	            LocalDate.now().plusMonths(1));

	    account.setPaymentStatus("PENDING");
	    System.out.println("Duration = " + account.getDuration());
	    service.saveAccount(account);

	    if ("ADMIN".equalsIgnoreCase(user.getRole())) {
	        return "redirect:/admin/dashboard";
	    }

	    return "redirect:/user/dashboard";
	}
    // UPDATE ACCOUNT
    // =========================

    @PostMapping("/update-account")
    public String updateAccount(
            @ModelAttribute Account account,
            HttpSession session) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login/admin";
        }

        Account existingAccount =
                service.getAccountById(account.getId());

        if (existingAccount == null) {
            return "redirect:/admin/view-accounts";
        }

        account.setUser(existingAccount.getUser());

        account.setAccountNumber(
                existingAccount.getAccountNumber());

        account.setNextDueDate(
                existingAccount.getNextDueDate());

        account.setPaymentStatus(
                existingAccount.getPaymentStatus());

        service.saveAccount(account);

        return "redirect:/admin/view-accounts?updated";
    }
    // =========================
    // SEARCH ACCOUNT
    // =========================

    @GetMapping("/search-account")
    public String searchAccount(
            @RequestParam String keyword,
            HttpSession session,
            Model model) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        // LOGIN CHECK
        if (loggedUser == null) {
            return "redirect:/login";
        }

        List<Account> accounts =
                service.searchByCustomerNameAndUser(
                        keyword,
                        loggedUser);

        model.addAttribute(
                "accounts",
                accounts);

        return "account/view-accounts";
    }

    // =========================
    // EDIT ACCOUNT PAGE
    // =========================

    @GetMapping("/edit-account/{id}")
    public String editAccountPage(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        // LOGIN CHECK
        if (loggedUser == null) {
            return "redirect:/login/admin";
        }

        Account account =
                service.getAccountById(id);

        // SECURITY CHECK
        if (account == null) {
            return "redirect:/admin/view-accounts";
        }

        model.addAttribute(
                "account",
                account);

        return "account/edit-account";
    }

    // =========================
    // DELETE ACCOUNT
    // =========================

    @GetMapping("/delete-account/{id}")
    public String deleteAccount(
            @PathVariable Long id,
            HttpSession session) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login/admin";
        }

        Account account =
                service.getAccountById(id);

        if (account != null) {
            service.deleteAccount(id);
        }

        return "redirect:/admin/view-accounts?deleted";
    }
   

    // =========================
    // OVERDUE ACCOUNTS
    // =========================

    @GetMapping("/overdue")
    @ResponseBody
    public List<Account> overdueAccounts(
            HttpSession session) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        // LOGIN CHECK
        if (loggedUser == null) {
            return List.of();
        }

        return service.getAccountsByUser(loggedUser)
                .stream()
                .filter(account ->
                        account.getNextDueDate() != null
                                && account.getNextDueDate()
                                .isBefore(LocalDate.now()))
                .toList();
    }
}