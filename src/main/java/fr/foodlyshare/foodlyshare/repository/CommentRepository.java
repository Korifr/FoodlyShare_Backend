package fr.foodlyshare.foodlyshare.repository;

import fr.foodlyshare.foodlyshare.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Rechercher une catégorie par son nom
    List<Comment> findByName(String name);

    List<Comment> findAllByRecipeId(Long recipeId);

    List<Comment> findAllByUserId(Long userId);
}
