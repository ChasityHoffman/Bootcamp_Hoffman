package org.example;

import org.example.enums.IngredientType;
import org.example.enums.Size;
import org.example.model.*;
import org.example.services.ReceiptWriter;
import org.example.enums.SoupType;
import org.example.enums.DrinkFlavor;

public class Main {

    public static void main(String[] args) {

        // Create ingredients
        Ingredient meat =
                new Ingredient(
                        "Hippogriff Meat",
                        IngredientType.PROTEIN,
                        true,
                        false
                );

        Ingredient carrot =
                new Ingredient(
                        "Carrot",
                        IngredientType.VEGETABLE,
                        false,
                        false
                );

        // Create soup
        DungeonSoup soup =
                new DungeonSoup(
                        Size.ADVENTURER_BOWL,
                        SoupType.HIPPOGRIFF_SOUP
                );

        soup.addIngredient(meat);
        soup.addIngredient(carrot);

        // Create drink
        Drink drink =
                new Drink(
                        Size.SMALL_BOWL,
                        DrinkFlavor.MUSHROOM_NECTAR
                );

        // Create order
        Order order = new Order();

        order.addProduct(soup);
        order.addProduct(drink);

        // Display order
        System.out.println(order);

        // Create receipt
        ReceiptWriter writer =
                new ReceiptWriter();

        writer.saveReceipt(order);
    }
}