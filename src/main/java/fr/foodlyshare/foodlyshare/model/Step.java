package fr.foodlyshare.foodlyshare.model;

import fr.foodlyshare.foodlyshare.contract.apiAbstract.AbstractBaseEntity;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import org.hibernate.annotations.*;

import java.time.LocalDateTime;


@SQLDelete(sql = "UPDATE fs_steps SET delete_at = NOW() WHERE id = ?")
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
@Table(name = "fs_steps")
public class Step extends AbstractBaseEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "delete_at")
    private LocalDateTime deleteAt;

    // une étape a une seule recette
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "recipe_id", referencedColumnName = "id", nullable = false)
    private Recipe recipe;

    public Step() {}

    public Step(String name, String description, Recipe recipe) {
        this.name = name;
        this.description = description;
        this.recipe = recipe;
    }

    public String getName() {
        return name;
    }

    public Step setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Step setDescription(String description) {
        this.description = description;
        return this;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public Step setRecipe(Recipe recipe) {
        this.recipe = recipe;
        return this;
    }

    public LocalDateTime getDeleteAt() {
        return deleteAt;
    }

    public Step setDeleteAt(LocalDateTime deleteAt) {
        this.deleteAt = deleteAt;
        return this;
    }
}
