package fr.foodlyshare.foodlyshare.controller;

import fr.foodlyshare.foodlyshare.dto.country.CreateCountryDTO;
import fr.foodlyshare.foodlyshare.dto.country.CountryResponseDTO;
import fr.foodlyshare.foodlyshare.dto.country.UpdateCountryDTO;
import fr.foodlyshare.foodlyshare.model.Country;
import fr.foodlyshare.foodlyshare.service.CountryService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/country")
public class CountryController {

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @PostMapping("/create") //OK
    public ResponseEntity<CountryResponseDTO> createCountry (@Valid @RequestBody CreateCountryDTO createCountryDTO) {
        Country country = countryService.createCountry(createCountryDTO);
        CountryResponseDTO response = CountryResponseDTO.fromCountry(country);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @PutMapping("/update/{id}")
    public ResponseEntity<CountryResponseDTO> updateCountry (@PathVariable Long id, @Valid @RequestBody UpdateCountryDTO updateCountryDTO) {
        Country country = countryService.updateCountry(id, updateCountryDTO);
        CountryResponseDTO response = CountryResponseDTO.fromCountry(country);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/{id}")
    @Transactional //OK
    public ResponseEntity<CountryResponseDTO> findCountryById (@PathVariable Long id) {
        Country country = countryService.findCountryById(id);
        CountryResponseDTO response = CountryResponseDTO.fromCountry(country);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/search/name")
    @Transactional
    public ResponseEntity<CountryResponseDTO> findCountryByName (@RequestParam String name) {
        Country country = countryService.findCountryByName(name);
        CountryResponseDTO response = CountryResponseDTO.fromCountry(country);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/all") // Ok
    @Transactional
    public ResponseEntity<List<CountryResponseDTO>> getAllCountry() {
        List<Country> categories = countryService.getAllCountrys();
        List<CountryResponseDTO> response = categories.stream()
            .map(CountryResponseDTO::fromCountry)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCountry (@PathVariable Long id) {
        countryService.deleteCountry(id);
        return ResponseEntity.status(HttpStatus.OK).body("country deleted successfully");
    }

}
