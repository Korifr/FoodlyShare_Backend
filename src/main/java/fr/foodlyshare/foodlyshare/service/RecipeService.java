package fr.foodlyshare.foodlyshare.service;

import fr.foodlyshare.foodlyshare.contract.apiInterface.IRecipeService;
import fr.foodlyshare.foodlyshare.dto.mediaRecipe.CreateMediaRecipeDTO;
import fr.foodlyshare.foodlyshare.dto.recipe.CreateRecipeDTO;
import fr.foodlyshare.foodlyshare.dto.recipe.UpdateRecipeDTO;
import fr.foodlyshare.foodlyshare.exception.ErrorGlobal;
import fr.foodlyshare.foodlyshare.exception.recipe.RecipeNotFoundException;
import fr.foodlyshare.foodlyshare.exception.user.UserNotFoundException;
import fr.foodlyshare.foodlyshare.model.*;
import fr.foodlyshare.foodlyshare.repository.*;
import fr.foodlyshare.foodlyshare.service.security.AuthenticationService;
import jakarta.transaction.Transactional;
import org.hibernate.Hibernate;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
@Transactional
public class RecipeService implements IRecipeService {

    private final RecipeRepository recipeRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final CountryRepository countryRepository;
    private final IngredientRepository ingredientRepository;
    private final MediaRecipeRepository mediaRecipeRepository;
    private final StepRepository stepRepository;
    private final TagRepository tagRepository;

    public RecipeService(RecipeRepository recipeRepository, UserRepository userRepository, CategoryRepository categoryRepository, CountryRepository countryRepository, IngredientRepository ingredientRepository, MediaRecipeRepository mediaRecipeRepository, StepRepository stepRepository, TagRepository tagRepository) {
        this.recipeRepository = recipeRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.countryRepository = countryRepository;
        this.ingredientRepository = ingredientRepository;
        this.mediaRecipeRepository = mediaRecipeRepository;
        this.stepRepository = stepRepository;
        this.tagRepository = tagRepository;
    }

    private String[] saveFileAndGetPaths(MultipartFile file) throws IOException {
        String uploadDir = "uploads/recipes"; // Exemple de dossier relatif à ton projet
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        String mediaPath = "/uploads/recipes/" + fileName;
        String fullPath = filePath.toAbsolutePath().toString();

        return new String[] { fullPath, mediaPath }; // URL que ton front pourra utiliser pour afficher l'image
    }



