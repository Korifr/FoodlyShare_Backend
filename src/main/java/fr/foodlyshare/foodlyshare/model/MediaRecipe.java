package fr.foodlyshare.foodlyshare.model;

import fr.foodlyshare.foodlyshare.contract.apiAbstract.AbstractBaseEntity;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import org.hibernate.annotations.*;

import java.time.LocalDateTime;

@SQLDelete(sql = "UPDATE fs_media_recipes SET delete_at = NOW() WHERE id = ?")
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
@Table(name = "fs_media_recipes")
public class MediaRecipe extends AbstractBaseEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "delete_at")
    private LocalDateTime deleteAt;

    @Column(name = "media_path", nullable = false)
    private String mediaPath;

    @Column(name = "cloud_path", nullable = false)
    private String cloudPath;

    // Une recette peut avoir plusieurs médias
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "recipe_id", referencedColumnName = "id", nullable = false)
    private Recipe recipe;

    public MediaRecipe() {}

    public MediaRecipe(String name, String description, String mediaPath, String cloudPath, Recipe recipe) {
        this.name = name;
        this.description = description;
        this.mediaPath = mediaPath;
        this.cloudPath = cloudPath;
        this.recipe = recipe;
    }

    public String getName() {
        return name;
    }

    public MediaRecipe setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public MediaRecipe setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getMediaPath() {
        return mediaPath;
    }

    public MediaRecipe setMediaPath(String mediaPath) {
        this.mediaPath = mediaPath;
        return this;
    }

    public String getCloudPath() {
        return cloudPath;
    }

    public MediaRecipe setCloudPath(String cloudPath) {
        this.cloudPath = cloudPath;
        return this;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public MediaRecipe setRecipe(Recipe recipe) {
        this.recipe = recipe;
        return this;
    }

    public LocalDateTime getDeleteAt() {
        return deleteAt;
    }

    public MediaRecipe setDeleteAt(LocalDateTime deleteAt) {
        this.deleteAt = deleteAt;
        return this;
    }
}
