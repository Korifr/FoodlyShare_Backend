package fr.foodlyshare.foodlyshare.dto.tag;

import fr.foodlyshare.foodlyshare.model.Tag;


public record TagResponseDTO(
    Long id,
    String name
) {    public static TagResponseDTO fromTag(Tag tag) {
    return new TagResponseDTO(
        tag.getId(),
        tag.getName()
    );
}
}
