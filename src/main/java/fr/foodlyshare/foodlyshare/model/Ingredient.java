package fr.foodlyshare.foodlyshare.model;

import fr.foodlyshare.foodlyshare.contract.apiAbstract.AbstractBaseEntity;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "fs_ingredients")
public class Ingredient extends AbstractBaseEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @ManyToMany
    @JoinTable(
        name = "fs_measuring_units_ingredients", // Nom de la table intermédiaire
        joinColumns = @JoinColumn(name = "ingredient_id"),  // Clé étrangère pour Recipe
        inverseJoinColumns = @JoinColumn(name = "measuring_unit_id")  // Clé étrangère pour Category
    )
    private Set<MeasuringUnit> measuringUnits = new HashSet<>();

    @ManyToMany(mappedBy = "ingredients")
    private Set<Recipe> recipes = new HashSet<>();

    public Ingredient () {}

    public Ingredient(String name, String description, Set<MeasuringUnit> measuringUnits) {
        this.name = name;
        this.description = description;
        this.measuringUnits = measuringUnits;
    }

    public String getName() {
        return name;
    }

    public Ingredient setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Ingredient setDescription(String description) {
        this.description = description;
        return this;
    }

    public Set<MeasuringUnit> getMeasuringUnits() {
        return measuringUnits;
    }

    public void setMeasuringUnits(Set<MeasuringUnit> measuringUnits) {
        this.measuringUnits = measuringUnits;
    }

    public Set<Recipe> getRecipes() {
        return recipes;
    }

    public void setRecipes(Set<Recipe> recipes) {
        this.recipes = recipes;
    }
}
