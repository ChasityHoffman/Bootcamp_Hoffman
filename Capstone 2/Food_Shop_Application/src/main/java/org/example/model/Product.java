package org.example.model;

import org.example.enums.Size;
import org.example.interfaces.Pricable;

public abstract class Product implements Pricable { //polymorphism.

    private Size size;

    public Product(Size size) {
        this.size = size;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }
}

