
package rdsavvy.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import rdsavvy.repository.UserRepository;
import rdsavvy.repository.AccountRepository;
import rdsavvy.repository.PaymentRepository;
import jakarta.servlet.http.HttpSession;

import rdsavvy.entity.Account;
import rdsavvy.entity.User;
import rdsavvy.service.AccountService;
import rdsavvy.service.PaymentService;
@Controller
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private AccountRepository accountRepository;

	@Autowired
	private PaymentRepository paymentRepository;
    @Autowired
    private AccountService accountService;
    @Autowired
    private PaymentService paymentService;
    // =========================
    // USER DASHBOARD
    // =========================

    @GetMapping("/dashboard")
    public String dashboard(
            HttpSession session,
            Model model) {

        User user =
                (User) session.getAttribute("loggedUser");

        if (user == null
                || !"USER".equalsIgnoreCase(user.getRole())) {

            return "redirect:/login/customer";
        }

        model.addAttribute("user", user);

        List<Account> accounts =
                accountService.getAccountsByUser(user);

        // Total Accounts
        model.addAttribute(
                "accountCount",
                accounts.size());

        // Total Paid
        double totalPaid = accounts.stream()
                .mapToDouble(a ->
                        a.getMonthlyDeposit()
                        * (a.getPaidInstallments() == null
                           ? 0
                           : a.getPaidInstallments()))
                .sum();
        model.addAttribute(
                "totalPaid",
                totalPaid);

        // Pending Installments
        long pendingCount = accounts.stream()
                .mapToLong(a ->
                        a.getRemainingInstallments() == null
                        ? 0
                        : Math.max(0,
                                a.getRemainingInstallments()))
                .sum();
        model.addAttribute(
                "pendingCount",
                pendingCount);
        model.addAttribute(
                "recentPayments",
                paymentService.getRecentPaymentsByUser(user));
        return "user/dashboard";
    }
    // =========================
    // USER PROFILE
    // =========================

    @GetMapping("/profile")
    public String profile(
            HttpSession session,
            Model model
    ) {

        User user =
                (User) session.getAttribute("loggedUser");

        // LOGIN + ROLE CHECK
        if (user == null
                || !"USER".equalsIgnoreCase(user.getRole())) {

            return "redirect:/login/customer";
        }

        model.addAttribute(
                "user",
                user);

        return "user/profile";
    }

    // =========================
    // ADD ACCOUNT PAGE
    // =========================

    @GetMapping("/add-account")
    public String addAccountPage(
            HttpSession session,
            Model model
    ) {

        // GET LOGGED USER
        User loggedUser =
                (User) session.getAttribute("loggedUser");

        // LOGIN + ROLE CHECK
        if (loggedUser == null
                || !"USER".equalsIgnoreCase(loggedUser.getRole())) {

            return "redirect:/login/customer";
        }

        // EMPTY ACCOUNT OBJECT
        model.addAttribute(
                "account",
                new Account());

        // OPEN PAGE
        return "account/add-account";
    }

    // =========================
    // ACCOUNT DETAILS
    // =========================

    @GetMapping("/account-details/{id}")
    public String accountDetails(
            @PathVariable Long id,
            HttpSession session,
            Model model
    ) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        // LOGIN + ROLE CHECK
        if (loggedUser == null
                || !"USER".equalsIgnoreCase(loggedUser.getRole())) {

            return "redirect:/login/customer";
        }

        Account account =
                accountService.getAccountById(id);

        // SECURITY CHECK
        if (account == null
                || account.getUser() == null
                || !account.getUser()
                .getId()
                .equals(loggedUser.getId())) {

            return "redirect:/user/dashboard";
        }

        model.addAttribute(
                "account",
                account);

        return "account/account-details";
    }
    @GetMapping("/my-accounts")
    public String myAccounts(
            HttpSession session,
            Model model) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        if (loggedUser == null
                || !"USER".equalsIgnoreCase(loggedUser.getRole())) {

            return "redirect:/login/customer";
        }

        model.addAttribute(
                "accounts",
                accountService.getAccountsByUser(loggedUser));

        return "account/view-accounts-user";
    }
  
    @GetMapping("/installment/{id}")
    public String installmentPage(
            @PathVariable Long id,
            Model model) {

        Account account =
                accountService.getAccountById(id);

        model.addAttribute("account", account);

        return "payment/installment";
    }
    @GetMapping("/delete-profile")
    public String deleteProfile(
            HttpSession session) {

        User loggedUser =
                (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login/customer";
        }

        paymentRepository.deleteByUser(loggedUser);

        accountRepository.deleteByUser(loggedUser);

        userRepository.deleteById(
                loggedUser.getId());

        session.invalidate();

        return "redirect:/login/customer";
    }
}
