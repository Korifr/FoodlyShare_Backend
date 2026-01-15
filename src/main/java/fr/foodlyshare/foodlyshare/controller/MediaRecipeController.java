package fr.foodlyshare.foodlyshare.controller;

import fr.foodlyshare.foodlyshare.dto.mediaRecipe.MediaRecipeResponseDTO;
import fr.foodlyshare.foodlyshare.dto.mediaRecipe.CreateMediaRecipeDTO;
import fr.foodlyshare.foodlyshare.dto.mediaRecipe.UpdateMediaRecipeDTO;
import fr.foodlyshare.foodlyshare.dto.step.StepResponseDTO;
import fr.foodlyshare.foodlyshare.model.MediaRecipe;
import fr.foodlyshare.foodlyshare.model.Step;
import fr.foodlyshare.foodlyshare.service.MediaRecipeService;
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
@RequestMapping("api/v1/mediarecipe")
public class MediaRecipeController {

    private final MediaRecipeService mediaRecipeService;

    public MediaRecipeController(MediaRecipeService mediaRecipeService) {
        this.mediaRecipeService = mediaRecipeService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @PostMapping("/create/{recipeId}") //OK
    public ResponseEntity<MediaRecipeResponseDTO> createmediaRecipe (@PathVariable Long recipeId, @Valid @RequestBody CreateMediaRecipeDTO createMediaRecipeDTO) {
        MediaRecipe mediaRecipe = mediaRecipeService.createMediaRecipe(recipeId, createMediaRecipeDTO);
        MediaRecipeResponseDTO response = MediaRecipeResponseDTO.fromMediaRecipe(mediaRecipe);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @PutMapping("/update/{id}/{recipeId}")
    public ResponseEntity<MediaRecipeResponseDTO> updateMediaRecipe (@PathVariable Long id, @PathVariable Long recipeId, @Valid @RequestBody UpdateMediaRecipeDTO updateMediaRecipeDTO) {
        MediaRecipe mediaRecipe = mediaRecipeService.updateMediaRecipe(id, recipeId, updateMediaRecipeDTO);
        MediaRecipeResponseDTO response = MediaRecipeResponseDTO.fromMediaRecipe(mediaRecipe);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/{id}")
    @Transactional //OK
    public ResponseEntity<MediaRecipeResponseDTO> findMediaRecipeById (@PathVariable Long id) {
        MediaRecipe mediaRecipe = mediaRecipeService.findMediaRecipeById(id);
        MediaRecipeResponseDTO response = MediaRecipeResponseDTO.fromMediaRecipe(mediaRecipe);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/all/recipe/{recipeId}")
    @Transactional //OK
    public ResponseEntity<List<MediaRecipeResponseDTO>> findMediaRecipeByRecipeId (@PathVariable Long recipeId) {
        List<MediaRecipe> mediaRecipes = mediaRecipeService.getAllMediaRecipesByRecipe(recipeId);
        List<MediaRecipeResponseDTO> response = mediaRecipes.stream()
            .map(MediaRecipeResponseDTO::fromMediaRecipe)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/search/name")
    @Transactional
    public ResponseEntity<List<MediaRecipeResponseDTO>> findMediaRecipeByName (@RequestParam String name) {
        List<MediaRecipe> mediaRecipe = mediaRecipeService.findMediaRecipeByName(name);
        List<MediaRecipeResponseDTO> response = mediaRecipe.stream()
            .map(MediaRecipeResponseDTO::fromMediaRecipe)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/all") // Ok
    @Transactional
    public ResponseEntity<List<MediaRecipeResponseDTO>> getAllCategories() {
        List<MediaRecipe> mediaRecipe = mediaRecipeService.getAllMediaRecipes();
        List<MediaRecipeResponseDTO> response = mediaRecipe.stream()
            .map(MediaRecipeResponseDTO::fromMediaRecipe)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @Transactional
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMediaRecipe (@PathVariable Long id) {
        mediaRecipeService.deleteMediaRecipe(id);
        return ResponseEntity.status(HttpStatus.OK).body("MediaRecipe deleted successfully");
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @Transactional
    @PatchMapping("/restore/{id}")
    public ResponseEntity<MediaRecipeResponseDTO> restoreMediaRecipe(@PathVariable Long id) {
        Optional<MediaRecipe> restoredMediarecipeOptional = mediaRecipeService.restoreMediaRecipe(id);
        MediaRecipe restoredMediarecipe = restoredMediarecipeOptional.get();
        MediaRecipeResponseDTO response = MediaRecipeResponseDTO.fromMediaRecipe(restoredMediarecipe);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