    @Override
    public Recipe createRecipe(CreateRecipeDTO createRecipeDTO, List<MultipartFile> mediaFiles) {

        List<String> errors = new ArrayList<>();

        // Récupérer l'utilisateur connecté
        String currentUsername = AuthenticationService.getCurrentUsername();

        // Récupérer l'utilisateur associé au userId fourni dans la requête
        User user = userRepository.findById(createRecipeDTO.userId())
            .orElseThrow(() -> new UserNotFoundException("User not found"));

        // Vérifier si l'utilisateur connecté correspond à celui de la requête
        if (!user.getUsername().equals(currentUsername)) {
            throw new AccessDeniedException("Vous ne pouvez créer des recettes que pour votre propre compte.");
        }

        Recipe recipe = new Recipe()
            .setName(createRecipeDTO.name())
            .setDescription(createRecipeDTO.description())
            .setQuantityPortion(createRecipeDTO.quantityPortion())
            .setPreparationTime(createRecipeDTO.preparationTime())
            .setCookingTime(createRecipeDTO.cookingTime())
            .setUser(user);

        //Ajouter les categories
        Set<Category> categories = new HashSet<>(categoryRepository.findAllById(createRecipeDTO.categoryId()));
        if (createRecipeDTO.categoryId().isEmpty() || categories.isEmpty()) {
            errors.add("Catégorie non trouvée");
        } else {
            recipe.setCategories(categories);
        }

        //Ajouter les ingredients
        Set<Ingredient> ingredients = new HashSet<>(ingredientRepository.findAllById(createRecipeDTO.ingredientId()));
        if (createRecipeDTO.ingredientId().isEmpty() || ingredients.isEmpty()) {
            errors.add("Ingrédient non trouvé");
        } else {
            recipe.setIngredients(ingredients);
        }

        //Ajouter le pays
        Country country = countryRepository.findById(createRecipeDTO.countryId()).orElse(null);
        if (country == null) {
            errors.add("Pays non trouvé");
        } else {
            recipe.setCountries(country);
        }

        //Ajouter les tags
        Set<Tag> tags = new HashSet<>(tagRepository.findAllById(createRecipeDTO.tagId()));
        if (createRecipeDTO.tagId().isEmpty() || tags.isEmpty()) {
            errors.add("Tag non trouvé");
        } else {
            recipe.setTags(tags);
        }

        //Ajouter les medias
        List<MediaRecipe> mediaRecipes = IntStream.range(0, createRecipeDTO.mediaRecipes().size())
            .mapToObj(i -> {
                CreateMediaRecipeDTO dto = createRecipeDTO.mediaRecipes().get(i);
                String mediaPath = null;
                String cloudPath = null; //Valeur par défaut

                if (mediaFiles != null && i < mediaFiles.size() && !mediaFiles.get(i).isEmpty()) {
                    try {
                        String[] paths = saveFileAndGetPaths(mediaFiles.get(i));
                        mediaPath = paths[0]; // Chemin local absolu (pour toi ou pour debug)
                        cloudPath = paths[1]; // URL publique à retourner au front
                    } catch (IOException e) {
                        throw new RuntimeException("Erreur d'enregistrement du fichier", e);
                    }
                }
                return new MediaRecipe(dto.name(), dto.description(), mediaPath, cloudPath, recipe);
            })
            .collect(Collectors.toList());
        recipe.setMediaRecipe(mediaRecipes);

        //Ajouter les étapes
        List<Step> steps = createRecipeDTO.steps().stream()
            .map(dto -> {
                Step step = new Step(dto.name(), dto.description(), recipe);
                step.setRecipe(recipe);
                return step;
            })
            .collect(Collectors.toList());
        recipe.setStep(steps);


        if (!errors.isEmpty()) {
            throw new ErrorGlobal("Les erreurs suivantes sont survenues : " + String.join(", ", errors));
        }

        return recipeRepository.save(recipe);
    } //OK

