package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.contract.apiInterface.IRatingService;
import fr.foodlyshare.foodlyshare.dto.rating.CreateRatingDTO;
import fr.foodlyshare.foodlyshare.dto.rating.UpdateRatingDTO;
import fr.foodlyshare.foodlyshare.exception.rating.RatingNotFoundException;
import fr.foodlyshare.foodlyshare.exception.rating.RatingValidationException;
import fr.foodlyshare.foodlyshare.exception.recipe.RecipeNotFoundException;
import fr.foodlyshare.foodlyshare.exception.user.UserNotFoundException;
import fr.foodlyshare.foodlyshare.model.Rating;
import fr.foodlyshare.foodlyshare.model.Recipe;
import fr.foodlyshare.foodlyshare.model.User;
import fr.foodlyshare.foodlyshare.repository.RatingRepository;
import fr.foodlyshare.foodlyshare.repository.RecipeRepository;
import fr.foodlyshare.foodlyshare.repository.UserRepository;
import fr.foodlyshare.foodlyshare.service.security.AuthenticationService;
import jakarta.transaction.Transactional;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RatingService implements IRatingService {

    private final RecipeRepository recipeRepository;
    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;

    public RatingService(RecipeRepository recipeRepository, RatingRepository ratingRepository, UserRepository userRepository) {
        this.recipeRepository = recipeRepository;
        this.ratingRepository = ratingRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Rating createRating(Long recipeId, CreateRatingDTO createRatingDTO) {

        // Récupérer l'utilisateur connecté
        String currentUsername = AuthenticationService.getCurrentUsername();

        // Récupérer l'utilisateur associé au userId fourni dans la requête
        User user = userRepository.findById(createRatingDTO.userId())
            .orElseThrow(() -> new UserNotFoundException("User not found"));

        // Vérifier si l'utilisateur connecté correspond à celui de la requête
        if (!user.getUsername().equals(currentUsername)) {
            throw new AccessDeniedException("Vous ne pouvez créer de note que pour votre propre compte.");
        }

        Rating rating = new Rating()
            .setRate(createRatingDTO.rate())
            .setRecipe(recipeRepository.findById(recipeId).orElseThrow(() -> new RecipeNotFoundException("Recipe not found")))
            .setUser(userRepository.findById(createRatingDTO.userId()).orElseThrow(() -> new UserNotFoundException("User not found")));

        return ratingRepository.save(rating);
    } //OK

    @Override
    public Rating updateRating(Long id, Long recipeId, UpdateRatingDTO updateRatingDTO) {

        Rating existingRating = ratingRepository.findById(id).orElseThrow(() -> new RatingNotFoundException("Rating not found"));

        Recipe existingRecipe = recipeRepository.findById(recipeId).orElseThrow(() -> new RecipeNotFoundException("Recipe not found"));

        // Récupérer l'utilisateur connecté
        String currentUsername = AuthenticationService.getCurrentUsername();

        // Récupérer l'utilisateur associé au userId fourni dans la requête
        User user = userRepository.findById(updateRatingDTO.userId())
            .orElseThrow(() -> new UserNotFoundException("User not found"));

        // Vérifier si l'utilisateur connecté correspond à celui de la requête
        if (!user.getUsername().equals(currentUsername)) {
            throw new AccessDeniedException("Vous ne pouvez modifier de commentaires qui ne vous appartient pas.");
        }

        if (!existingRating.getRecipe().getId().equals(existingRecipe.getId())) throw new RatingValidationException("Rating not found, recipe not found");

        if (updateRatingDTO.rate() != null && !updateRatingDTO.rate().equals(existingRating.getRate())) existingRating.setRate(updateRatingDTO.rate() != null ? updateRatingDTO.rate() : existingRating.getRate());

        return ratingRepository.save(existingRating);
    } //OK

    @Override
    public List<Rating> getAllRatings() {
        return ratingRepository.findAll();
    } //OK


    public List<Rating> getAllRatingsByRecipe(Long recipeId) {
        List<Rating> ratings = ratingRepository.findAllByRecipeId(recipeId);

        if (ratings.isEmpty()) {
            throw new RatingNotFoundException("Aucune Note trouvé pour la recette : " + recipeId);
        }

        return ratings;
    }


    public List<Rating> getAllRatingsByUser(Long userId) {
        List<Rating> ratings = ratingRepository.findAllByUserId(userId);

        if (ratings.isEmpty()) {
            throw new RatingNotFoundException("Aucune Note rencontré pour l'utilisateur : " + userId);
        }

        return ratings;
    }


    @Override
    public Optional<Rating> getRatingById(Long id) {

        return ratingRepository.findById(id);
    } //OK


    public Rating findRatingById(Long id) {
        return getRatingById(id)
            .orElseThrow(() -> new RatingNotFoundException("Note non trouvé avec l'ID : " + id));
    } //OK



    @Transactional
    @Override
    public Optional<Rating> deleteRating(Long id, Long userId) {

        Rating existingRating = ratingRepository.findById(id)
            .orElseThrow(() -> new RatingNotFoundException("Rating not found"));

        // Récupérer l'utilisateur connecté
        String currentUsername = AuthenticationService.getCurrentUsername();

        // Récupérer l'utilisateur associé au userId fourni dans la requête
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException("User not found"));

        // Vérifier si l'utilisateur connecté correspond à celui de la requête
        if (!user.getUsername().equals(currentUsername)) {
            throw new AccessDeniedException("Vous n'êtes pas l'auteru de cette note");
        }

        ratingRepository.delete(existingRating);

        return Optional.of(existingRating);
    } //OK

}
