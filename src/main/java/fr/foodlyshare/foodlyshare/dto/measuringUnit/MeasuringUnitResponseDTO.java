package fr.foodlyshare.foodlyshare.dto.measuringUnit;

import fr.foodlyshare.foodlyshare.model.MeasuringUnit;


public record MeasuringUnitResponseDTO(
    Long id,
    String name,
    String description
) {    public static MeasuringUnitResponseDTO fromMeasuringUnit(MeasuringUnit measuringUnit) {
    return new MeasuringUnitResponseDTO(
        measuringUnit.getId(),
        measuringUnit.getName(),
        measuringUnit.getDescription()
    );
}
}
