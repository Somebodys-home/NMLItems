package io.github.NoOne.nMLItems.itemDictionary;

import io.github.NoOne.nMLEffects.CustomEffect;
import io.github.NoOne.nMLItems.ItemCreator;
import io.github.NoOne.nMLItems.ItemSystem;
import io.github.NoOne.nMLItems.enums.CropType;
import io.github.NoOne.nMLItems.enums.IngredientType;
import io.github.NoOne.nMLItems.enums.SeedType;
import io.github.NoOne.nMLPlayerStats.statSystem.PlayerStat;
import net.matrixcreations.libraries.MatrixColorAPI;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;

import java.util.List;

import static io.github.NoOne.nMLItems.enums.ItemType.*;
import static io.papermc.paper.datacomponent.DataComponentTypes.ITEM_MODEL;

public class Crops {
    public static ItemStack wheatBundle(int level, double stars, int amount) {
        ItemStack wheatBundle = ItemCreator.createItem(
                Material.WHEAT,
                amount,
                makeName(CropType.WHEAT_BUNDLE),
                makeDefaultLore(level, stars)
        );
        List<CustomEffect> customEffects = List.of(
                new CustomEffect(PlayerStat.HEALTH, ItemSystem.roundNumber(Math.max(level / 2.0, 1)), 0)
        );

        setCropStuff(wheatBundle, CropType.WHEAT_BUNDLE, level, stars, customEffects);
        return wheatBundle;
    }

    public static ItemStack sugarCane(int level, double stars, int amount, boolean displayItem) {
        ItemStack sugarCane = ItemCreator.createItem(
                Material.SUGAR_CANE,
                amount,
                makeName(CropType.SUGAR_CANE),
                makeDefaultLore(level, stars)
        );
        List<CustomEffect> customEffects = List.of(
                new CustomEffect(PlayerStat.SPEED, ItemSystem.roundNumber(Math.max(level / 3.0, 1)), 150)
        );

        setCropAndSeedStuff(sugarCane, CropType.SUGAR_CANE, SeedType.SUGAR_CANE, level, stars, customEffects);

        if (displayItem) {
            ItemSystem.turnIntoDisplayItem(sugarCane);
        }

        return sugarCane;
    }

    public static ItemStack jadeFlower(int level, double stars, int amount) {
        double maxEnergyChange = ItemSystem.roundNumber(10 + (20 * (level - 1)) / 99.0); // energy 10-30
        ItemStack jadeFlower = ItemCreator.createItem(
                Material.AZURE_BLUET,
                amount,
                makeName(CropType.JADE_FLOWER),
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

        setCropStuff(jadeFlower, CropType.JADE_FLOWER, level, stars, customEffects);
        setIngredientKeys(jadeFlower, IngredientType.JADE_FLOWER);
        return jadeFlower;
    }

    public static ItemStack rhubarb(int level, double stars, int amount, boolean displayItem) {
        ItemStack rhubarb = ItemCreator.createItem(
                Material.MANGROVE_PROPAGULE,
                amount,
                MatrixColorAPI.process("<SOLID:#FC035A>Rhubarb"),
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

        setCropStuff(rhubarb, CropType.RHUBARB, level, stars, customEffects);
        setIngredientKeys(rhubarb, IngredientType.RHUBARB);
        rhubarb.setData(ITEM_MODEL, new NamespacedKey("nml", "rhubarb"));

        if (displayItem) {
            ItemSystem.turnIntoDisplayItem(rhubarb);
        }

        return rhubarb;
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

    private static void setIngredientKeys(ItemStack itemStack, IngredientType ingredientType) {
        ItemSystem.setItemType(itemStack, INGREDIENT);
        ItemSystem.setIngredientType(itemStack, ingredientType);
    }

    public static String makeName(CropType cropType) {
        return MatrixColorAPI.process(cropType.toColor() + cropType);
    }

    public static List<String> makeDefaultLore(int level, double stars) {
        return List.of(
                "§8Lv. " + level + " Crop",
                "",
                ItemSystem.makeStarLine(stars)
        );
    }
}
