package org.example.model;

import org.example.enums.IngredientType;

public class Ingredient {

    private String name;
    private IngredientType type;
    private boolean premium;

    public Ingredient(String name,
                      IngredientType type,
                      boolean premium) {

        this.name = name;
        this.type = type;
        this.premium = premium;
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

    public void setName(String name) {
        this.name = name;
    }

    public void setType(IngredientType type) {
        this.type = type;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    @Override
    public String toString() {
        return name;
    }
}
