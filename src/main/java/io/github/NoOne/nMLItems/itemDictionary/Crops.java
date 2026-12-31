package io.github.NoOne.nMLItems.itemDictionary;

import io.github.NoOne.nMLEffects.CustomEffect;
import io.github.NoOne.nMLItems.ItemCreator;
import io.github.NoOne.nMLItems.ItemSystem;
import io.github.NoOne.nMLItems.enums.CropType;
import io.github.NoOne.nMLItems.enums.IngredientType;
import io.github.NoOne.nMLItems.enums.SeedType;
import io.github.NoOne.nMLPlayerStats.statSystem.PlayerStat;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;

import java.util.List;

import static io.github.NoOne.nMLItems.enums.ItemType.*;
import static io.papermc.paper.datacomponent.DataComponentTypes.ITEM_MODEL;

public class Crops {
    public static ItemStack wheatBundle(int level, double stars, int amount) {
        CropType cropType = CropType.WHEAT_BUNDLE;
        ItemStack wheatBundle = ItemCreator.createItem(
                Material.WHEAT,
                amount,
                cropType.toItemName(),
                makeDefaultLore(level, stars)
        );
        List<CustomEffect> customEffects = List.of(
                new CustomEffect(PlayerStat.HEALTH, ItemSystem.roundNumber(Math.max(level / 2.0, 1)), 0)
        );

        setCropStuff(wheatBundle, cropType, level, stars, customEffects);
        return wheatBundle;
    }

    public static ItemStack sugarCane(int level, double stars, int amount, boolean displayItem) {
        CropType cropType = CropType.SUGAR_CANE;
        ItemStack sugarCane = ItemCreator.createItem(
                Material.SUGAR_CANE,
                amount,
                cropType.toItemName(),
                makeDefaultLore(level, stars)
        );
        List<CustomEffect> customEffects = List.of(
                new CustomEffect(PlayerStat.SPEED, ItemSystem.roundNumber(Math.max(level / 3.0, 1)), 150)
        );

        setCropAndSeedStuff(sugarCane, cropType, SeedType.SUGAR_CANE, level, stars, customEffects);

        if (displayItem) {
            ItemSystem.turnIntoDisplayItem(sugarCane);
        }

        return sugarCane;
    }

    public static ItemStack jadeFlower(int level, double stars, int amount) {
        CropType cropType = CropType.JADE_FLOWER;
        double maxEnergyChange = ItemSystem.roundNumber(10 + (20 * (level - 1)) / 99.0); // energy 10-30
        ItemStack jadeFlower = ItemCreator.createItem(
                Material.AZURE_BLUET,
                amount,
                cropType.toItemName(),
                List.of(
                        "§8Lv. " + level + " Crop, Ingredient",
                        "",
                        ItemSystem.makeStarLine(stars)
                )
        );
        List<CustomEffect> customEffects = List.of(
                new CustomEffect(PlayerStat.MAX_ENERGY, maxEnergyChange, 180),
                new CustomEffect(PlayerStat.CURRENT_ENERGY, ItemSystem.roundNumber(maxEnergyChange / 2), 10), // 1/2 of whatever max energy is
                new CustomEffect(PlayerStat.CRIT_DAMAGE, -5, 180)
        );

        setCropAndIngredientStuff(jadeFlower, cropType, IngredientType.JADE_FLOWER, level, stars, customEffects);
        return jadeFlower;
    }

    public static ItemStack rhubarb(int level, double stars, int amount, boolean displayItem) {
        CropType cropType = CropType.RHUBARB;
        ItemStack rhubarb = ItemCreator.createItem(
                Material.MANGROVE_PROPAGULE,
                amount,
                cropType.toItemName(),
                List.of(
                        "§8Lv. " + level + " Crop, Ingredient",
                        "",
                        "§7§oRhuBARB indeed. Ow.",
                        "",
                        ItemSystem.makeStarLine(stars)
                )
        );
        List<CustomEffect> customEffects = List.of(
               new CustomEffect(PlayerStat.PHYSICAL_DAMAGE, ItemSystem.roundNumber((int) Math.round(level * 1.25)), 300)
        );

        setCropAndIngredientStuff(rhubarb, CropType.RHUBARB, IngredientType.RHUBARB, level, stars, customEffects);
        rhubarb.setData(ITEM_MODEL, new NamespacedKey("nml", "rhubarb"));

        if (displayItem) {
            ItemSystem.turnIntoDisplayItem(rhubarb);
        }

        return rhubarb;
    }

    public static ItemStack makeDefaultItem(CropType cropType) {
        return switch (cropType) {
            case WHEAT_BUNDLE -> wheatBundle(1, 1, 1);
            case SUGAR_CANE -> sugarCane(1, 1, 1, false);
            case JADE_FLOWER -> jadeFlower(1, 1, 1);
            case RHUBARB -> rhubarb(1, 1, 1, false);
        };
    }

    private static void setCropStuff(ItemStack itemStack, CropType cropType, int level, double stars, List<CustomEffect> customEffects) {
        ItemSystem.setItemType(itemStack, CROP);
        ItemSystem.setCropType(itemStack, cropType);
        ItemSystem.setLevel(itemStack, level);
        ItemSystem.setStars(itemStack, stars);
        ItemSystem.setEffects(itemStack, customEffects);
        ItemSystem.updateLoreWithEffects(itemStack, true);
    }

    private static void setCropAndSeedStuff(ItemStack itemStack, CropType cropType, SeedType seedType, int level, double stars, List<CustomEffect> customEffects) {
        setCropStuff(itemStack, cropType, level, stars, customEffects);
        ItemSystem.setItemType(itemStack, SEED);
        ItemSystem.setSeedType(itemStack, seedType);
    }

    private static void setCropAndIngredientStuff(ItemStack itemStack, CropType cropType, IngredientType ingredientType,
                                                  int level, double stars, List<CustomEffect> customEffects) {
        setCropStuff(itemStack, cropType, level, stars, customEffects);
        ItemSystem.setItemType(itemStack, INGREDIENT);
        ItemSystem.setIngredientType(itemStack, ingredientType);
    }

    public static List<String> makeDefaultLore(int level, double stars) {
        return List.of(
                "§8Lv. " + level + " Crop",
                "",
                ItemSystem.makeStarLine(stars)
        );
    }
}
