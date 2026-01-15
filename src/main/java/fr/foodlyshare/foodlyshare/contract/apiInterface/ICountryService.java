package fr.foodlyshare.foodlyshare.contract.apiInterface;

import fr.foodlyshare.foodlyshare.dto.country.CreateCountryDTO;
import fr.foodlyshare.foodlyshare.dto.country.UpdateCountryDTO;
import fr.foodlyshare.foodlyshare.model.Country;

import java.util.List;
import java.util.Optional;

/**
 * The interface Category service.
 */
public interface ICountryService {


    Country createCountry(CreateCountryDTO createCountryDTO);

    List<Country> getAllCountrys();

    Optional<Country> getCountryById(Long id);

    Optional<Country> getCountryByName(String name);

    Country updateCountry(Long id, UpdateCountryDTO updateCountryDTO);

    Optional<Country> deleteCountry(Long id);
}
