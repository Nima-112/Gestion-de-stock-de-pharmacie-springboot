package ma.ensaf.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error,
                       @RequestParam(value = "logout", required = false) String logout,
                       Model model) {
        if (error != null) {
            model.addAttribute("error", "Nom d'utilisateur ou mot de passe incorrect !");
        }
        if (logout != null) {
            model.addAttribute("message", "Déconnexion réussie !");
        }
        return "login";  // Renvoie vers templates/login.html
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";  // Renvoie vers templates/access-denied.html
    }
}