package fr.foodlyshare.foodlyshare.controller;

import fr.foodlyshare.foodlyshare.dto.measuringUnit.CreateMeasuringUnitDTO;
import fr.foodlyshare.foodlyshare.dto.measuringUnit.MeasuringUnitResponseDTO;
import fr.foodlyshare.foodlyshare.dto.measuringUnit.UpdateMeasuringUnitDTO;
import fr.foodlyshare.foodlyshare.model.MeasuringUnit;
import fr.foodlyshare.foodlyshare.service.MeasuringUnitService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/measuringunit")
public class MeasuringUnitController {

    private final MeasuringUnitService measuringUnitService;

    public MeasuringUnitController(MeasuringUnitService measuringUnitService) {
        this.measuringUnitService = measuringUnitService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @PostMapping("/create") //OK
    public ResponseEntity<MeasuringUnitResponseDTO> createMeasuringUnit (@Valid @RequestBody CreateMeasuringUnitDTO createMeasuringUnitDTO) {
        MeasuringUnit measuringUnit = measuringUnitService.createMeasuringUnit(createMeasuringUnitDTO);
        MeasuringUnitResponseDTO response = MeasuringUnitResponseDTO.fromMeasuringUnit(measuringUnit);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @PutMapping("/update/{id}")
    public ResponseEntity<MeasuringUnitResponseDTO> updateMeasuringUnit (@PathVariable Long id, @Valid @RequestBody UpdateMeasuringUnitDTO updateMeasuringUnitDTO) {
        MeasuringUnit measuringUnit = measuringUnitService.updateMeasuringUnit(id, updateMeasuringUnitDTO);
        MeasuringUnitResponseDTO response = MeasuringUnitResponseDTO.fromMeasuringUnit(measuringUnit);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/{id}")
    @Transactional //OK
    public ResponseEntity<MeasuringUnitResponseDTO> findMeasuringUnitById (@PathVariable Long id) {
        MeasuringUnit measuringUnit = measuringUnitService.findMeasuringUnitById(id);
        MeasuringUnitResponseDTO response = MeasuringUnitResponseDTO.fromMeasuringUnit(measuringUnit);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/search/name")
    @Transactional
    public ResponseEntity<MeasuringUnitResponseDTO> findMeasuringUnitByName (@RequestParam String name) {
        MeasuringUnit measuringUnit = measuringUnitService.findMeasuringUnitByName(name);
        MeasuringUnitResponseDTO response = MeasuringUnitResponseDTO.fromMeasuringUnit(measuringUnit);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/all") // Ok
    @Transactional
    public ResponseEntity<List<MeasuringUnitResponseDTO>> getAllMeasuringUnit() {
        List<MeasuringUnit> categories = measuringUnitService.getAllMeasuringUnits();
        List<MeasuringUnitResponseDTO> response = categories.stream()
            .map(MeasuringUnitResponseDTO::fromMeasuringUnit)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletemeasuringUnit (@PathVariable Long id) {
        measuringUnitService.deleteMeasuringUnit(id);
        return ResponseEntity.status(HttpStatus.OK).body("MeasuringUnit deleted successfully");
    }

}
