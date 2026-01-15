package fr.foodlyshare.foodlyshare.repository;

import fr.foodlyshare.foodlyshare.model.Category;
import fr.foodlyshare.foodlyshare.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Rechercher une catégorie par son nom
    Optional<Category> findByName(String name);
}
