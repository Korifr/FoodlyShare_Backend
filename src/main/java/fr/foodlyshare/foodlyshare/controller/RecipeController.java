package fr.foodlyshare.foodlyshare.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import fr.foodlyshare.foodlyshare.dto.recipe.CreateRecipeDTO;
import fr.foodlyshare.foodlyshare.dto.recipe.RecipeResponseDTO;
import fr.foodlyshare.foodlyshare.dto.recipe.UpdateRecipeDTO;
import fr.foodlyshare.foodlyshare.model.Recipe;
import fr.foodlyshare.foodlyshare.service.RecipeService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;



@RestController
@RequestMapping("api/v1/recipe")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @PostMapping(value = "/create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<RecipeResponseDTO> createRecipe(
        @RequestPart("recipe") @Valid CreateRecipeDTO createRecipeDTO,
        @RequestPart(value = "mediaFiles", required = false) List<MultipartFile> mediaFiles
    ) {
        System.out.println("CreateRecipeDTO : " + createRecipeDTO);
        System.out.println("Nb fichiers reçus : " + (mediaFiles == null ? 0 : mediaFiles.size()));
        Recipe recipe = recipeService.createRecipe(createRecipeDTO, mediaFiles);
        RecipeResponseDTO response = RecipeResponseDTO.fromRecipe(recipe);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @PutMapping("/update/{id}")
    public ResponseEntity<RecipeResponseDTO> updateRecipe (@PathVariable Long id, @Valid @RequestBody UpdateRecipeDTO updateRecipeDTO) {
        // Log du DTO complet avant traitement
        ObjectMapper mapper = new ObjectMapper();
        try {
            String jsonInput = mapper.writeValueAsString(updateRecipeDTO);
            System.out.println("JSON reçu : " + jsonInput);
        } catch (Exception e) {
            // Gestion de l'erreur de sérialisation
        }
        Recipe recipe = recipeService.updateRecipe(id, updateRecipeDTO);
        RecipeResponseDTO response = RecipeResponseDTO.fromRecipe(recipe);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/{id}")
    @Transactional //OK
    public ResponseEntity<RecipeResponseDTO> findRecipeById (@PathVariable Long id) {
        Recipe recipe = recipeService.findRecipeById(id);
        RecipeResponseDTO response = RecipeResponseDTO.fromRecipe(recipe);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/name")
    @Transactional
    public ResponseEntity<List<RecipeResponseDTO>> findRecipeByName (@RequestParam String name) {
        List<Recipe> recipe = recipeService.findRecipeByName(name);
        List<RecipeResponseDTO> response = recipe.stream()
            .map(RecipeResponseDTO::fromRecipe)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/all") // Ok
    @Transactional
    public ResponseEntity<List<RecipeResponseDTO>> getAllRecipes() {
        List<Recipe> recipes = recipeService.getAllRecipes();
        List<RecipeResponseDTO> response = recipes.stream()
            .map(RecipeResponseDTO::fromRecipe)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/user/{userId}")
    @Transactional //OK
    public ResponseEntity<List<RecipeResponseDTO>> findRecipeByUserId (@PathVariable Long userId) {
        List<Recipe> recipes = recipeService.getRecipeByUserId(userId);
        List<RecipeResponseDTO> response = recipes.stream()
            .map(RecipeResponseDTO::fromRecipe)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/category/{categoryId}")
    @Transactional //OK
    public ResponseEntity<List<RecipeResponseDTO>> findRecipeByCategoryId (@PathVariable Long categoryId) {
        List<Recipe> recipes = recipeService.getRecipeByCategoryId(categoryId);
        List<RecipeResponseDTO> response = recipes.stream()
            .map(RecipeResponseDTO::fromRecipe)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/ingredient/{ingredientId}")
    @Transactional //OK
    public ResponseEntity<List<RecipeResponseDTO>> findRecipeByIngredientId (@PathVariable Long ingredientId) {
        List<Recipe> recipes = recipeService.getRecipeByIngredientId(ingredientId);
        List<RecipeResponseDTO> response = recipes.stream()
            .map(RecipeResponseDTO::fromRecipe)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/country/{countryId}")
    @Transactional //OK
    public ResponseEntity<List<RecipeResponseDTO>> findRecipeByCountryId (@PathVariable Long countryId) {
        List<Recipe> recipes = recipeService.getRecipeByCountryId(countryId);
        List<RecipeResponseDTO> response = recipes.stream()
            .map(RecipeResponseDTO::fromRecipe)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

//    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/tag")
    @Transactional //OK
    public ResponseEntity<List<RecipeResponseDTO>> findRecipeByTagId (@RequestParam List<Long> tagId) {
        List<Recipe> recipes = recipeService.getRecipeByTagId(tagId);
        List<RecipeResponseDTO> response = recipes.stream()
            .map(RecipeResponseDTO::fromRecipe)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteRecipe (@PathVariable Long id) {
        recipeService.deleteRecipe(id);
        return ResponseEntity.status(HttpStatus.OK).body("Recipe deleted successfully");
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @PatchMapping("/restore/{id}")
    @Transactional
    public ResponseEntity<RecipeResponseDTO> restoreRecipe(@PathVariable Long id) {
        Optional<Recipe> restoredRecipeOptional = recipeService.restoreRecipe(id);
        Recipe restoredRecipe = restoredRecipeOptional.get();
        RecipeResponseDTO response = RecipeResponseDTO.fromRecipe(restoredRecipe);

        if (restoredRecipeOptional.isPresent()) {

            return ResponseEntity.status(HttpStatus.OK).body(response);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PatchMapping("/{id}/activate")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    public ResponseEntity<RecipeResponseDTO> activateRecipe(@PathVariable Long id, @RequestParam boolean isActive) {
        Recipe recipe = recipeService.setRecipeIsActive(id, isActive);
        RecipeResponseDTO response = RecipeResponseDTO.fromRecipe(recipe);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/admin/all")
    @Transactional
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_MODERATOR') and isAuthenticated()")
    public ResponseEntity<List<RecipeResponseDTO>> getAllRecipesAdmin() {
        List<Recipe> recipes = recipeService.findAllRecipesIncludingInactive();

        List<RecipeResponseDTO> response = recipes.stream()
            .map(RecipeResponseDTO::fromRecipe)
            .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }
}
