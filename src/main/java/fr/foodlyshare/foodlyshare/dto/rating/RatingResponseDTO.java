package fr.foodlyshare.foodlyshare.dto.rating;

import fr.foodlyshare.foodlyshare.model.Rating;

public record RatingResponseDTO(

    Long id,
    Integer rate,
    String recipe,
    String user

) {
    public static RatingResponseDTO fromRating(Rating rating) {
        return new RatingResponseDTO(
            rating.getId(),
            rating.getRate(),
            rating.getRecipe().getName(),
            rating.getUser().getUsername()
        );
    }
}
