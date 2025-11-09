package ma.ensaf.entities;

import java.util.List;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String libelle;
    
    @ManyToMany(mappedBy = "tags")
    @JsonIgnore
    private List<Produit> produits;

    // Constructeurs
    public Tag() {}

    public Tag(Long id, String libelle) {
        this.id = id;
        this.libelle = libelle;
    }

    // GETTERS
    public Long getId() {
        return id;
    }

    public String getLibelle() {
        return libelle;
    }

    public List<Produit> getProduits() {
        return produits;
    }

    // SETTERS
    public void setId(Long id) {
        this.id = id;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public void setProduits(List<Produit> produits) {
        this.produits = produits;
    }
}