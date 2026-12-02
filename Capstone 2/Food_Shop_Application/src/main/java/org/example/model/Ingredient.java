package org.example.model;

import org.example.enums.IngredientType;

public class Ingredient {

    private String name;
    private IngredientType type;
    private boolean premium;
    private boolean extra;

    public Ingredient(String name,
                      IngredientType type,
                      boolean premium,
                      boolean extra) {

        this.name = name;
        this.type = type;
        this.premium = premium;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public IngredientType getType() {
        return type;
    }

    public boolean isPremium() {
        return premium;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(IngredientType type) {
        this.type = type;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    @Override
    public String toString() {

        String ingredientDetails = name;

        if (extra) {
            ingredientDetails += " (Extra)";
        }

        return ingredientDetails;
    }
}

