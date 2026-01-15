package fr.foodlyshare.foodlyshare.repository;

import fr.foodlyshare.foodlyshare.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {



    List<Rating> findAllByRecipeId(Long recipeId);

    List<Rating> findAllByUserId(Long userId);
}
