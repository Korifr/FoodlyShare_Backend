package fr.foodlyshare.foodlyshare.repository;

import fr.foodlyshare.foodlyshare.model.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface IngredientRepository extends JpaRepository<Ingredient, Long> {


    // Rechercher une catégorie par son nom
    Optional<Ingredient> findByName(String name);
}
