package fr.foodlyshare.foodlyshare.controller;

import fr.foodlyshare.foodlyshare.dto.rating.RatingResponseDTO;
import fr.foodlyshare.foodlyshare.dto.rating.CreateRatingDTO;
import fr.foodlyshare.foodlyshare.dto.rating.UpdateRatingDTO;
import fr.foodlyshare.foodlyshare.model.Rating;
import fr.foodlyshare.foodlyshare.service.RatingService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/rating")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @PostMapping("/create/{recipeId}") //OK
    public ResponseEntity<RatingResponseDTO> createRating (@PathVariable Long recipeId, @Valid @RequestBody CreateRatingDTO createRatingDTO) {
        Rating rating = ratingService.createRating(recipeId, createRatingDTO);
        RatingResponseDTO response = RatingResponseDTO.fromRating(rating);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @PutMapping("/update/{id}/{recipeId}")
    public ResponseEntity<RatingResponseDTO> updateRating (@PathVariable Long id, @PathVariable Long recipeId, @Valid @RequestBody UpdateRatingDTO updateRatingDTO) {
        Rating rating = ratingService.updateRating(id, recipeId, updateRatingDTO);
        RatingResponseDTO response = RatingResponseDTO.fromRating(rating);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{id}")
    @Transactional //OK
    public ResponseEntity<RatingResponseDTO> findRatingById (@PathVariable Long id) {
        Rating rating = ratingService.findRatingById(id);
        RatingResponseDTO response = RatingResponseDTO.fromRating(rating);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/all/recipe/{recipeId}")
    @Transactional //OK
    public ResponseEntity<List<RatingResponseDTO>> findRatingByRecipeId (@PathVariable Long recipeId) {
        List<Rating> ratings = ratingService.getAllRatingsByRecipe(recipeId);
        List<RatingResponseDTO> response = ratings.stream()
            .map(RatingResponseDTO::fromRating)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/all/user/{userId}")
    @Transactional //OK
    public ResponseEntity<List<RatingResponseDTO>> findRatingByUserId (@PathVariable Long userId) {
        List<Rating> ratings = ratingService.getAllRatingsByUser(userId);
        List<RatingResponseDTO> response = ratings.stream()
            .map(RatingResponseDTO::fromRating)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/all") // Ok
    @Transactional
    public ResponseEntity<List<RatingResponseDTO>> getAllCategories() {
        List<Rating> rating = ratingService.getAllRatings();
        List<RatingResponseDTO> response = rating.stream()
            .map(RatingResponseDTO::fromRating)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @Transactional
    @DeleteMapping("/delete/{id}/{userId}")
    public ResponseEntity<String> deleteRating (@PathVariable Long id, @PathVariable Long userId) {
        ratingService.deleteRating(id, userId);
        return ResponseEntity.status(HttpStatus.OK).body("Rating deleted successfully");
    }

}
