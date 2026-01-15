package fr.foodlyshare.foodlyshare.repository;


import fr.foodlyshare.foodlyshare.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {


    // Rechercher une catégorie par son nom
    Optional<Country> findByName(String name);
}
