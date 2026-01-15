package fr.foodlyshare.foodlyshare.dto.mediaRecipe;

import fr.foodlyshare.foodlyshare.constant.entities.MediaRecipeConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateMediaRecipeDTO(

    @Size(min = MediaRecipeConstant.NAME_MIN_LENGTH, max = MediaRecipeConstant.NAME_MAX_LENGTH, message = MediaRecipeConstant.NAME_SIZE_MESSAGE)
    @NotBlank(message = MediaRecipeConstant.NAME_NOT_BLANK_MESSAGE)
    String name,

    @Size(max = MediaRecipeConstant.DESCRIPTION_MAX_LENGTH, message = MediaRecipeConstant.DESCRIPTION_SIZE_MESSAGE)
    @NotBlank(message = MediaRecipeConstant.DESCRIPTION_NOT_BLANK_MESSAGE)
    String description,


    @Size(max = MediaRecipeConstant.MEDIA_PATH_MAX_LENGTH, message = MediaRecipeConstant.MEDIA_PATH_SIZE_MESSAGE)
    String mediaPath,

    @Size(max = MediaRecipeConstant.CLOUD_PATH_MAX_LENGTH, message = MediaRecipeConstant.CLOUD_PATH_SIZE_MESSAGE)
    String cloudPath
) {}
