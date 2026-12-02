package org.example.model;

import org.example.enums.SideType;
import org.example.enums.Size;

public class Side extends Product {

    private SideType sideType;

    public Side(Size size, SideType sideType) {

        super(size);
        this.sideType = sideType;
    }

    public SideType getSideType() {
        return sideType;
    }

    public void setSideType(SideType sideType) {
        this.sideType = sideType;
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
        return sideType + " (" + getSize().getPlainLabel() + ")"
                + " - $" + String.format("%.2f", calculatePrice());
    }


}
