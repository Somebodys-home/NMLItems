package io.github.NoOne.nMLItems.enums;

public enum IngredientType {
    FLOUR,
    PIE_CRUST,
    BAKED_PIE_CRUST,
    FILLED_PIE_CRUST,
    WATER,
    SUGAR,
    RHUBARB,
    JADE_FLOWER;

    @Override
    public String toString() {
        return switch (this) {
            case FLOUR -> "Flour";
            case PIE_CRUST -> "Pie Crust";
            case BAKED_PIE_CRUST -> "Baked Pie Crust";
            case FILLED_PIE_CRUST -> "Filled Pie Crust";
            case WATER -> "Water";
            case SUGAR -> "Sugar";
            case RHUBARB -> CropType.RHUBARB.toString();
            case JADE_FLOWER -> CropType.JADE_FLOWER.toString();
        };
    }

    public String toColor() {
        return switch (this) {
            case FLOUR, PIE_CRUST -> "<SOLID:#f0e5c7>";
            case BAKED_PIE_CRUST, FILLED_PIE_CRUST -> "<SOLID:#DB9015>";
            case WATER -> "§b";
            case SUGAR -> "<SOLID:#e6faf7>";
            case RHUBARB -> CropType.RHUBARB.toColor();
            case JADE_FLOWER -> CropType.JADE_FLOWER.toColor();
        };
    }

    public static IngredientType fromString(String string) {
        return switch (string.toLowerCase().replace(" ", "_")) {
            case "flour" -> FLOUR;
            case "pie_crust" -> PIE_CRUST;
            case "baked_pie_crust" -> BAKED_PIE_CRUST;
            case "filled_pie_crust" -> FILLED_PIE_CRUST;
            case "water" -> WATER;
            case "sugar" -> SUGAR;
            case "rhubarb" -> RHUBARB;
            case "jade_flower" -> JADE_FLOWER;
            default -> null;
        };
    }
}
