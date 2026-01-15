package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.contract.apiInterface.IStepService;
import fr.foodlyshare.foodlyshare.dto.step.CreateStepDTO;
import fr.foodlyshare.foodlyshare.dto.step.UpdateStepDTO;
import fr.foodlyshare.foodlyshare.exception.category.CategoryNotFoundException;
import fr.foodlyshare.foodlyshare.exception.step.StepNotFoundException;
import fr.foodlyshare.foodlyshare.exception.step.StepValidationException;
import fr.foodlyshare.foodlyshare.exception.recipe.RecipeNotFoundException;
import fr.foodlyshare.foodlyshare.model.Step;
import fr.foodlyshare.foodlyshare.model.Recipe;
import fr.foodlyshare.foodlyshare.repository.StepRepository;
import fr.foodlyshare.foodlyshare.repository.RecipeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StepService implements IStepService {

    private final RecipeRepository recipeRepository;
    private final StepRepository stepRepository;

    public StepService(RecipeRepository recipeRepository, StepRepository stepRepository) {
        this.recipeRepository = recipeRepository;
        this.stepRepository = stepRepository;
    }

    @Override
    public Step createStep(Long recipeId, CreateStepDTO createStepDTO) {
        Recipe existingRecipe = recipeRepository.findById(recipeId).orElseThrow(() -> new RecipeNotFoundException("Recipe not found"));

        Step step = new Step()
            .setName(createStepDTO.name())
            .setDescription(createStepDTO.description())
            .setRecipe(recipeRepository.findById(recipeId).orElseThrow(() -> new CategoryNotFoundException("Recipe not found")));

        return stepRepository.save(step);
    } //OK

    @Override
    public Step updateStep(Long id, Long recipeId, UpdateStepDTO updateStepDTO) {

        Step existingStep = stepRepository.findById(id).orElseThrow(() -> new StepNotFoundException("Step not found"));

        Recipe existingRecipe = recipeRepository.findById(recipeId).orElseThrow(() -> new RecipeNotFoundException("Recipe not found"));

        if (!existingStep.getRecipe().getId().equals(existingRecipe.getId())) throw new StepValidationException("Step not found, recipe not found");

        if (updateStepDTO.name() != null && !updateStepDTO.name().equals(existingStep.getName())) existingStep.setName(updateStepDTO.name() != null ? updateStepDTO.name() : existingStep.getName());

        if (updateStepDTO.description() != null && !updateStepDTO.description().equals(existingStep.getDescription())) existingStep.setDescription(updateStepDTO.description() != null ? updateStepDTO.description() : existingStep.getDescription());

        return stepRepository.save(existingStep);
    } //OK

    @Override
    public List<Step> getAllSteps() {
        return stepRepository.findAll();
    } //OK


    @Override
    public Optional<Step> getStepById(Long id) {

        return stepRepository.findById(id);
    } //OK


    public Step findStepById(Long id) {
        return getStepById(id)
            .orElseThrow(() -> new StepNotFoundException("Step non trouvé avec l'ID : " + id));
    } //OK


    @Override
    public List<Step> getStepByName(String name) {
        return stepRepository.findByName(name);
    }


    public List<Step> findStepByName(String name) {
        List<Step> steps = getStepByName(name);

        if (steps.isEmpty()) {
            throw new StepNotFoundException("Aucun média trouvé pour le nom : " + name);
        }

        return steps;
    }

    @Override
    public List<Step> getAllStepsByRecipe(Long recipeId) {
        List<Step> steps = stepRepository.findAllByRecipeId(recipeId);

        if (steps.isEmpty()) {
            throw new StepNotFoundException("Aucun média trouvé pour la recette : " + recipeId);
        }

        return steps;
    }

    @Transactional
    @Override
    public Optional<Step> deleteStep(Long id) {

        Step existingStep = stepRepository.findById(id)
            .orElseThrow(() -> new StepNotFoundException("Step not found"));

        stepRepository.delete(existingStep);

        return Optional.of(existingStep);
    } //OK

    @Transactional
    public Optional<Step> restoreStep(Long id) {

        Step existingStep = stepRepository.findByIdIncludingDeleted(id)
            .orElseThrow(() -> new StepNotFoundException("Step not found"));

        existingStep.setDeleteAt(null);

        return Optional.of(existingStep);
    }

}
