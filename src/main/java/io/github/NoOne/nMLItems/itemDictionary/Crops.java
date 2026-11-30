package io.github.NoOne.nMLItems.itemDictionary;

import io.github.NoOne.nMLItems.ItemCreator;
import io.github.NoOne.nMLItems.ItemSystem;
import io.github.NoOne.nMLItems.enums.CropType;
import io.github.NoOne.nMLItems.enums.IngredientType;
import io.github.NoOne.nMLItems.enums.ItemStat;
import io.github.NoOne.nMLItems.enums.SeedType;
import net.matrixcreations.libraries.MatrixColorAPI;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;

import static io.github.NoOne.nMLItems.enums.ItemStat.*;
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

        HashMap<ItemStat, Double> itemStats = new HashMap<>(){{
            put(HEALTH, roundValue(Math.max(level / 2.0, 1)));
        }};

        setCropKeys(wheatBundle, CropType.WHEAT_BUNDLE, level, stars);
        ItemSystem.setStats(wheatBundle, itemStats);
        ItemSystem.updateMaterialItemLoreWithStats(wheatBundle);
        return wheatBundle;
    }

    public static ItemStack sugarCane(int level, double stars, int amount, boolean displayItem) {
        ItemStack sugarCane = ItemCreator.createItem(
                Material.SUGAR_CANE,
                amount,
                makeName(CropType.SUGAR_CANE),
                makeDefaultLore(level, stars)
        );

        HashMap<ItemStat, Double> itemStats = new HashMap<>(){{
            put(SPEED, roundValue(Math.max(level / 3.0, 1)));
        }};

        setCropAndSeedKeys(sugarCane, CropType.SUGAR_CANE, SeedType.SUGAR_CANE, level, stars);
        ItemSystem.setStats(sugarCane, itemStats);
        ItemSystem.updateMaterialItemLoreWithStats(sugarCane);

        if (displayItem) {
            ItemSystem.turnIntoDisplayItem(sugarCane);
        }

        return sugarCane;
    }

    public static ItemStack jadeFlower(int level, double stars, int amount) {
        ItemStack jadeFlower = ItemCreator.createItem(
                Material.AZURE_BLUET,
                amount,
                makeName(CropType.JADE_FLOWER),
                makeDefaultLore(level, stars)
        );

        setCropKeys(jadeFlower, CropType.JADE_FLOWER, level, stars);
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

        HashMap<ItemStat, Double> itemStats = new HashMap<>(){{
            put(PHYSICAL_DAMAGE, roundValue((int) Math.round(level * 1.5)));
        }};

        setCropKeys(rhubarb, CropType.RHUBARB, level, stars);
        setIngredientKeys(rhubarb, IngredientType.RHUBARB);
        ItemSystem.setStats(rhubarb, itemStats);
        ItemSystem.updateMaterialItemLoreWithStats(rhubarb);
        rhubarb.setData(ITEM_MODEL, new NamespacedKey("nml", "rhubarb"));

        if (displayItem) {
            ItemSystem.turnIntoDisplayItem(rhubarb);
        }

        return rhubarb;
    }

    private static void setCropKeys(ItemStack itemStack, CropType cropType, int level, double stars) {
        ItemSystem.setItemType(itemStack, CROP);
        ItemSystem.setCropType(itemStack, cropType);
        ItemSystem.setLevel(itemStack, level);
        ItemSystem.setStars(itemStack, stars);
    }

    private static void setCropAndSeedKeys(ItemStack itemStack, CropType cropType, SeedType seedType, int level, double stars) {
        setCropKeys(itemStack, cropType, level, stars);
        ItemSystem.setItemType(itemStack, SEED);
        ItemSystem.setSeedType(itemStack, seedType);
    }

    private static void setIngredientKeys(ItemStack itemStack, IngredientType ingredientType) {
        ItemSystem.setItemType(itemStack, INGREDIENT);
        ItemSystem.setIngredientType(itemStack, ingredientType);
    }

    public static double roundValue(double value) {
        return new BigDecimal(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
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
