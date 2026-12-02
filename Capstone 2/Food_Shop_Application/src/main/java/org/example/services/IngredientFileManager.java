package org.example.services;

import org.example.enums.IngredientType;
import org.example.model.Ingredient;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class IngredientFileManager {

    public ArrayList<Ingredient> loadIngredients(String fileName) {

        ArrayList<Ingredient> ingredients = new ArrayList<>();

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(fileName));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                String name = parts[0];

                IngredientType type =
                        IngredientType.valueOf(parts[1]);

                boolean premium =
                        Boolean.parseBoolean(parts[2]);

                ingredients.add(
                        new Ingredient(
                                name,
                                type,
                                premium,
                                false
                        )
                );
            }

            reader.close();

        } catch (Exception e) {

            System.out.println(
                    "Error loading ingredients."
            );
        }

        return ingredients;
    }
}
