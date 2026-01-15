package fr.foodlyshare.foodlyshare.model;


import fr.foodlyshare.foodlyshare.contract.apiAbstract.AbstractBaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "fs_measuring_units")
public class MeasuringUnit extends AbstractBaseEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @ManyToMany(mappedBy = "measuringUnits")
    private Set<Ingredient> ingredients = new HashSet<>();


    public MeasuringUnit() {}

    public MeasuringUnit(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public MeasuringUnit setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public MeasuringUnit setDescription(String description) {
        this.description = description;
        return this;
    }

    public Set<Ingredient> getIngredients() {
        return ingredients;
    }

    public MeasuringUnit setIngredients(Set<Ingredient> ingredients) {
        this.ingredients = ingredients;
        return this;
    }
}
