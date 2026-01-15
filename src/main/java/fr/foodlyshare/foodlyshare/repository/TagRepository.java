package fr.foodlyshare.foodlyshare.repository;

import fr.foodlyshare.foodlyshare.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {

    // Rechercher une catégorie par son nom
    Optional<Tag> findByName(String name);
}
