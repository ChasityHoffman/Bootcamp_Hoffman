package org.example.model;

import org.example.enums.Size;

import java.util.ArrayList;

public class DungeonSoup extends Product { //Inheritance

    private String soupType;
    private String specialPreparation;
    private ArrayList<Ingredient> ingredients;

    public DungeonSoup(Size size, String soupType) {

        super(size);

        this.soupType = soupType;
        this.ingredients = new ArrayList<>();
    }

    public void addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }

    public String getSoupType() {
        return soupType;
    }

    public void setSoupType(String soupType) {
        this.soupType = soupType;
    }

    public String getSpecialPreparation() {
        return specialPreparation;
    }

    public void setSpecialPreparation(String specialPreparation) {
        this.specialPreparation = specialPreparation;
    }

    public ArrayList<Ingredient> getIngredients() {
        return ingredients;
    }

    @Override
    public double calculatePrice() {

        double price = 0;

        switch (getSize()) {

            case SMALL_BOWL:
                price = 8.99;
                break;

            case ADVENTURER_BOWL:
                price = 11.99;
                break;

            case PARTY_CAULDRON:
                price = 15.99;
                break;
        }

        for (Ingredient ingredient : ingredients) {

            if (ingredient.isPremium()) {
                price += 2.00;
            }
        }

        return price;
    }

    @Override
    public String toString() {

        return soupType +
                " (" + getSize() + ")" +
                " - $" +
                String.format("%.2f", calculatePrice());
    }
}
