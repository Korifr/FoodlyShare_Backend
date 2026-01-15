package fr.foodlyshare.foodlyshare.model;

import fr.foodlyshare.foodlyshare.contract.apiAbstract.AbstractBaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;


@Entity
@Table(name = "fs_ratings")
public class Rating extends AbstractBaseEntity {

    @Column(name = "rate", nullable = false)
    @Min(1)
    @Max(5)
    private Integer rate;

    // une note à une seule recette
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "recipe_id", referencedColumnName = "id", nullable = false)
    private Recipe recipe;

    // une note à un seul utilisateur
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private User user;

    public Rating() {}

    public Rating(Integer rate, Recipe recipe, User user) {
        this.rate = rate;
        this.recipe = recipe;
        this.user = user;
    }

    public int getRate() {
        return rate;
    }

    public Rating setRate(Integer rate) {
        this.rate = rate;
        return this;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public Rating setRecipe(Recipe recipe) {
        this.recipe = recipe;
        return this;
    }

    public User getUser() {
        return user;
    }

    public Rating setUser(User user) {
        this.user = user;
        return this;
    }
}
