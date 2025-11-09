package ma.ensaf.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ma.ensaf.entities.Tag;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {
}