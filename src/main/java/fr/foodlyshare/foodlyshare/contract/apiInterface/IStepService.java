package fr.foodlyshare.foodlyshare.contract.apiInterface;

import fr.foodlyshare.foodlyshare.dto.step.CreateStepDTO;
import fr.foodlyshare.foodlyshare.dto.step.UpdateStepDTO;
import fr.foodlyshare.foodlyshare.model.Step;

import java.util.List;
import java.util.Optional;

/**
 * The interface Category service.
 */
public interface IStepService {


    Step createStep(Long recipeId, CreateStepDTO createStepDTO);

    List<Step> getAllSteps();

    Optional<Step> getStepById(Long id);

    List<Step> getStepByName(String name);

    Step updateStep(Long recipeId, Long id, UpdateStepDTO updateStepDTO);

    Optional<Step> deleteStep(Long id);

    List<Step> getAllStepsByRecipe(Long recipeId);
}
