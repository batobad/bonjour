package com.example.bonjour;

import java.time.Clock;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BonjourController {

    private static final DateTimeFormatter FORMAT_HEURE = DateTimeFormatter.ofPattern("HH:mm");

    private final Clock horloge;

    public BonjourController(Clock horloge) {
        this.horloge = horloge;
    }

    @GetMapping("/")
    public String bonjour(@RequestParam(name = "prenom", required = false) String prenom, Model model) {
        model.addAttribute("message", "Bonjour");
        if (prenom != null && !prenom.isBlank()) {
            model.addAttribute("prenom", prenom.strip());
        }
        model.addAttribute("heure", LocalTime.now(horloge).format(FORMAT_HEURE));
        return "bonjour";
    }
}
