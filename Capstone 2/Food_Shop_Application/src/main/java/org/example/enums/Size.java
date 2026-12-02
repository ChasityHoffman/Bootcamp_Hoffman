package org.example.enums;

public enum Size {

    SMALL_BOWL("Small Bowl", "Small"),
    ADVENTURER_BOWL("Adventurer Bowl", "Medium"),
    PARTY_CAULDRON("Party Cauldron", "Large");

    private final String bowlLabel;
    private final String plainLabel;

    Size(String bowlLabel, String plainLabel) {
        this.bowlLabel = bowlLabel;
        this.plainLabel = plainLabel;
    }

    // Used for soups: "Small Bowl", "Adventurer Bowl", "Party Cauldron"
    public String getBowlLabel() {
        return bowlLabel;
    }

    // Used for drinks and sides: "Small", "Medium", "Large"
    public String getPlainLabel() {
        return plainLabel;
    }
}

