package fr.foodlyshare.foodlyshare.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import fr.foodlyshare.foodlyshare.contract.apiAbstract.AbstractBaseEntity;
import jakarta.persistence.*;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Table;
import org.hibernate.annotations.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@SQLDelete(sql = "UPDATE fs_recipes SET delete_at = NOW() WHERE id = ?")
@Where(clause = "delete_at IS NULL")
//@FilterDef(
//    name = "softDeleteFilter",
//    parameters = @ParamDef(name = "includeDeleted", type = "boolean")
//)
//@Filter(
//    name = "softDeleteFilter",
//    condition = "delete_at IS NULL OR :includeDeleted = true"
//)
@Entity
@Table(name = "fs_recipes")
public class Recipe extends AbstractBaseEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "slug", nullable = true)
    private String slug;

    @Column(name = "quantity_portion", nullable = false)
    private Integer quantityPortion;

    @Column(name = "preparation_time", nullable = false)
    private Integer preparationTime;

    @Column(name = "cooking_time", nullable = false)
    private Integer cookingTime;

    @Column(name = "average_rating", precision = 2, scale = 1)
    @ColumnDefault("0.0")
    private BigDecimal averageRating = BigDecimal.valueOf(0.0);

    @Column(name = "is_active", nullable = false)
    private boolean isActive = false;

    // On peut l'écrire comme ceci
    // @Column(name = "average_rating", columnDefinition = "DECIMAL(2,1) DEFAULT 0.0")
    // private Double averageRating = 0.0;

    @Column(name = "delete_at")
    private LocalDateTime deleteAt;

    // Une recette à un seul user
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private User user;

    // Une recette peut avoir plusieurs notes
    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JsonIgnore
    private List<Rating> rating;

    // Une recette peut avoir plusieurs commentaires
    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Comment> comment;

    // Une recette peut avoir plusieurs media
    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<MediaRecipe> mediaRecipe;

    // Une recette peut avoir plusieurs étapes
    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Step> step;

    // table de liaison : une recette peut avoir plusieurs catégories
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "fs_recipe_categories",  // Nom de la table de jointure
        joinColumns = @JoinColumn(name = "recipe_id"),  // Clé étrangère pour Recipe
        inverseJoinColumns = @JoinColumn(name = "category_id")  // Clé étrangère pour Category
    )
    private Set<Category> categories = new HashSet<>();


    // table de liaison : une recette peut avoir plusieurs ingredients
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "fs_recipes_ingredients",  // Nom de la table de jointure
        joinColumns = @JoinColumn(name = "recipe_id"),  // Clé étrangère pour Recipe
        inverseJoinColumns = @JoinColumn(name = "ingredient_id")  // Clé étrangère pour Category
    )
    private Set<Ingredient> ingredients = new HashSet<>();

    // table de liaison : une recette peut avoir plusieurs pays
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "fs_recipes_countries",  // Nom de la table de jointure
        joinColumns = @JoinColumn(name = "recipe_id"),  // Clé étrangère pour Recipe
        inverseJoinColumns = @JoinColumn(name = "country_id")  // Clé étrangère pour Category
    )
    private Set<Country> countries = new HashSet<>();

    // table de liaison : une recette peut avoir plusieurs tags
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "fs_recipes_tags",  // Nom de la table de jointure
        joinColumns = @JoinColumn(name = "recipe_id"),  // Clé étrangère pour Recipe
        inverseJoinColumns = @JoinColumn(name = "tag_id")  // Clé étrangère pour Category
    )
    private Set<Tag> tags = new HashSet<>();

    public Recipe() {}

    public Recipe(String name, String description, String slug, int quantityPortion, int preparationTime, int cookingTime, BigDecimal averageRating, boolean isActive, LocalDateTime deleteAt, User user, Set<Category> categories, List<MediaRecipe> mediaRecipe, List<Step> step, Set<Ingredient> ingredients, Set<Country> countries, Set<Tag> tags) {
        this.name = name;
        this.description = description;
        this.slug = slug;
        this.quantityPortion = quantityPortion;
        this.preparationTime = preparationTime;
        this.cookingTime = cookingTime;
        this.averageRating = averageRating;
        this.isActive = isActive;
        this.deleteAt = deleteAt;
        this.user = user;
        this.categories = categories;
        this.mediaRecipe = mediaRecipe;
        this.step = step;
        this.ingredients = ingredients;
        this.countries = countries;
        this.tags = tags;
    }

    public String getName() {
        return name;
    }

    public Recipe setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Recipe setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getSlug() {
        return slug;
    }

    public Recipe setSlug(String slug) {
        this.slug = slug;
        return this;
    }

    public int getQuantityPortion() {
        return quantityPortion;
    }

    public Recipe setQuantityPortion(int quantityPortion) {
        this.quantityPortion = quantityPortion;
        return this;
    }

    public int getPreparationTime() {
        return preparationTime;
    }

    public Recipe setPreparationTime(int preparationTime) {
        this.preparationTime = preparationTime;
        return this;
    }

    public int getCookingTime() {
        return cookingTime;
    }

    public Recipe setCookingTime(int cookingTime) {
        this.cookingTime = cookingTime;
        return this;
    }

    public BigDecimal getAverageRating() {
        return averageRating;
    }

    public Recipe setAverageRating(BigDecimal averageRating) {
        this.averageRating = averageRating;
        return this;
    }

    public boolean getIsActive() {
        return isActive;
    }

    public Recipe setIsActive(boolean isActive) {
        this.isActive = isActive;
        return this;
    }

    public LocalDateTime getDeleteAt() {
        return deleteAt;
    }

    public void setDeleteAt(LocalDateTime deleteAt) {
        this.deleteAt = deleteAt;
    }

    public User getUser() {
        return user;
    }

    public Recipe setUser(User user) {
        this.user = user;
        return this;
    }

    public List<Rating> getRating() {
        return rating;
    }

    public Recipe setRating(List<Rating> rating) {
        this.rating = rating;
        return this;
    }

    public List<Comment> getComment() {
        return comment;
    }

    public Recipe setComment(List<Comment> comment) {
        this.comment = comment;
        return this;
    }

    public List<MediaRecipe> getMediaRecipe() {
        return mediaRecipe;
    }

    public Recipe setMediaRecipe(List<MediaRecipe> mediaRecipe) {
        this.mediaRecipe = mediaRecipe;
        return this;
    }

    public List<Step> getStep() {
        return step;
    }

    public Recipe setStep(List<Step> step) {
        this.step = step;
        return this;
    }

    public Set<Category> getCategories() {
        return categories;
    }

    public Recipe setCategories(Set<Category> categories) {
        this.categories = categories;
        return this;
    }

    public Set<Ingredient> getIngredients() {
        return ingredients;
    }

    public Recipe setIngredients(Set<Ingredient> ingredients) {
        this.ingredients = ingredients;
        return this;
    }

    public Set<Country> getCountries() {
        return countries;
    }

    public Recipe setCountries(Country countries) {
        this.countries = new HashSet<>();
        this.countries.add(countries);
        return this;
    }

    public Set<Tag> getTags() {
        return tags;
    }

    public Recipe setTags(Set<Tag> tags) {
        this.tags = tags;
        return this;
    }

    @Override
    public String toString() {
        return "Recipe{" +
            "name='" + name + '\'' +
            ", description='" + description + '\'' +
            ", slug='" + slug + '\'' +
            ", quantityPortion=" + quantityPortion +
            ", preparationTime=" + preparationTime +
            ", cookingTime=" + cookingTime +
            ", averageRating=" + averageRating +
            ", deleteAt=" + deleteAt +
            ", user=" + user +
            ", rating=" + rating +
            ", comment=" + comment +
            ", mediaRecipe=" + mediaRecipe +
            ", step=" + step +
            ", categories=" + categories +
            ", ingredients=" + ingredients +
            ", countries=" + countries +
            ", tags=" + tags +
            '}';
    }
}
