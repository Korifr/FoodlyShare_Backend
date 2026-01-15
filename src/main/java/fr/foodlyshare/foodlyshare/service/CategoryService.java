package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.contract.apiInterface.ICategoryService;
import fr.foodlyshare.foodlyshare.dto.category.CreateCategoryDTO;
import fr.foodlyshare.foodlyshare.dto.category.UpdateCategoryDTO;
import fr.foodlyshare.foodlyshare.dto.recipe.UpdateRecipeDTO;
import fr.foodlyshare.foodlyshare.exception.ErrorGlobal;
import fr.foodlyshare.foodlyshare.exception.category.CategoryNotFoundException;
import fr.foodlyshare.foodlyshare.exception.category.CategoryValidationException;
import fr.foodlyshare.foodlyshare.exception.recipe.RecipeNotFoundException;
import fr.foodlyshare.foodlyshare.model.*;
import fr.foodlyshare.foodlyshare.repository.*;
import jakarta.transaction.Transactional;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class CategoryService implements ICategoryService {

    private final RecipeRepository recipeRepository;
    private final CategoryRepository categoryRepository;

    public CategoryService(RecipeRepository recipeRepository, CategoryRepository categoryRepository) {
        this.recipeRepository = recipeRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category createCategory(CreateCategoryDTO createCategoryDTO) {

        categoryRepository.findByName(createCategoryDTO.name())
            .ifPresent(category -> {
                throw new CategoryValidationException("Catégorie déjà créée");
            });

        Category category = new Category()
            .setName(createCategoryDTO.name())
            .setDescription(createCategoryDTO.description());

        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(Long id, UpdateCategoryDTO updateCategoryDTO) {

        Category existingCategory = categoryRepository.findById(id).orElseThrow(() -> new CategoryNotFoundException("Category not found"));

        if (updateCategoryDTO.name() != null && !updateCategoryDTO.name().equals(existingCategory.getName())) existingCategory.setName(updateCategoryDTO.name() != null ? updateCategoryDTO.name() : existingCategory.getName());

        if (updateCategoryDTO.description() != null && !updateCategoryDTO.description().equals(existingCategory.getDescription())) existingCategory.setDescription(updateCategoryDTO.description() != null ? updateCategoryDTO.description() : existingCategory.getDescription());

        return categoryRepository.save(existingCategory);
    } //OK

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    } //OK


    @Override
    public Optional<Category> getCategoryById(Long id) {

        return categoryRepository.findById(id);
    } //OK


    public Category findCategoryById(Long id) {
        return getCategoryById(id)
            .orElseThrow(() -> new CategoryNotFoundException("Categorie non trouvé avec l'ID : " + id));
    } //OK


    @Override
    public Optional<Category> getCategoryByName(String name) {
        return categoryRepository.findByName(name);
    }


    public Category findCategoryByName(String name) {
        return getCategoryByName(name)
            .orElseThrow(() -> new CategoryNotFoundException("Categorie non trouvé : " + name));
    }

    @Transactional
    @Override
    public Optional<Category> deleteCategory(Long id) {

        Category existingCategory = categoryRepository.findById(id)
            .orElseThrow(() -> new CategoryNotFoundException("Category not found"));

        categoryRepository.delete(existingCategory);

        return Optional.of(existingCategory);
    } //OK

}
