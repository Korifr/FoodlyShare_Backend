package fr.foodlyshare.foodlyshare.dto.country;

import fr.foodlyshare.foodlyshare.model.Country;


public record CountryResponseDTO(
    Long id,
    String name,
    String description
) {    public static CountryResponseDTO fromCountry(Country country) {
    return new CountryResponseDTO(
        country.getId(),
        country.getName(),
        country.getDescription()
    );
}
}
