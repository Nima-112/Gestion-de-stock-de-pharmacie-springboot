package ma.ensaf.entities;

import java.time.LocalDate;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    
    @Column(length = 500)
    private String description;
    private Double prix;
    private String codeBarre;
    private LocalDate dateExpiration;
    
    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;
    
    @ManyToOne
    @JoinColumn(name = "fournisseur_id")
    private Fournisseur fournisseur;
    
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "detail_id")
    private DetailProduit detailProduit;
    
    @ManyToMany
    @JoinTable(
        name = "produit_tag",
        joinColumns = @JoinColumn(name = "produit_id"),
        inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private List<Tag> tags;

    // Constructeurs
    public Produit() {}
    
    public Produit(Long id, String nom, String description, Double prix, String codeBarre, 
                  LocalDate dateExpiration, Categorie categorie, Fournisseur fournisseur, 
                  DetailProduit detailProduit, List<Tag> tags) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.codeBarre = codeBarre;
        this.dateExpiration = dateExpiration;
        this.categorie = categorie;
        this.fournisseur = fournisseur;
        this.detailProduit = detailProduit;
        this.tags = tags;
    }

    // GETTERS
    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public Double getPrix() { return prix; }
    public String getCodeBarre() { return codeBarre; }
    public LocalDate getDateExpiration() { return dateExpiration; }
    public Categorie getCategorie() { return categorie; }
    public Fournisseur getFournisseur() { return fournisseur; }
    public DetailProduit getDetailProduit() { return detailProduit; }
    public List<Tag> getTags() { return tags; }

    // SETTERS
    public void setId(Long id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setDescription(String description) { this.description = description; }
    public void setPrix(Double prix) { this.prix = prix; }
    public void setCodeBarre(String codeBarre) { this.codeBarre = codeBarre; }
    public void setDateExpiration(LocalDate dateExpiration) { this.dateExpiration = dateExpiration; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }
    public void setFournisseur(Fournisseur fournisseur) { this.fournisseur = fournisseur; }
    public void setDetailProduit(DetailProduit detailProduit) { this.detailProduit = detailProduit; }
    public void setTags(List<Tag> tags) { this.tags = tags; }
}