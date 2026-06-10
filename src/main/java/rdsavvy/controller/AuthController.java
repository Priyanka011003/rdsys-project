package rdsavvy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpSession;

import rdsavvy.entity.User;
import rdsavvy.repository.UserRepository;

@Controller
public class AuthController {

    @Autowired
    private UserRepository repo;

    // =========================
    // CREATE DEFAULT ADMIN
    // =========================

    @PostConstruct
    public void createAdmin() {

        User admin =
                repo.findByUsername("admin").orElse(null);

        // CREATE ADMIN IF NOT EXISTS
        if (admin == null) {

            User newAdmin = new User();

            newAdmin.setUsername("admin");
            newAdmin.setPassword("admin123");
            newAdmin.setRole("ADMIN");

            repo.save(newAdmin);

        } else {

            // FORCE ADMIN ROLE
            admin.setRole("ADMIN");

            repo.save(admin);
        }
    }

    // =========================
    // ROLE SELECT PAGE
    // =========================

    @GetMapping("/")
    public String home() {

        return "login/role-select";
    }

    // =========================
    // ADMIN LOGIN PAGE
    // =========================

    @GetMapping("/login/admin")
    public String adminLoginPage() {

        return "login/admin-login";
    }

    // =========================
    // CUSTOMER LOGIN PAGE
    // =========================

    @GetMapping("/login/customer")
    public String customerLoginPage() {

        return "login/user-login";
    }

    // =========================
    // ADMIN LOGIN PROCESS
    // =========================

    @PostMapping("/admin-login")
    public String adminLogin(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model
    ) {

        User user =
                repo.findByUsername(username.trim()).orElse(null);

        // USER NOT FOUND
        if (user == null) {

            model.addAttribute("error",
                    "Invalid Username");

            return "login/admin-login";
        }

        // PASSWORD + ROLE CHECK
        if (user.getPassword().trim().equals(password.trim())
                && user.getRole().trim().equalsIgnoreCase("ADMIN")) {

            session.setAttribute("loggedUser", user);

            return "redirect:/admin/dashboard";
        }

        model.addAttribute("error",
                "Invalid Username or Password");

        return "login/admin-login";
    }

    // =========================
    // USER LOGIN PROCESS
    // =========================

    @PostMapping("/user-login")
    public String userLogin(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model
    ) {

        User user =
                repo.findByUsername(username.trim()).orElse(null);

        if (user != null
                && user.getPassword().trim().equals(password.trim())
                && user.getRole().trim().equalsIgnoreCase("USER")) {

            session.setAttribute("loggedUser", user);

            return "redirect:/user/dashboard";
        }

        model.addAttribute("error",
                "Invalid Username or Password");

        return "login/user-login";
    }

    // =========================
    // REGISTER USER
    // =========================

    @PostMapping("/register")
    public String register(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String email,
            Model model
    ) {

        if (repo.findByUsername(username).isPresent()) {

            model.addAttribute("error",
                    "Username Already Exists");

            return "login/user-login";
        }

        User user = new User();

        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);

        // Generate Account Number
        String accountNumber =
                "RD" + System.currentTimeMillis();

        user.setAccountNumber(accountNumber);

        user.setRole("USER");

        repo.save(user);

        model.addAttribute("success",
                "Account Created Successfully");

        return "login/user-login";
    }

    // =========================
    // FORGOT PASSWORD PAGE
    // =========================

    @GetMapping("/forgot-password")
    public String forgotPasswordPage() {

        return "login/forgot-password";
    }

    // =========================
    // RESET PASSWORD
    // =========================

    @PostMapping("/reset-password")
    public String resetPassword(
            @RequestParam String username,
            @RequestParam String newPassword,
            Model model
    ) {

        User user =
                repo.findByUsername(username.trim()).orElse(null);

        // USER NOT FOUND
        if (user == null) {

            model.addAttribute("error",
                    "Username Not Found");

            return "login/forgot-password";
        }

        // UPDATE PASSWORD
        user.setPassword(newPassword.trim());

        repo.save(user);

        model.addAttribute("success",
                "Password Updated Successfully");

        return "login/forgot-password";
    }

    // =========================
    // LOGOUT
    // =========================

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }
}