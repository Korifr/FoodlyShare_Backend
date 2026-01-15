package fr.foodlyshare.foodlyshare.controller;

import fr.foodlyshare.foodlyshare.dto.ingredient.CreateIngredientDTO;
import fr.foodlyshare.foodlyshare.dto.ingredient.IngredientResponseDTO;
import fr.foodlyshare.foodlyshare.dto.ingredient.UpdateIngredientDTO;
import fr.foodlyshare.foodlyshare.model.Ingredient;
import fr.foodlyshare.foodlyshare.service.IngredientService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/ingredient")
public class IngredientController {

    private final IngredientService ingredientService;

    public IngredientController(IngredientService ingredientService) {
        this.ingredientService = ingredientService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @PostMapping("/create") //OK
    public ResponseEntity<IngredientResponseDTO> createIngredient (@Valid @RequestBody CreateIngredientDTO createIngredientDTO) {
        Ingredient ingredient = ingredientService.createIngredient(createIngredientDTO);
        IngredientResponseDTO response = IngredientResponseDTO.fromIngredient(ingredient);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @PutMapping("/update/{id}")
    public ResponseEntity<IngredientResponseDTO> updateIngredient (@PathVariable Long id, @Valid @RequestBody UpdateIngredientDTO updateIngredientDTO) {
        Ingredient ingredient = ingredientService.updateIngredient(id, updateIngredientDTO);
        IngredientResponseDTO response = IngredientResponseDTO.fromIngredient(ingredient);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/{id}")
    @Transactional //OK
    public ResponseEntity<IngredientResponseDTO> findIngredientById (@PathVariable Long id) {
        Ingredient ingredient = ingredientService.findIngredientById(id);
        IngredientResponseDTO response = IngredientResponseDTO.fromIngredient(ingredient);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/search/name")
    @Transactional
    public ResponseEntity<IngredientResponseDTO> findIngredientByName (@RequestParam String name) {
        Ingredient ingredient = ingredientService.findIngredientByName(name);
        IngredientResponseDTO response = IngredientResponseDTO.fromIngredient(ingredient);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/all") // Ok
    @Transactional
    public ResponseEntity<List<IngredientResponseDTO>> getAllIngredient() {
        List<Ingredient> categories = ingredientService.getAllIngredients();
        List<IngredientResponseDTO> response = categories.stream()
            .map(IngredientResponseDTO::fromIngredient)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteingredient (@PathVariable Long id) {
        ingredientService.deleteIngredient(id);
        return ResponseEntity.status(HttpStatus.OK).body("ingredient deleted successfully");
    }

}
