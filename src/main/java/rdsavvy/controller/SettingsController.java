package rdsavvy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SettingsController {

    @GetMapping("/settings")
    public String settingsPage() {
        return "settings/index";
    }

    @PostMapping("/settings/save")
    public String saveSettings(
            @RequestParam String newPassword
    ) {

        System.out.println("New Password: " + newPassword);

        return "redirect:/settings";
    }

    
}