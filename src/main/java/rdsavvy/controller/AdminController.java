package rdsavvy.controller;

import java.util.List;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.RequestParam;
import rdsavvy.entity.Account;
import rdsavvy.entity.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;


import rdsavvy.repository.AccountRepository;
import rdsavvy.repository.PaymentRepository;
import rdsavvy.service.AccountService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private AccountService accountService;

    // =========================
    // ADMIN DASHBOARD
    // =========================

    @GetMapping("/dashboard")
    public String dashboard(
            HttpSession session,
            Model model
    ) {

        User user =
                (User) session.getAttribute("loggedUser");

        // CHECK ADMIN LOGIN
        if (user == null
                || !"ADMIN".equalsIgnoreCase(user.getRole())) {

            return "redirect:/login/admin";
        }

        loadDashboardData(model);

        model.addAttribute("user", user);

        return "admin/dashboard";
    }

    // =========================
    // DASHBOARD DATA
    // =========================

    private void loadDashboardData(Model model) {

        // TOTAL ACCOUNTS
        model.addAttribute(
                "totalAccounts",
                accountRepository.count());

        // TOTAL CUSTOMERS
        model.addAttribute(
                "totalCustomers",
                accountRepository.count());

        // TOTAL DEPOSIT
        model.addAttribute(
                "totalDeposit",
                accountService.getTotalMonthlyDeposit());

        // RECENT PAYMENTS
        model.addAttribute(
                "recentPayments",
                paymentRepository.findAll());

        // OVERDUE ACCOUNTS
        List<Account> overdueAccounts =
                accountService.getOverdueAccounts();

        model.addAttribute(
                "overdueAccounts",
                overdueAccounts);

        model.addAttribute(
                "overdueCount",
                overdueAccounts.size());
    }
 // =========================
    // ADD ACCOUNT PAGE
    // =========================

    @GetMapping("/add-account")
    public String addAccountPage(
            HttpSession session,
            Model model) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        if (loggedUser == null
                || !"ADMIN".equalsIgnoreCase(loggedUser.getRole())) {

            return "redirect:/login/admin";
        }

        model.addAttribute(
                "account",
                new Account());

        return "account/add-account";
    }
    
    @GetMapping("/account-details/{id}")
    public String accountDetails(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        if (loggedUser == null
                || !"ADMIN".equalsIgnoreCase(loggedUser.getRole())) {

            return "redirect:/login/admin";
        }

        Account account =
                accountService.getAccountById(id);

        if (account == null) {
            return "redirect:/admin/view-accounts";
        }

        model.addAttribute("account", account);

        return "account/account-details";
    }
    @GetMapping("/mature-accounts")
    public String matureAccounts(
            HttpSession session,
            Model model) {

        User user =
                (User) session.getAttribute("loggedUser");

        // CHECK ADMIN LOGIN
        if (user == null
                || !"ADMIN".equalsIgnoreCase(user.getRole())) {

            return "redirect:/login/admin";
        }

        List<Account> matureAccounts =
                accountService.getAllAccounts()
                .stream()
                .filter(acc ->
                        acc.getDuration() != null
                        && acc.getDuration() >= 12)
                .toList();

        model.addAttribute(
                "accounts",
                matureAccounts);

        return "account/mature-accounts";
    }
    @GetMapping("/view-accounts")
    public String viewAccounts(
            @RequestParam(required = false)
            String keyword,
            HttpSession session,
            Model model) {

        User user =
                (User) session.getAttribute("loggedUser");

        // ADMIN LOGIN CHECK
        if (user == null
                || !"ADMIN".equalsIgnoreCase(user.getRole())) {

            return "redirect:/login/admin";
        }

        List<Account> accounts;

        if (keyword != null &&
            !keyword.trim().isEmpty()) {

            accounts =
                    accountService
                    .searchByCustomerName(keyword);

        } else {

            accounts =
                    accountService
                    .getAllAccounts();
        }

        model.addAttribute(
                "accounts",
                accounts);

        return "admin/view-accounts-admin";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login/admin";
    }
    
}