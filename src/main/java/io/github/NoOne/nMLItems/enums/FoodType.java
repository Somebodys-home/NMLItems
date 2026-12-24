package io.github.NoOne.nMLItems.enums;

public enum FoodType {
    RHUBARB_PIE,
    JADE_FLOWER_TEA;

    @Override
    public String toString() {
        return switch (this) {
            case RHUBARB_PIE -> "Rhubarb Pie";
            case JADE_FLOWER_TEA -> "Jade Flower Tea";
        };
    }

    public String toColor() {
        return switch (this) {
            case RHUBARB_PIE -> "<SOLID:#FC035A>";
            case JADE_FLOWER_TEA -> CropType.JADE_FLOWER.toColor();
        };
    }

    public int getServings() {
        return switch (this) {
            case RHUBARB_PIE, JADE_FLOWER_TEA -> 3;
        };
    }

    public boolean isDrink() {
        return this == JADE_FLOWER_TEA;
    }

    public static FoodType fromString(String foodType) {
        return switch (foodType.toLowerCase().replace(" ", "_")) { // have to do this for its generate command
            case "rhubarb_pie" -> RHUBARB_PIE;
            case "jade_flower_tea" -> JADE_FLOWER_TEA;
            default -> null;
        };
    }
}
