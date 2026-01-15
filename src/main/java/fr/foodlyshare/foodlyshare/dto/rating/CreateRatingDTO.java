package fr.foodlyshare.foodlyshare.dto.rating;

import fr.foodlyshare.foodlyshare.constant.entities.RatingConstant;
import jakarta.validation.constraints.*;

public record CreateRatingDTO(


    @Min(RatingConstant.RATE_MIN_LENGTH)
    @Max(RatingConstant.RATE_MAX_LENGTH)
    @NotNull(message = RatingConstant.RATE_SIZE_MESSAGE)
    Integer rate,

    Long userId
) {}
