package fr.foodlyshare.foodlyshare.repository;

import fr.foodlyshare.foodlyshare.model.Recipe;
import fr.foodlyshare.foodlyshare.model.Step;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StepRepository extends JpaRepository<Step, Long> {

    // Rechercher une catégorie par son nom
    List<Step> findByName(String name);

    List<Step> findAllByRecipeId(Long recipeId);

    // Recherche d'une étape, incluant les supprimées
    @Query(value = "SELECT * FROM fs_steps WHERE id = :id", nativeQuery = true)
    Optional<Step> findByIdIncludingDeleted(@Param("id") Long id);
}
