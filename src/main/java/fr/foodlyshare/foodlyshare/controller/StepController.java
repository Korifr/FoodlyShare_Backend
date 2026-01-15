package fr.foodlyshare.foodlyshare.controller;

import fr.foodlyshare.foodlyshare.dto.step.CreateStepDTO;
import fr.foodlyshare.foodlyshare.dto.step.StepResponseDTO;
import fr.foodlyshare.foodlyshare.dto.step.UpdateStepDTO;
import fr.foodlyshare.foodlyshare.model.Step;
import fr.foodlyshare.foodlyshare.service.StepService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/step")
public class StepController {

    private final StepService stepService;

    public StepController(StepService stepService) {
        this.stepService = stepService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @PostMapping("/create/{recipeId}") //OK
    public ResponseEntity<StepResponseDTO> createStep (@PathVariable Long recipeId, @Valid @RequestBody CreateStepDTO createStepDTO) {
        Step step = stepService.createStep(recipeId, createStepDTO);
        StepResponseDTO response = StepResponseDTO.fromStep(step);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @PutMapping("/update/{id}/{recipeId}")
    public ResponseEntity<StepResponseDTO> updateStep (@PathVariable Long id, @PathVariable Long recipeId, @Valid @RequestBody UpdateStepDTO updateStepDTO) {
        Step step = stepService.updateStep(id, recipeId, updateStepDTO);
        StepResponseDTO response = StepResponseDTO.fromStep(step);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/{id}")
    @Transactional //OK
    public ResponseEntity<StepResponseDTO> findStepById (@PathVariable Long id) {
        Step step = stepService.findStepById(id);
        StepResponseDTO response = StepResponseDTO.fromStep(step);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/all/recipe/{recipeId}")
    @Transactional //OK
    public ResponseEntity<List<StepResponseDTO>> findStepByRecipeId (@PathVariable Long recipeId) {
        List<Step> steps = stepService.getAllStepsByRecipe(recipeId);
        List<StepResponseDTO> response = steps.stream()
            .map(StepResponseDTO::fromStep)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/search/name")
    @Transactional
    public ResponseEntity<List<StepResponseDTO>> findStepByName (@RequestParam String name) {
        List<Step> step = stepService.findStepByName(name);
        List<StepResponseDTO> response = step.stream()
            .map(StepResponseDTO::fromStep)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/all") // Ok
    @Transactional
    public ResponseEntity<List<StepResponseDTO>> getAllCategories() {
        List<Step> step = stepService.getAllSteps();
        List<StepResponseDTO> response = step.stream()
            .map(StepResponseDTO::fromStep)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @Transactional
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStep (@PathVariable Long id) {
        stepService.deleteStep(id);
        return ResponseEntity.status(HttpStatus.OK).body("Step deleted successfully");
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @Transactional
    @PatchMapping("/restore/{id}")
    public ResponseEntity<StepResponseDTO> restoreStep(@PathVariable Long id) {
        Optional<Step> restoredStepOptional = stepService.restoreStep(id);
        Step restoredStep = restoredStepOptional.get();
        StepResponseDTO response = StepResponseDTO.fromStep(restoredStep);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
