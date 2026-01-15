package fr.foodlyshare.foodlyshare.dto.tag;


import fr.foodlyshare.foodlyshare.constant.entities.TagConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTagDTO(

    @Size(max = TagConstant.NAME_MAX_LENGTH, message = TagConstant.NAME_SIZE_MESSAGE)
    @NotBlank(message = TagConstant.NAME_NOT_BLANK_MESSAGE)
    String name
) {}
