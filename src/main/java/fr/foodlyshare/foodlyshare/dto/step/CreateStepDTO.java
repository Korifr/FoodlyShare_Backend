package fr.foodlyshare.foodlyshare.dto.step;

import fr.foodlyshare.foodlyshare.constant.entities.StepConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateStepDTO(


    @Size(min = StepConstant.NAME_MIN_LENGHT, max = StepConstant.NAME_MAX_LENGHT, message = StepConstant.NAME_SIZE_MESSAGE)
    @NotBlank(message = StepConstant.NAME_NOT_BLANK_MESSAGE)
    String name,

    @Size(max = StepConstant.DESCRIPTION_MAX_LENGHT, message = StepConstant.DESCRIPTION_SIZE_MESSAGE)
    @NotBlank(message = StepConstant.DESCRIPTION_NOT_BLANK_MESSAGE)
    String description
) {}
