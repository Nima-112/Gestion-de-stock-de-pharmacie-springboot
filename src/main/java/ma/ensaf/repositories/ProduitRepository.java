package ma.ensaf.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ma.ensaf.entities.Produit;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {
}
