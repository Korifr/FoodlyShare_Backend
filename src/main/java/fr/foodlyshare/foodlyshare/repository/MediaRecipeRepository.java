package fr.foodlyshare.foodlyshare.repository;

import fr.foodlyshare.foodlyshare.model.Comment;
import fr.foodlyshare.foodlyshare.model.MediaRecipe;
import fr.foodlyshare.foodlyshare.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MediaRecipeRepository extends JpaRepository<MediaRecipe, Long> {

    // Rechercher une catégorie par son nom
    List<MediaRecipe> findByName(String name);

    List<MediaRecipe> findAllByRecipeId(Long recipeId);

    // Recherche d'un média, incluant les supprimées
    @Query(value = "SELECT * FROM fs_media_recipes WHERE id = :id", nativeQuery = true)
    Optional<MediaRecipe> findByIdIncludingDeleted(@Param("id") Long id);
}
