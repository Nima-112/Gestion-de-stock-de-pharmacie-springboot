package ma.ensaf.controllers;

import ma.ensaf.services.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ProduitViewController {

    @Autowired
    private ProduitService produitService;

    @GetMapping("/produits")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PHARMACIEN')")
    public String listProduits(Model model) {
        model.addAttribute("produits", produitService.getAllProduits());
        return "produits/list";  // Renvoie vers templates/produits/list.html
    }

    @GetMapping("/produits/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PHARMACIEN')")
    public String detailProduit(@PathVariable Long id, Model model) {
        produitService.getProduitById(id).ifPresent(produit ->
            model.addAttribute("produit", produit)
        );
        return "produits/detail";  // Renvoie vers templates/produits/detail.html
    }

    @GetMapping("/consultation")
    public String consultation(Model model) {
        model.addAttribute("produits", produitService.getAllProduits());
        return "consultation/list";  // Renvoie vers templates/consultation/list.html
    }
}