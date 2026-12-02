package org.example.model;

import org.example.enums.Size;
import org.example.enums.SoupType;

import java.util.ArrayList;

public class DungeonSoup extends Product {

    private SoupType soupType;
    private String specialPreparation;
    private ArrayList<Ingredient> ingredients;

    public DungeonSoup(Size size, SoupType soupType) {

        super(size);

        this.soupType = soupType;
        this.ingredients = new ArrayList<>();
    }

    public void addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }

    public SoupType getSoupType() {
        return soupType;
    }

    public void setSoupType(SoupType soupType) {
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

            // Premium toppings (proteins) cost extra.
            if (ingredient.isPremium()) {
                price += 2.00;
            }

            // Extra portion: premium costs more than regular.
            if (ingredient.isExtra()) {
                if (ingredient.isPremium()) {
                    price += 2.00;
                } else {
                    price += 0.50;
                }
            }
        }

        // Special preparation surcharge.
        if (specialPreparation != null && !specialPreparation.equals("None")) {
            price += 1.00;
        }

        return price;
    }

    @Override
    public String toString() {

        StringBuilder details = new StringBuilder();

        details.append(soupType)
                .append(" (").append(getSize().getBowlLabel()).append(")")
                .append(" - $").append(String.format("%.2f", calculatePrice()));

        for (Ingredient ingredient : ingredients) {
            details.append("\n     + ").append(ingredient);
            if (ingredient.isPremium()) {
                details.append(" [Premium]");
            }
        }

        if (specialPreparation != null && !specialPreparation.equals("None")) {
            details.append("\n     * Special: ").append(specialPreparation);
        }

        return details.toString();
    }

}
