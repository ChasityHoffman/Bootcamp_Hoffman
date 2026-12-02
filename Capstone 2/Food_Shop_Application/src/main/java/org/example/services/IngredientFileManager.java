package org.example.services;

import org.example.enums.IngredientType;
import org.example.model.Ingredient;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class IngredientFileManager {

    public ArrayList<Ingredient> loadIngredients(String fileName) {

        ArrayList<Ingredient> ingredients = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                // Skip blank lines instead of crashing on them.
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                try {
                    String name = parts[0].trim();
                    IngredientType type = IngredientType.valueOf(parts[1].trim());
                    boolean premium = Boolean.parseBoolean(parts[2].trim());

                    // extra is false here. The customer picks "Extra" on the soup screen.
                    ingredients.add(new Ingredient(name, type, premium, false));

                } catch (Exception e) {
                    System.out.println("Skipping bad line: " + line
                            + "  (" + e + ")");
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading ingredients: " + e);
            System.out.println("Working folder is: " + System.getProperty("user.dir"));
        }

        return ingredients;
    }
}
