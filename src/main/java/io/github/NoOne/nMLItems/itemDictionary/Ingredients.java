package io.github.NoOne.nMLItems.itemDictionary;

import io.github.NoOne.nMLEffects.CustomEffect;
import io.github.NoOne.nMLItems.ItemCreator;
import io.github.NoOne.nMLItems.ItemSystem;
import io.github.NoOne.nMLItems.enums.IngredientType;
import net.matrixcreations.libraries.MatrixColorAPI;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

import java.util.*;
import java.util.stream.Collectors;

import static io.github.NoOne.nMLItems.enums.ItemType.INGREDIENT;
import static io.papermc.paper.datacomponent.DataComponentTypes.*;

public class Ingredients {
    public static ItemStack flour(ItemStack grain, int amount) {
        String firstName = ChatColor.stripColor(grain.getItemMeta().getDisplayName().split(" ")[0]);
        int level = ItemSystem.getLevel(grain);
        double stars = ItemSystem.getStars(grain);
        ItemStack flour = ItemCreator.createItem(
                Material.SUGAR,
                amount,
                MatrixColorAPI.process("<SOLID:#f0e5c7>" + firstName + " Flour"),
                makeDefaultLore(level, stars)
        );

        setIngredientStuff(flour, IngredientType.FLOUR, level, stars, ItemSystem.getAllEffects(grain));
        return flour;
    }

    public static ItemStack bottleOfWater(int level, double stars, int amount) {
        ItemStack bottleOfWater = ItemCreator.createItem(Material.POTION, amount, "§bBottle of Water", makeDefaultLore(level, stars));

        bottleOfWater.unsetData(POTION_CONTENTS);
        setIngredientStuff(bottleOfWater, IngredientType.WATER, level, stars, new ArrayList<>());
        return bottleOfWater;
    }

    public static ItemStack pieCrust(List<ItemStack> itemsUsed, int amount) {
        int level = ItemSystem.getAverageLevel(itemsUsed);
        double stars = ItemSystem.getAverageStars(itemsUsed);
        ItemStack pieCrust = ItemCreator.createItem(
                Material.MUSHROOM_STEW,
                amount,
                MatrixColorAPI.process("<SOLID:#f0e5c7>Pie Crust"),
                makeDefaultLore(level, stars)
        );
        ArrayList<CustomEffect> customEffects = ItemSystem.averageEffects(new ArrayList<>(){{
            for (ItemStack item : itemsUsed) {
                addAll(ItemSystem.getAllEffects(item));
            }
        }});

        setIngredientStuff(pieCrust, IngredientType.PIE_CRUST, level, stars, customEffects);
        pieCrust.setData(ITEM_MODEL, new NamespacedKey("nml", "pie_crust"));
        return pieCrust;
    }

    // baked pie crusts are made from either baking one or emptying a filled one
    // no stat changes are needed
    public static ItemStack bakedPieCrust(ItemStack pieCrust) {
        int level = ItemSystem.getLevel(pieCrust);
        double stars = ItemSystem.getStars(pieCrust);
        ItemStack bakedPieCrust = ItemCreator.createItem(
                Material.BOWL,
                pieCrust.getAmount(),
                MatrixColorAPI.process("<SOLID:#DB9015>Baked Pie Crust"),
                makeDefaultLore(level, stars)
        );

        setIngredientStuff(bakedPieCrust, IngredientType.BAKED_PIE_CRUST, level, stars, ItemSystem.getAllEffects(pieCrust));
        bakedPieCrust.setData(ITEM_MODEL, new NamespacedKey("nml", "baked_pie_crust"));
        bakedPieCrust.setData(MAX_STACK_SIZE, 1);
        return bakedPieCrust;
    }

