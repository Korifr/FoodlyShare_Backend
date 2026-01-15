package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.contract.apiInterface.IMeasuringUnitService;
import fr.foodlyshare.foodlyshare.dto.measuringUnit.CreateMeasuringUnitDTO;
import fr.foodlyshare.foodlyshare.dto.measuringUnit.UpdateMeasuringUnitDTO;
import fr.foodlyshare.foodlyshare.exception.category.CategoryNotFoundException;
import fr.foodlyshare.foodlyshare.exception.measuringUnit.MeasuringUnitNotFoundException;
import fr.foodlyshare.foodlyshare.exception.measuringUnit.MeasuringUnitValidationException;
import fr.foodlyshare.foodlyshare.model.MeasuringUnit;
import fr.foodlyshare.foodlyshare.repository.RecipeRepository;
import fr.foodlyshare.foodlyshare.repository.MeasuringUnitRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MeasuringUnitService implements IMeasuringUnitService {

    private final RecipeRepository recipeRepository;
    private final MeasuringUnitRepository measuringUnitRepository;

    public MeasuringUnitService(RecipeRepository recipeRepository, MeasuringUnitRepository measuringUnitRepository) {
        this.recipeRepository = recipeRepository;
        this.measuringUnitRepository = measuringUnitRepository;
    }

    @Override
    public MeasuringUnit createMeasuringUnit(CreateMeasuringUnitDTO createMeasuringUnitDTO) {

        measuringUnitRepository.findByName(createMeasuringUnitDTO.name())
            .ifPresent(measuringUnit -> {
                throw new MeasuringUnitValidationException("MeasuringUnit déjà créée");
            });

        MeasuringUnit measuringUnit = new MeasuringUnit()
            .setName(createMeasuringUnitDTO.name())
            .setDescription(createMeasuringUnitDTO.description());

        return measuringUnitRepository.save(measuringUnit);
    } //OK

    @Override
    public MeasuringUnit updateMeasuringUnit(Long id, UpdateMeasuringUnitDTO updateMeasuringUnitDTO) {

        MeasuringUnit existingMeasuringUnit = measuringUnitRepository.findById(id).orElseThrow(() -> new MeasuringUnitNotFoundException("MeasuringUnit not found"));

        if (updateMeasuringUnitDTO.name() != null && !updateMeasuringUnitDTO.name().equals(existingMeasuringUnit.getName())) existingMeasuringUnit.setName(updateMeasuringUnitDTO.name() != null ? updateMeasuringUnitDTO.name() : existingMeasuringUnit.getName());

        if (updateMeasuringUnitDTO.description() != null && !updateMeasuringUnitDTO.description().equals(existingMeasuringUnit.getDescription())) existingMeasuringUnit.setDescription(updateMeasuringUnitDTO.description() != null ? updateMeasuringUnitDTO.description() : existingMeasuringUnit.getDescription());

        return measuringUnitRepository.save(existingMeasuringUnit);
    } //OK

    @Override
    public List<MeasuringUnit> getAllMeasuringUnits() {
        return measuringUnitRepository.findAll();
    } //OK


    @Override
    public Optional<MeasuringUnit> getMeasuringUnitById(Long id) {

        return measuringUnitRepository.findById(id);
    } //OK


    public MeasuringUnit findMeasuringUnitById(Long id) {
        return getMeasuringUnitById(id)
            .orElseThrow(() -> new MeasuringUnitNotFoundException("MeasuringUnit non trouvé avec l'ID : " + id));
    } //OK


    @Override
    public Optional<MeasuringUnit> getMeasuringUnitByName(String name) {
        return measuringUnitRepository.findByName(name);
    }


    public MeasuringUnit findMeasuringUnitByName(String name) {
        return getMeasuringUnitByName(name)
            .orElseThrow(() -> new CategoryNotFoundException("MeasuringUnit non trouvé : " + name));
    }

    @Transactional
    @Override
    public Optional<MeasuringUnit> deleteMeasuringUnit(Long id) {

        MeasuringUnit existingMeasuringUnit = measuringUnitRepository.findById(id)
            .orElseThrow(() -> new MeasuringUnitNotFoundException("MeasuringUnit not found"));

        measuringUnitRepository.delete(existingMeasuringUnit);

        return Optional.of(existingMeasuringUnit);
    } //OK

}
