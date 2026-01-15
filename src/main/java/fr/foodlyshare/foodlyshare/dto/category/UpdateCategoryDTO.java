package fr.foodlyshare.foodlyshare.dto.category;

import fr.foodlyshare.foodlyshare.constant.entities.CategoryConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateCategoryDTO(

    @Size(min = CategoryConstant.NAME_MIN_LENGTH, max = CategoryConstant.NAME_MAX_LENGTH, message = CategoryConstant.NAME_SIZE_MESSAGE)
    @NotBlank(message = CategoryConstant.NAME_NOT_BLANK_MESSAGE)
    String name,

    @Size(max = CategoryConstant.DESCRIPTION_MAX_LENGTH, message = CategoryConstant.DESCRIPTION_SIZE_MESSAGE)
    @NotBlank(message = CategoryConstant.DESCRIPTION_NOT_BLANK_MESSAGE)
    String description
) {}
