package fr.foodlyshare.foodlyshare.contract.apiInterface;

import fr.foodlyshare.foodlyshare.dto.measuringUnit.CreateMeasuringUnitDTO;
import fr.foodlyshare.foodlyshare.dto.measuringUnit.UpdateMeasuringUnitDTO;
import fr.foodlyshare.foodlyshare.model.MeasuringUnit;

import java.util.List;
import java.util.Optional;

/**
 * The interface Category service.
 */
public interface IMeasuringUnitService {


    MeasuringUnit createMeasuringUnit(CreateMeasuringUnitDTO createMeasuringUnitDTO);

    List<MeasuringUnit> getAllMeasuringUnits();

    Optional<MeasuringUnit> getMeasuringUnitById(Long id);

    Optional<MeasuringUnit> getMeasuringUnitByName(String name);

    MeasuringUnit updateMeasuringUnit(Long id, UpdateMeasuringUnitDTO updateMeasuringUnitDTO);

    Optional<MeasuringUnit> deleteMeasuringUnit(Long id);
}
