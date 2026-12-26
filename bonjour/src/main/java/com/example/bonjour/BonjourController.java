package com.example.bonjour;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BonjourController {

    @GetMapping("/")
    public String bonjour(@RequestParam(name = "prenom", required = false) String prenom, Model model) {
        model.addAttribute("message", "Bonjour");
        if (prenom != null && !prenom.isBlank()) {
            model.addAttribute("prenom", prenom.strip());
        }
        return "bonjour";
    }
}
