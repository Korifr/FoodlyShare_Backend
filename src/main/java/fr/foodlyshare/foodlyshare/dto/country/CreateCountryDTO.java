package fr.foodlyshare.foodlyshare.dto.country;


import fr.foodlyshare.foodlyshare.constant.entities.CountryConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCountryDTO(

    @Size(max = CountryConstant.NAME_MAX_LENGTH, message = CountryConstant.NAME_SIZE_MESSAGE)
    @NotBlank(message = CountryConstant.NAME_NOT_BLANK_MESSAGE)
    String name,

    @Size(max = CountryConstant.DESCRIPTION_MAX_LENGTH, message = CountryConstant.DESCRIPTION_SIZE_MESSAGE)
    @NotBlank(message = CountryConstant.DESCRIPTION_NOT_BLANK_MESSAGE)
    String description
) {}
