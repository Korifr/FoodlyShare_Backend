package fr.foodlyshare.foodlyshare.contract.apiInterface;

import fr.foodlyshare.foodlyshare.dto.rating.CreateRatingDTO;
import fr.foodlyshare.foodlyshare.dto.rating.UpdateRatingDTO;
import fr.foodlyshare.foodlyshare.model.Rating;

import java.util.List;
import java.util.Optional;

/**
 * The interface Category service.
 */
public interface IRatingService {


    Rating createRating(Long recipeId, CreateRatingDTO createRatingDTO);

    List<Rating> getAllRatings();

    Optional<Rating> getRatingById(Long id);

    Rating updateRating(Long id, Long recipeId, UpdateRatingDTO updateRatingDTO);

    Optional<Rating> deleteRating(Long id, Long userId);
}
