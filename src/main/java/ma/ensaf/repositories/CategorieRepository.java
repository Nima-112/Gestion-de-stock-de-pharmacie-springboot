package ma.ensaf.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ma.ensaf.entities.Categorie;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Long> {
}