    @Override
    public Recipe updateRecipe(Long id, UpdateRecipeDTO updateRecipeDTO) {
        // Log initial
        System.out.println("=== DEBUT DE LA MISE A JOUR DE LA RECETTE ===");
        System.out.println("ID de la recette : " + id);
        System.out.println("DTO reçu : " + updateRecipeDTO); //ok je récupère

        List<String> errors = new ArrayList<>();

        Recipe existingRecipe = recipeRepository.findById(id).orElseThrow(() -> new RecipeNotFoundException("Recipe not found"));
        System.out.println("Recette existante récupérée : " + existingRecipe.getName()); // ok je récupère

        if (updateRecipeDTO.name() != null && !updateRecipeDTO.name().equals(existingRecipe.getName())) existingRecipe.setName(updateRecipeDTO.name() != null ? updateRecipeDTO.name() : existingRecipe.getName());

        if (updateRecipeDTO.description() != null && !updateRecipeDTO.description().equals(existingRecipe.getDescription())) existingRecipe.setDescription(updateRecipeDTO.description() != null ? updateRecipeDTO.description() : existingRecipe.getDescription());

        if (updateRecipeDTO.quantityPortion() != null && updateRecipeDTO.quantityPortion() != existingRecipe.getQuantityPortion()) existingRecipe.setQuantityPortion(updateRecipeDTO.quantityPortion() != null ? updateRecipeDTO.quantityPortion() : existingRecipe.getQuantityPortion());

        if (updateRecipeDTO.preparationTime() != null && updateRecipeDTO.preparationTime() != existingRecipe.getPreparationTime()) existingRecipe.setPreparationTime(updateRecipeDTO.preparationTime() != null ? updateRecipeDTO.preparationTime() : existingRecipe.getPreparationTime());

        if (updateRecipeDTO.cookingTime() != null && updateRecipeDTO.cookingTime() != existingRecipe.getCookingTime()) existingRecipe.setCookingTime(updateRecipeDTO.cookingTime() != null ? updateRecipeDTO.cookingTime() : existingRecipe.getCookingTime());

        //Modification des categories
        if (updateRecipeDTO.categoryId() != null && !updateRecipeDTO.categoryId().isEmpty()) {
            Set<Category> categories = new HashSet<>(categoryRepository.findAllById(updateRecipeDTO.categoryId()));

            if (categories.isEmpty()) {
                errors.add("Catégorie non trouvée");
            } else {
                existingRecipe.setCategories(categories);
            }
        }

        //Modification des ingredients
        if (updateRecipeDTO.ingredientId() != null && !updateRecipeDTO.ingredientId().isEmpty()) {
            Set<Ingredient> ingredients = new HashSet<>(ingredientRepository.findAllById(updateRecipeDTO.ingredientId()));

            if (ingredients.isEmpty()) {
                errors.add("Ingrédient non trouvée");
            } else {
                existingRecipe.setIngredients(ingredients);
            }
        }

        //Modification des pays
        Country existingCountry = countryRepository.findById(updateRecipeDTO.countryId()).orElse(null);
        if (existingCountry == null) {
            errors.add("Pays non trouvée");
        } else {
            existingRecipe.setCountries(existingCountry);
        }

        //Modification des tags
        if (updateRecipeDTO.tagId() != null && !updateRecipeDTO.tagId().isEmpty()) {
            Set<Tag> tags = new HashSet<>(tagRepository.findAllById(updateRecipeDTO.tagId()));

            if (tags.isEmpty()) {
                errors.add("Catégorie non trouvée");
            } else {
                existingRecipe.setTags(tags);
            }
        }

        //Modification des médias
        if (updateRecipeDTO.mediaRecipes() != null && !updateRecipeDTO.mediaRecipes().isEmpty()) {
            // Log avant le traitement
            System.out.println("Médias à mettre à jour : " + updateRecipeDTO.mediaRecipes().size());
            updateRecipeDTO.mediaRecipes().forEach(media -> {
                System.out.println("DEBUG - Média avant traitement:"); // ok je récupère
                System.out.println("Nom: " + media.name());
                System.out.println("Description: " + media.description());
                System.out.println("Description length: " + media.description().length());
                System.out.println("Description est-il null ? " + (media.description() == null));
                System.out.println("Description est-il blank ? " + media.description().isBlank());
                System.out.println("Picture: " + media.mediaPath()); // ok je récupère
            });
            List<MediaRecipe> existingMediaRecipe = existingRecipe.getMediaRecipe();
            System.out.println("Médias existants : " + existingMediaRecipe.size()); // ok je récupère

            List<MediaRecipe> mediaRecipes = updateRecipeDTO.mediaRecipes().stream()
                .map(dto -> {
                    MediaRecipe existingMedia = existingMediaRecipe.stream()
                        .filter(media -> media.getName().equals(dto.name()))
                        .findFirst()
                        .orElse(null);

                    if (existingMedia != null) {
                        // si le média existe on le met à jour
                        System.out.println("Média existant trouvé : " + existingMedia.getName()); // ok je récupère mais un seul
                        existingMedia.setDescription(dto.description());
                        existingMedia.setMediaPath(dto.mediaPath());
                        return existingMedia;
                    } else {
                        // si il n'existe pas on le créer
                        System.out.println("Création d'un nouveau média : " + dto.name() + dto.description()); // ok je récupère mais un seul
                        MediaRecipe newMedia = new MediaRecipe(dto.name(), dto.description(), dto.mediaPath(), dto.cloudPath(), existingRecipe);
                        newMedia.setRecipe(existingRecipe);
                        return  newMedia;
                    }
                })
                .collect(Collectors.toList());
            System.out.println("Nombre de médias après mise à jour : " + mediaRecipes.size()); // ok je récupère pour 2
            existingRecipe.setMediaRecipe(mediaRecipes);
        }

        //Modification des étapes
        if (updateRecipeDTO.steps() != null && !updateRecipeDTO.steps().isEmpty()) {
            List<Step> existingStepRecipe = existingRecipe.getStep();

            List<Step> steps = updateRecipeDTO.steps().stream()
                .map(dto -> {
                    Step existingStep = existingStepRecipe.stream()
                        .filter(media -> media.getName().equals(dto.name()))
                        .findFirst()
                        .orElse(null);

                    if (existingStep != null) {
                        // si le média existe on le met à jout
                        existingStep.setDescription(dto.description());
                        return existingStep;
                    } else {
                        // si il n'existe pas on le créer
                        Step newStep = new Step(dto.name(), dto.description(),existingRecipe);
                        newStep.setRecipe(existingRecipe);
                        return  newStep;
                    }
                })
                .collect(Collectors.toList());

            existingRecipe.setStep(steps);
        }


        // Regrouper les erreurs
        if (!errors.isEmpty()) {
            throw new ErrorGlobal("Les erreurs suivantes sont survenues : " + String.join(", ", errors));
        }

        if (updateRecipeDTO.mediaRecipes() != null) {
            System.out.println("Nombre de médias reçus : " + updateRecipeDTO.mediaRecipes().size());
            updateRecipeDTO.mediaRecipes().forEach(media -> {
                System.out.println("Média - Nom: " + media.name());
                System.out.println("Média - Description: " + media.description());
                System.out.println("Média - Picture: " + media.mediaPath());
            });
        }

        try {
            Recipe updatedRecipe = recipeRepository.save(existingRecipe);
            System.out.println("=== FIN DE LA MISE A JOUR DE LA RECETTE ===");
            System.out.println("Recette mise à jour : " + updatedRecipe.getName()); // ok je récupère
            return updatedRecipe;
        } catch (Exception e) {
            System.err.println("Erreur lors de la sauvegarde de la recette : " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    } //OK

    @Override
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll()
                .stream()
                .filter(Recipe::getIsActive)
                .collect(Collectors.toList());
    } //OK


    @Override
    public Optional<Recipe> getRecipeById(Long id) {
        return recipeRepository.findById(id)
                .filter(Recipe::getIsActive);
    } //OK


    public Recipe findRecipeById(Long id) {
        return getRecipeById(id)
            .orElseThrow(() -> new RecipeNotFoundException("Recette non trouvé avec l'ID : " + id));
    } //OK


    @Override
    public List<Recipe> getRecipeByName(String name) {
        return recipeRepository.findByName(name)
                .stream()
                .filter(Recipe::getIsActive)
                .collect(Collectors.toList());
    }


    public List<Recipe> findRecipeByName(String name) {
        List<Recipe> recipes = getRecipeByName(name);

        if (recipes.isEmpty()) {
            throw new RecipeNotFoundException("Aucune recette trouvée pour le nom : " + name);
        }

        return recipes;
    }

    public List<Recipe> getRecipeByUserId(Long userId) {
        List<Recipe> recipes = recipeRepository.findAllByUserId(userId)
                .stream()
                .filter(Recipe::getIsActive)
                .collect(Collectors.toList());

        if (recipes.isEmpty()) {
            throw new RecipeNotFoundException("Aucune recette trouvée pour l'utilisateur avec l'ID : " + userId);
        }

        return recipes;
    }

    public List<Recipe> getRecipeByCategoryId(Long categoryId) {
        List<Recipe> recipes = recipeRepository.findAllByCategoriesId(categoryId)
                .stream()
                .filter(Recipe::getIsActive)
                .collect(Collectors.toList());

        if (recipes.isEmpty()) {
            throw new RecipeNotFoundException("Aucune recette trouvée pour la categorie avec l'ID : " + categoryId);
        }

        return recipes;
    }

    public List<Recipe> getRecipeByCountryId(Long countryId) {
        List<Recipe> recipes = recipeRepository.findAllByCountriesId(countryId)
                .stream()
                .filter(Recipe::getIsActive)
                .collect(Collectors.toList());

        if (recipes.isEmpty()) {
            throw new RecipeNotFoundException("Aucune recette trouvée pour le pays avec l'ID : " + countryId);
        }

        return recipes;
    }

    public List<Recipe> getRecipeByIngredientId(Long ingredientId) {
        List<Recipe> recipes = recipeRepository.findAllByIngredientsId(ingredientId)
                .stream()
                .filter(Recipe::getIsActive)
                .collect(Collectors.toList());

        if (recipes.isEmpty()) {
            throw new RecipeNotFoundException("Aucune recette trouvée pour l'ingredient avec l'ID : " + ingredientId);
        }

        return recipes;
    }

    public List<Recipe> getRecipeByTagId(List<Long> tagId) {
        List<Recipe> recipes = recipeRepository.findAllByTagsId(tagId)
                .stream()
                .filter(Recipe::getIsActive)
                .collect(Collectors.toList());

        if (recipes.isEmpty()) {
            throw new RecipeNotFoundException("Aucune recette trouvée pour le tag avec l'ID : " + tagId);
        }

        return recipes;
    }

    public List<Recipe> findAllRecipesIncludingInactive() {
        List<Recipe> recipes = getAllRecipesIncludingInactive();

        if (recipes.isEmpty()) {
            throw new RecipeNotFoundException("Aucune recette trouvée");
        }

        return recipes;
    }

    public List<Recipe> getAllRecipesIncludingInactive() {
        return recipeRepository.findAll();
    }

    @Transactional
    @Override
    public Optional<Recipe> deleteRecipe(Long id) {

        Recipe existingRecipe = recipeRepository.findById(id)
            .orElseThrow(() -> new RecipeNotFoundException("Recipe not found"));

        // Vérification si la recette existe (pas nécessaire, car findById lance déjà une exception)
        if (existingRecipe != null) {

            // Marquer la recette comme supprimée (logiquement)
            existingRecipe.setDeleteAt(LocalDateTime.now());// a modifier car je fais deja ça dans le model

            // Supprimer logiquement les étapes associées
            for (Step step : existingRecipe.getStep()) {
                step.setDeleteAt(LocalDateTime.now());
            }

            // Supprimer logiquement les médias associés
            for (MediaRecipe media : existingRecipe.getMediaRecipe()) {
                media.setDeleteAt(LocalDateTime.now());
            }

            // Sauvegarder les changements en base de données
            recipeRepository.save(existingRecipe);

            return Optional.of(existingRecipe); // Retourner la recette avec la suppression logique
        } else {
            return Optional.empty(); // Retourner vide si la recette n'existe pas
        }
    } //OK

    @Transactional
    public Optional<Recipe> restoreRecipe(Long id) {
        Optional<Recipe> existingRecipeOpt = recipeRepository.findByIdIncludingDeleted(id);

        Recipe existingRecipe = existingRecipeOpt
            .orElseThrow(() -> new RecipeNotFoundException("Recipe not found"));
        // Vérifier si la recette est marquée comme supprimée
        if (existingRecipe.getDeleteAt() != null) {
            existingRecipe.setDeleteAt(null);

            // Charger explicitement les collections
            Hibernate.initialize(existingRecipe.getStep());
            Hibernate.initialize(existingRecipe.getMediaRecipe());

            existingRecipe.getStep().forEach(step -> {
                step.setDeleteAt(null);
                stepRepository.save(step); // Sauvegarde explicite
            });

            existingRecipe.getMediaRecipe().forEach(media -> {
                media.setDeleteAt(null);
                mediaRecipeRepository.save(media); // Sauvegarde explicite
            });

            // Annuler la suppression logique
            recipeRepository.save(existingRecipe);// Sauvegarder l'entité restaurée
            recipeRepository.flush();
            return Optional.of(existingRecipe);  // Retourner la recette restaurée
        } else {
            // Si la recette n'était pas supprimée, retourner une Optional vide ou autre logique
            return Optional.empty();
        }
    } //OK

    public Recipe setRecipeIsActive(Long id, boolean isActive) {
        Recipe recipe = recipeRepository.findById(id)
            .orElseThrow(() -> new RecipeNotFoundException("Recipe not found"));

        recipe.setIsActive(isActive);
        recipeRepository.save(recipe);

        return recipe;
    }

}
