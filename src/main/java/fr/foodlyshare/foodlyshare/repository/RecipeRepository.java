package fr.foodlyshare.foodlyshare.repository;

import fr.foodlyshare.foodlyshare.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    // Rechercher une recette par son nom
    List<Recipe> findByName(String name);

    // Recherche d'une recette, incluant les supprimées
    @Query(value = "SELECT * FROM fs_recipes WHERE id = :id", nativeQuery = true)
    Optional<Recipe> findByIdIncludingDeleted(@Param("id") Long id);

    // Rechercher toutes les recettes d'un utilisateur
    List<Recipe> findAllByUserId(Long userId);

    // Rechercher toutes les recettes d'une catégorie
    List<Recipe> findAllByCategoriesId(Long categoryId);

    // Rechercher toutes les recettes d'un pays
    List<Recipe> findAllByCountriesId(Long countryId);

    // Rechercher toutes les recettes d'un Ingredient
    List<Recipe> findAllByIngredientsId(Long ingredientId);


    @Query("SELECT DISTINCT r FROM Recipe r " +
        "JOIN r.tags t " +
        "WHERE t.id IN :tagId")
    // Rechercher toutes les recettes d'un Tag
    List<Recipe> findAllByTagsId(@Param("tagId") List<Long> tagId);

    List <Recipe> findByIsActive(boolean isActive);
}
