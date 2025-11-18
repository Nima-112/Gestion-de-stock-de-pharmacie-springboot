package ma.ensaf.controllers;

import ma.ensaf.entities.Produit;
import ma.ensaf.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {
    
    @Autowired
    private ProduitRepository produitRepository;
    
    // GET - Tout le monde peut lire
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PHARMACIEN', 'CAISSIER', 'CLIENT')")
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PHARMACIEN', 'CAISSIER', 'CLIENT')")
    public ResponseEntity<Produit> getProduitById(@PathVariable Long id) {
        Optional<Produit> produit = produitRepository.findById(id);
        return produit.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
    
    // POST - Seulement ADMIN et PHARMACIEN
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PHARMACIEN')")
    public ResponseEntity<Produit> createProduit(@RequestBody Produit produit) {
        try {
            Produit savedProduit = produitRepository.save(produit);
            return new ResponseEntity<>(savedProduit, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    // PUT - Seulement ADMIN et PHARMACIEN
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PHARMACIEN')")
    public ResponseEntity<Produit> updateProduit(@PathVariable Long id, @RequestBody Produit produitDetails) {
        Optional<Produit> produitData = produitRepository.findById(id);
        
        if (produitData.isPresent()) {
            Produit produit = produitData.get();
            produit.setNom(produitDetails.getNom());
            produit.setDescription(produitDetails.getDescription());
            produit.setPrix(produitDetails.getPrix());
            produit.setCodeBarre(produitDetails.getCodeBarre());
            produit.setDateExpiration(produitDetails.getDateExpiration());
            produit.setCategorie(produitDetails.getCategorie());
            produit.setFournisseur(produitDetails.getFournisseur());
            produit.setDetailProduit(produitDetails.getDetailProduit());
            produit.setTags(produitDetails.getTags());
            
            return new ResponseEntity<>(produitRepository.save(produit), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    // DELETE - Seulement ADMIN
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<HttpStatus> deleteProduit(@PathVariable Long id) {
        try {
            produitRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}