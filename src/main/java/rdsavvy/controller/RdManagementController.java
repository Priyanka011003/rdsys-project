package rdsavvy.controller;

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
@RequestMapping("/admin")
public class RdManagementController {

    @Autowired
    private AccountService accountService;

    // =========================
    // RD MANAGEMENT PAGE
    // =========================

    @GetMapping("/rd-management")
    public String rdManagement(
            @RequestParam(required = false)
            String keyword,
            HttpSession session,
            Model model) {

        User user =
                (User) session.getAttribute("loggedUser");

        // CHECK ADMIN LOGIN
        if (user == null
                || !"ADMIN".equalsIgnoreCase(user.getRole())) {

            return "redirect:/login/admin";
        }

        List<Account> accounts;

        if (keyword != null &&
                !keyword.isEmpty()) {

            accounts =
                    accountService
                            .searchByCustomerName(
                                    keyword);

        } else {

            accounts =
                    accountService
                            .getAllAccounts();
        }

        model.addAttribute(
                "accounts",
                accounts);

        model.addAttribute(
                "keyword",
                keyword);

        return "account/rd-management";
    }

    // =========================
    // DELETE ACCOUNT
    // =========================

    @GetMapping("/accounts/delete/{id}")
    public String deleteAccount(
            @PathVariable Long id,
            HttpSession session) {

        User user =
                (User) session.getAttribute("loggedUser");

        // CHECK ADMIN LOGIN
        if (user == null
                || !"ADMIN".equalsIgnoreCase(user.getRole())) {

            return "redirect:/login/admin";
        }

        accountService.deleteAccount(id);

        return "redirect:/admin/rd-management";
    }

    // =========================
    // EDIT PAGE
    // =========================

    @GetMapping("/accounts/edit/{id}")
    public String editAccount(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        User user =
                (User) session.getAttribute("loggedUser");

        // CHECK ADMIN LOGIN
        if (user == null
                || !"ADMIN".equalsIgnoreCase(user.getRole())) {

            return "redirect:/login/admin";
        }

        model.addAttribute(
                "account",
                accountService
                        .getAccountById(id));

        return "account/edit-account";
    }

    

}