    public static ItemStack filledPieCrust(List<ItemStack> filledItems, ItemStack bakedPieCrust) {
        int level = ItemSystem.getLevel(bakedPieCrust);
        double stars = ItemSystem.getStars(bakedPieCrust);
        LinkedHashMap<String, Integer> filledMap = new LinkedHashMap<>(); // map of filled items and their count
        List<String> lore = new ArrayList<>(List.of(
                "§8Lv. " + level + " Ingredient",
                "",
                "§7§nFilled with:"
        ));

        for (ItemStack itemStack : filledItems) { // putting the list of items into the map
            String name = itemStack.getItemMeta().getDisplayName();

            if (filledMap.containsKey(name)) {
                filledMap.put(name, filledMap.get(name) + 1);
            } else {
                filledMap.put(name, 1);
            }
        }

        filledMap = filledMap.entrySet() // sorting the map from highest to lowest
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, _) -> e1,
                        LinkedHashMap::new
                ));

        // adding the filled items to the lore
        for (Map.Entry<String, Integer> entry : filledMap.entrySet()) {
            int count = entry.getValue();
            String string = "§7 - " + ChatColor.stripColor(entry.getKey());

            if (entry.getValue() > 1) {
                string += " §r§8§ox" + count;
            }

            lore.add(string);
        }

        lore.addAll(List.of("", ItemSystem.makeStarLine(stars)));

        ItemStack filledPieCrust = ItemCreator.createItem(
                Material.BOWL,
                bakedPieCrust.getAmount(),
                MatrixColorAPI.process("<SOLID:#DB9015>Filled Pie Crust"),
                lore
        );

        ItemSystem.setFilledWithItems(filledPieCrust, filledItems);
        setIngredientStuff(filledPieCrust, IngredientType.FILLED_PIE_CRUST, level, stars, ItemSystem.getAllEffects(bakedPieCrust));
        filledPieCrust.setData(ITEM_MODEL, new NamespacedKey("nml", "baked_pie_crust"));
        filledPieCrust.setData(MAX_STACK_SIZE, 1);
        return filledPieCrust;
    }

    public static ItemStack sugar(ItemStack sugarCane, int amount) {
        int level = ItemSystem.getLevel(sugarCane);
        double stars = ItemSystem.getStars(sugarCane);
        ItemStack sugar = ItemCreator.createItem(
                Material.SUGAR,
                amount,
                MatrixColorAPI.process("<SOLID:#e6faf7>Sugar"),
                makeDefaultLore(level, stars)
        );

        setIngredientStuff(sugar, IngredientType.SUGAR, level, stars, ItemSystem.getAllEffects(sugarCane));
        return sugar;
    }

    public static ItemStack makeDefaultItem(IngredientType ingredientType) {
        ItemStack pieCrust = Ingredients.pieCrust(List.of(Ingredients.bottleOfWater(1, 1, 1)), 1);

        return switch (ingredientType) {
            case JADE_FLOWER -> Crops.jadeFlower(1, 1, 1);
            case RHUBARB -> Crops.rhubarb(1, 1, 1, true);
            case WATER -> Ingredients.bottleOfWater(1, 1, 1);
            case SUGAR -> Ingredients.sugar(Crops.sugarCane(1, 1, 1, false), 1);
            case FLOUR -> Ingredients.flour(Crops.wheatBundle(1, 1, 1), 1);
            case PIE_CRUST -> pieCrust;
            case BAKED_PIE_CRUST -> Ingredients.bakedPieCrust(pieCrust);
            case FILLED_PIE_CRUST -> Ingredients.filledPieCrust(List.of(Ingredients.bottleOfWater(1, 1, 1)), Ingredients.bakedPieCrust(pieCrust));
        };
    }

    public static ItemStack[] getAllItemsInPieCrust(ItemStack pie) {
        if (ItemSystem.getIngredientType(pie) == IngredientType.FILLED_PIE_CRUST) {
            byte[] decodedItemsBytes = Base64.getDecoder().decode(pie.getItemMeta().getPersistentDataContainer().get(ItemSystem.getFilledWithKey(), PersistentDataType.STRING));

            return ItemStack.deserializeItemsFromBytes(decodedItemsBytes);
        } else {
            return new ItemStack[0];
        }
    }

    public static List<String> makeDefaultLore(int level, double stars) {
        return List.of(
                "§8Lv. " + level + " Ingredient",
                "",
                ItemSystem.makeStarLine(stars)
        );
    }

    private static void setIngredientStuff(ItemStack itemStack, IngredientType ingredientType, int level, double stars, ArrayList<CustomEffect> effects) {
        ItemSystem.setItemType(itemStack, INGREDIENT);
        ItemSystem.setLevel(itemStack, level);
        ItemSystem.setStars(itemStack, stars);
        ItemSystem.setIngredientType(itemStack, ingredientType);
        ItemSystem.setEffects(itemStack, effects);
        ItemSystem.updateLoreWithEffects(itemStack, true);
    }
}
