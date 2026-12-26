package io.github.NoOne.nMLItems.enums;

import io.papermc.paper.datacomponent.item.PotionContents;
import net.matrixcreations.libraries.MatrixColorAPI;
import org.bukkit.potion.PotionType;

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

    public static FoodType fromString(String foodType) {
        return switch (foodType.toLowerCase().replace(" ", "_")) { // have to do this for its generate command
            case "rhubarb_pie" -> RHUBARB_PIE;
            case "jade_flower_tea" -> JADE_FLOWER_TEA;
            default -> null;
        };
    }

    public String toColor() {
        return switch (this) {
            case RHUBARB_PIE -> CropType.RHUBARB.toColor();
            case JADE_FLOWER_TEA -> CropType.JADE_FLOWER.toColor();
        };
    }

    public String toItemName() {
        return MatrixColorAPI.process(toColor() + this);
    }

    public boolean isDrink() {
        return this == JADE_FLOWER_TEA;
    }

    public int getDefaultServings() {
        return switch (this) {
            case RHUBARB_PIE -> 5;
            case JADE_FLOWER_TEA -> 3;
        };
    }
    // this gives potions their color
    public PotionContents getPotionContents() {
        return switch (this) {
            case JADE_FLOWER_TEA -> PotionContents.potionContents().potion(PotionType.LUCK).build();
            default -> null;
        };
    }
}
