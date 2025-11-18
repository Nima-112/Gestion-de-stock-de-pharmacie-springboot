package ma.ensaf.services;

import ma.ensaf.entities.Produit;
import ma.ensaf.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProduitService {

    @Autowired
    private ProduitRepository produitRepository;

    // Récupérer tous les produits
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    // Récupérer un produit par ID
    public Optional<Produit> getProduitById(Long id) {
        return produitRepository.findById(id);
    }

    // Créer un nouveau produit
    public Produit createProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    // Mettre à jour un produit existant
    public Produit updateProduit(Long id, Produit produitDetails) {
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
            
            return produitRepository.save(produit);
        } else {
            throw new RuntimeException("Produit non trouvé avec l'ID : " + id);
        }
    }

    // Supprimer un produit
    public void deleteProduit(Long id) {
        produitRepository.deleteById(id);
    }


    // Compter le nombre total de produits
    public long countProduits() {
        return produitRepository.count();
    }
}