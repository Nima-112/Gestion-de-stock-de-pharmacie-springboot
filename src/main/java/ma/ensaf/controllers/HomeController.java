package ma.ensaf.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(Authentication authentication, Model model) {
        model.addAttribute("username", authentication.getName());
        model.addAttribute("roles", authentication.getAuthorities());
        
        // Redirection selon le rôle
        if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ADMIN"))) {
            return "redirect:/admin/dashboard";
        } else if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("PHARMACIEN"))) {
            return "redirect:/produits";
        } else if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("CAISSIER"))) {
            return "redirect:/ventes";
        } else {
            return "redirect:/consultation";
        }
    }
}