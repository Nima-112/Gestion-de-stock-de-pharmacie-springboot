package ma.ensaf.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ventes")
@PreAuthorize("hasAnyAuthority('ADMIN', 'CAISSIER')")
public class VenteController {

    @GetMapping
    public String ventes(Model model) {
        return "ventes/list";  // Renvoie vers templates/ventes/list.html
    }
}