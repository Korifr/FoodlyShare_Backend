package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.contract.apiInterface.ICountryService;
import fr.foodlyshare.foodlyshare.dto.country.CreateCountryDTO;
import fr.foodlyshare.foodlyshare.dto.country.UpdateCountryDTO;
import fr.foodlyshare.foodlyshare.exception.category.CategoryNotFoundException;
import fr.foodlyshare.foodlyshare.exception.country.CountryNotFoundException;
import fr.foodlyshare.foodlyshare.exception.country.CountryValidationException;
import fr.foodlyshare.foodlyshare.model.Country;
import fr.foodlyshare.foodlyshare.repository.CountryRepository;
import fr.foodlyshare.foodlyshare.repository.RecipeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CountryService implements ICountryService {

    private final RecipeRepository recipeRepository;
    private final CountryRepository countryRepository;

    public CountryService(RecipeRepository recipeRepository, CountryRepository countryRepository) {
        this.recipeRepository = recipeRepository;
        this.countryRepository = countryRepository;
    }

    @Override
    public Country createCountry(CreateCountryDTO createCountryDTO) {

        countryRepository.findByName(createCountryDTO.name())
            .ifPresent(country -> {
                throw new CountryValidationException("Country déjà créée");
            });

        Country country = new Country()
            .setName(createCountryDTO.name())
            .setDescription(createCountryDTO.description());

        return countryRepository.save(country);
    } //OK

    @Override
    public Country updateCountry(Long id, UpdateCountryDTO updateCountryDTO) {

        Country existingCountry = countryRepository.findById(id).orElseThrow(() -> new CountryNotFoundException("Country not found"));

        if (updateCountryDTO.name() != null && !updateCountryDTO.name().equals(existingCountry.getName())) existingCountry.setName(updateCountryDTO.name() != null ? updateCountryDTO.name() : existingCountry.getName());

        if (updateCountryDTO.description() != null && !updateCountryDTO.description().equals(existingCountry.getDescription())) existingCountry.setDescription(updateCountryDTO.description() != null ? updateCountryDTO.description() : existingCountry.getDescription());

        return countryRepository.save(existingCountry);
    } //OK

    @Override
    public List<Country> getAllCountrys() {
        return countryRepository.findAll();
    } //OK


    @Override
    public Optional<Country> getCountryById(Long id) {

        return countryRepository.findById(id);
    } //OK


    public Country findCountryById(Long id) {
        return getCountryById(id)
            .orElseThrow(() -> new CountryNotFoundException("Country non trouvé avec l'ID : " + id));
    } //OK


    @Override
    public Optional<Country> getCountryByName(String name) {
        return countryRepository.findByName(name);
    }


    public Country findCountryByName(String name) {
        return getCountryByName(name)
            .orElseThrow(() -> new CountryNotFoundException("Country non trouvé : " + name));
    }

    @Transactional
    @Override
    public Optional<Country> deleteCountry(Long id) {

        Country existingCountry = countryRepository.findById(id)
            .orElseThrow(() -> new CountryNotFoundException("Country not found"));

        countryRepository.delete(existingCountry);

        return Optional.of(existingCountry);
    } //OK

}
