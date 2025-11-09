package ma.ensaf.entities;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class DetailProduit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String fabricant;
    private String paysOrigine;
    
    @Column(length = 500)
    private String composition;
    
    private String dosage;
    
    @Column(length = 500)
    private String indications;
    
    @OneToOne(mappedBy = "detailProduit")
    @JsonIgnore
    private Produit produit;

    // Constructeurs
    public DetailProduit() {}

    public DetailProduit(Long id, String fabricant, String paysOrigine, 
                        String composition, String dosage, String indications) {
        this.id = id;
        this.fabricant = fabricant;
        this.paysOrigine = paysOrigine;
        this.composition = composition;
        this.dosage = dosage;
        this.indications = indications;
    }

    // GETTERS
    public Long getId() {
        return id;
    }

    public String getFabricant() {
        return fabricant;
    }

    public String getPaysOrigine() {
        return paysOrigine;
    }

    public String getComposition() {
        return composition;
    }

    public String getDosage() {
        return dosage;
    }

    public String getIndications() {
        return indications;
    }

    public Produit getProduit() {
        return produit;
    }

    // SETTERS
    public void setId(Long id) {
        this.id = id;
    }

    public void setFabricant(String fabricant) {
        this.fabricant = fabricant;
    }

    public void setPaysOrigine(String paysOrigine) {
        this.paysOrigine = paysOrigine;
    }

    public void setComposition(String composition) {
        this.composition = composition;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public void setIndications(String indications) {
        this.indications = indications;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }
}