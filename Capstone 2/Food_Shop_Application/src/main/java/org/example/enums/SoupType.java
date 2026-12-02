package org.example.enums;

public enum SoupType {

    HIPPOGRIFF_SOUP("Hippogriff Soup"),
    DRAGON_STEW("Red Dragon Stew"),
    BASILISK_CHOWDER("Basilisk Chowder"),
    MUSHROOM_BISQUE("Mushroom Bisque");

    private final String displayName;

    SoupType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getSignatureName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}

