package fr.foodlyshare.foodlyshare.dto.measuringUnit;

import fr.foodlyshare.foodlyshare.constant.entities.MeasuringUnitConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateMeasuringUnitDTO(

    @Size(min = MeasuringUnitConstant.NAME_MIN_LENGTH, max = MeasuringUnitConstant.NAME_MAX_LENGTH, message = MeasuringUnitConstant.NAME_SIZE_MESSAGE)
    @NotBlank(message = MeasuringUnitConstant.NAME_NOT_BLANK_MESSAGE)
    String name,

    @Size(max = MeasuringUnitConstant.DESCRIPTION_MAX_LENGTH, message = MeasuringUnitConstant.DESCRIPTION_SIZE_MESSAGE)
    @NotBlank(message = MeasuringUnitConstant.DESCRIPTION_NOT_BLANK_MESSAGE)
    String description
) {}
