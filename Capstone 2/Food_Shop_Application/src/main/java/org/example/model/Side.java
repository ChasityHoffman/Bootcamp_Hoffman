package org.example.model;

import org.example.enums.Size;

public class Side extends Product {

    private String name;

    public Side(Size size, String name) {

        super(size);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public double calculatePrice() {

        switch (getSize()) {

            case SMALL_BOWL:
                return 3.99;

            case ADVENTURER_BOWL:
                return 5.99;

            case PARTY_CAULDRON:
                return 7.99;

            default:
                return 0;
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
