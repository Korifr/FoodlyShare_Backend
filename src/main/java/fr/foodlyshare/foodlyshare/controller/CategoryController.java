package fr.foodlyshare.foodlyshare.controller;

import fr.foodlyshare.foodlyshare.dto.category.CategoryResponseDTO;
import fr.foodlyshare.foodlyshare.dto.category.CreateCategoryDTO;
import fr.foodlyshare.foodlyshare.dto.category.UpdateCategoryDTO;
import fr.foodlyshare.foodlyshare.dto.recipe.RecipeResponseDTO;
import fr.foodlyshare.foodlyshare.model.Category;
import fr.foodlyshare.foodlyshare.model.Recipe;
import fr.foodlyshare.foodlyshare.service.CategoryService;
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
@RequestMapping("api/v1/category")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @PostMapping("/create")
    public ResponseEntity<CategoryResponseDTO> createCategory (@Valid @RequestBody CreateCategoryDTO createCategoryDTO) {
        Category category = categoryService.createCategory(createCategoryDTO);
        CategoryResponseDTO response = CategoryResponseDTO.fromCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @PutMapping("/update/{id}")
    public ResponseEntity<CategoryResponseDTO> updateCategory (@PathVariable Long id, @Valid @RequestBody UpdateCategoryDTO updateCategoryDTO) {
        Category category = categoryService.updateCategory(id, updateCategoryDTO);
        CategoryResponseDTO response = CategoryResponseDTO.fromCategory(category);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/{id}")
    @Transactional //OK
    public ResponseEntity<CategoryResponseDTO> findCategoryById (@PathVariable Long id) {
        Category category = categoryService.findCategoryById(id);
        CategoryResponseDTO response = CategoryResponseDTO.fromCategory(category);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/search/name")
    @Transactional
    public ResponseEntity<CategoryResponseDTO> findCategoryByName (@RequestParam String name) {
        Category category = categoryService.findCategoryByName(name);
        CategoryResponseDTO response = CategoryResponseDTO.fromCategory(category);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR', 'ROLE_USER') and isAuthenticated()")
    @GetMapping("/all") // Ok
    @Transactional
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
        List<Category> categories = categoryService.getAllCategories();
        List<CategoryResponseDTO> response = categories.stream()
            .map(CategoryResponseDTO::fromCategory)
            .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MODERATOR') and isAuthenticated()")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCategory (@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.status(HttpStatus.OK).body("Category deleted successfully");
    }

}
