package org.example.model;

import org.example.enums.DrinkFlavor;
import org.example.enums.Size;

public class Drink extends Product {

    private DrinkFlavor flavor;

    public Drink(Size size, DrinkFlavor flavor) {

        super(size);
        this.flavor = flavor;
    }

    public DrinkFlavor getFlavor() {
        return flavor;
    }

    public void setFlavor(DrinkFlavor flavor) {
        this.flavor = flavor;
    }

    @Override
    public double calculatePrice() {

        switch (getSize()) {

            case SMALL_BOWL:
                return 2.99;

            case ADVENTURER_BOWL:
                return 3.99;

            case PARTY_CAULDRON:
                return 4.99;

            default:
                return 0;
        }
    }

    @Override
    public String toString() {
        return flavor + " (" + getSize().getPlainLabel() + ")"
                + " - $" + String.format("%.2f", calculatePrice());
    }


}
