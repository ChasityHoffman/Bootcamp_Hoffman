package org.example.model;

import org.example.enums.IngredientType;
import org.example.enums.Size;
import org.example.enums.SoupType;

/**
 * A SignatureSoup is a DungeonSoup that starts with a preset set of toppings.
 * The customer can still add or remove toppings, just like any other soup.
 */
public class SignatureSoup extends DungeonSoup {

    // Display name shown in the soup dropdown, e.g. "Hippogriff Soup (Signature)".
    private final String signatureName;

    public SignatureSoup(String signatureName, Size size, SoupType soupType) {

        super(size, soupType);

        this.signatureName = signatureName;
    }

    public String getSignatureName() {
        return signatureName;
    }

    /**
     * Loads the toppings this signature soup is known for.
     * Each ingredient is freshly created, so editing one order's soup
     * can never change another order's soup.
     */
    public void loadSignatureToppings() {

        addIngredient(new Ingredient("Griffin Breast", IngredientType.PROTEIN, true, false));
        addIngredient(new Ingredient("Cave Mushrooms", IngredientType.VEGETABLE, false, false));
        addIngredient(new Ingredient("Leeks", IngredientType.VEGETABLE, false, false));
        addIngredient(new Ingredient("Garlic", IngredientType.SEASONING, false, false));
        addIngredient(new Ingredient("Elven Herb Mix", IngredientType.SEASONING, false, false));
    }

    @Override
    public String toString() {

        // DungeonSoup already builds the full text, toppings and all.
        // We only swap the plain soup name for the signature name.
        return signatureName + " (Signature)" + super.toString().substring(
                getSoupType().toString().length());
    }
}

