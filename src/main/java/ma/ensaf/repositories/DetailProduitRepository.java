package ma.ensaf.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ma.ensaf.entities.DetailProduit;

@Repository
public interface DetailProduitRepository extends JpaRepository<DetailProduit, Long> {
}