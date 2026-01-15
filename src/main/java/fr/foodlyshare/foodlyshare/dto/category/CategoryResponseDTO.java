package fr.foodlyshare.foodlyshare.dto.category;

import fr.foodlyshare.foodlyshare.model.*;


public record CategoryResponseDTO(
    Long id,
    String name,
    String description
) {    public static CategoryResponseDTO fromCategory(Category category) {
    return new CategoryResponseDTO(
        category.getId(),
        category.getName(),
        category.getDescription()
    );
}
}
