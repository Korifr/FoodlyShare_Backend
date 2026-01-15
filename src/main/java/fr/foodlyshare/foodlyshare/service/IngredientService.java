package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.contract.apiInterface.ICategoryService;
import fr.foodlyshare.foodlyshare.contract.apiInterface.IIngredientService;
import fr.foodlyshare.foodlyshare.dto.category.CreateCategoryDTO;
import fr.foodlyshare.foodlyshare.dto.category.UpdateCategoryDTO;
import fr.foodlyshare.foodlyshare.dto.ingredient.CreateIngredientDTO;
import fr.foodlyshare.foodlyshare.dto.ingredient.UpdateIngredientDTO;
import fr.foodlyshare.foodlyshare.exception.ErrorGlobal;
import fr.foodlyshare.foodlyshare.exception.category.CategoryNotFoundException;
import fr.foodlyshare.foodlyshare.exception.category.CategoryValidationException;
import fr.foodlyshare.foodlyshare.exception.ingredient.IngredientNotFoundException;
import fr.foodlyshare.foodlyshare.exception.ingredient.IngredientValidationException;
import fr.foodlyshare.foodlyshare.model.Category;
import fr.foodlyshare.foodlyshare.model.Ingredient;
import fr.foodlyshare.foodlyshare.model.MeasuringUnit;
import fr.foodlyshare.foodlyshare.repository.CategoryRepository;
import fr.foodlyshare.foodlyshare.repository.IngredientRepository;
import fr.foodlyshare.foodlyshare.repository.MeasuringUnitRepository;
import fr.foodlyshare.foodlyshare.repository.RecipeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Transactional
public class IngredientService implements IIngredientService {

    private final RecipeRepository recipeRepository;
    private final IngredientRepository ingredientRepository;
    private final MeasuringUnitRepository measuringUnitRepository;

    public IngredientService(RecipeRepository recipeRepository, IngredientRepository ingredientRepository, MeasuringUnitRepository measuringUnitRepository) {
        this.recipeRepository = recipeRepository;
        this.ingredientRepository = ingredientRepository;
        this.measuringUnitRepository = measuringUnitRepository;
    }

    @Override
    public Ingredient createIngredient(CreateIngredientDTO createIngredientDTO) {
        List<String> errors = new ArrayList<>();

        ingredientRepository.findByName(createIngredientDTO.name())
            .ifPresent(ingredient -> {
                throw new IngredientValidationException("Ingredient déjà créée");
            });

        Ingredient ingredient = new Ingredient()
            .setName(createIngredientDTO.name())
            .setDescription(createIngredientDTO.description());

        //Ajouter les unités de mesure
        Set<MeasuringUnit> measuringUnits = new HashSet<>(measuringUnitRepository.findAllById(createIngredientDTO.measuringUnitId()));
        if (createIngredientDTO.measuringUnitId().isEmpty() || measuringUnits.isEmpty()) {
            errors.add("Unité de mesure non trouvée");
        } else {
            ingredient.setMeasuringUnits(measuringUnits);
        }

        if (!errors.isEmpty()) {
            throw new ErrorGlobal("Les erreurs suivantes sont survenues : " + String.join(", ", errors));
        }

        return ingredientRepository.save(ingredient);
    } //OK

    @Override
    public Ingredient updateIngredient(Long id, UpdateIngredientDTO updateIngredientDTO) {

        List<String> errors = new ArrayList<>();

        Ingredient existingIngredient = ingredientRepository.findById(id).orElseThrow(() -> new IngredientNotFoundException("Ingredient not found"));

        if (updateIngredientDTO.name() != null && !updateIngredientDTO.name().equals(existingIngredient.getName())) existingIngredient.setName(updateIngredientDTO.name() != null ? updateIngredientDTO.name() : existingIngredient.getName());

        if (updateIngredientDTO.description() != null && !updateIngredientDTO.description().equals(existingIngredient.getDescription())) existingIngredient.setDescription(updateIngredientDTO.description() != null ? updateIngredientDTO.description() : existingIngredient.getDescription());

        //Modification des unités de mesure
        if (updateIngredientDTO.measuringUnitId() != null && !updateIngredientDTO.measuringUnitId().isEmpty()) {
            Set<MeasuringUnit> measuringUnits = new HashSet<>(measuringUnitRepository.findAllById(updateIngredientDTO.measuringUnitId()));

            if (measuringUnits.isEmpty()) {
                errors.add("Unité de mesure non trouvée");
            } else {
                existingIngredient.setMeasuringUnits(measuringUnits);
            }
        }

        if (!errors.isEmpty()) {
            throw new ErrorGlobal("Les erreurs suivantes sont survenues : " + String.join(", ", errors));
        }

        return ingredientRepository.save(existingIngredient);
    } //OK

    @Override
    public List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAll();
    } //OK


    @Override
    public Optional<Ingredient> getIngredientById(Long id) {

        return ingredientRepository.findById(id);
    } //OK


    public Ingredient findIngredientById(Long id) {
        return getIngredientById(id)
            .orElseThrow(() -> new IngredientNotFoundException("Ingredient non trouvé avec l'ID : " + id));
    } //OK


    @Override
    public Optional<Ingredient> getIngredientByName(String name) {
        return ingredientRepository.findByName(name);
    }


    public Ingredient findIngredientByName(String name) {
        return getIngredientByName(name)
            .orElseThrow(() -> new CategoryNotFoundException("Ingredient non trouvé : " + name));
    }

    @Transactional
    @Override
    public Optional<Ingredient> deleteIngredient(Long id) {

        Ingredient existingIngredient = ingredientRepository.findById(id)
            .orElseThrow(() -> new IngredientNotFoundException("Ingredient not found"));

        ingredientRepository.delete(existingIngredient);

        return Optional.of(existingIngredient);
    } //OK

}
