package rdsavvy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import rdsavvy.repository.AccountRepository;

@Controller
public class DashboardController {

    @Autowired
    private AccountRepository accountRepository;

    // =========================
    // EMI CALENDAR
    // =========================

    @GetMapping("/calendar")
    public String calendarPage(Model model) {

        model.addAttribute(
                "accounts",
                accountRepository.findAll());

        return "payment/calendar";
    }
}