package org.example.model;

import org.example.enums.IngredientType;
import org.example.enums.Size;
import org.example.enums.SoupType;

public class SignatureSoup extends DungeonSoup {


    private final String signatureName;

    public SignatureSoup(String signatureName, Size size, SoupType soupType) {

        super(size, soupType);

        this.signatureName = signatureName;
    }

    public String getSignatureName() {
        return signatureName;
    }


    //Loads the toppings this signature soup is known for.

    public void loadSignatureToppings() {

        addIngredient(new Ingredient("Griffin Breast", IngredientType.PROTEIN, true, false));
        addIngredient(new Ingredient("Cave Mushrooms", IngredientType.VEGETABLE, false, false));
        addIngredient(new Ingredient("Leeks", IngredientType.VEGETABLE, false, false));
        addIngredient(new Ingredient("Garlic", IngredientType.SEASONING, false, false));
        addIngredient(new Ingredient("Elven Herb Mix", IngredientType.SEASONING, false, false));
    }

    @Override
    public String toString() {

        return signatureName + " (Signature)" + super.toString().substring(
                getSoupType().toString().length());
    }
}

