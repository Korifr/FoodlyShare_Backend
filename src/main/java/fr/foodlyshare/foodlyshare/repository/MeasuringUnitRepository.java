package fr.foodlyshare.foodlyshare.repository;

import fr.foodlyshare.foodlyshare.model.MeasuringUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MeasuringUnitRepository extends JpaRepository<MeasuringUnit, Long> {
    // Rechercher une catégorie par son nom
    Optional<MeasuringUnit> findByName(String name);
}
