package io.github.NoOne.nMLItems.itemDictionary;

import io.github.NoOne.nMLItems.ItemCreator;
import io.github.NoOne.nMLItems.ItemSystem;
import io.github.NoOne.nMLItems.enums.IngredientType;
import io.github.NoOne.nMLItems.enums.ItemStat;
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
        HashMap<ItemStat, Double> itemStats = ItemSystem.getAllStats(grain);
        ItemStack flour = ItemCreator.createItem(
                Material.SUGAR,
                amount,
                MatrixColorAPI.process("<SOLID:#f0e5c7>" + firstName + " Flour"),
                makeDefaultLore(level, stars)
        );

        setIngredientKeys(flour, IngredientType.FLOUR, level, stars);
        ItemSystem.setStats(flour, itemStats);
        ItemSystem.updateMaterialItemLoreWithStats(flour);
        return flour;
    }

    public static ItemStack bottleOfWater(int level, double stars, int amount) {
        ItemStack bottleOfWater = ItemCreator.createItem(Material.POTION, amount, "§bBottle of Water", makeDefaultLore(level, stars));

        bottleOfWater.unsetData(POTION_CONTENTS);
        setIngredientKeys(bottleOfWater, IngredientType.WATER, level, stars);
        return bottleOfWater;
    }

    public static ItemStack pieCrust(List<ItemStack> itemsUsed, int amount) {
        HashMap<ItemStat, Double> itemStats = new HashMap<>();
        int level = 0;
        double stars = 0;

        // the pie crust stats are all the stats of the used items combined
        // the level/stars are the average of the used items
        for (ItemStack itemStack : itemsUsed) {
            ItemSystem.getAllStats(itemStack).forEach((stat, value) -> itemStats.merge(stat, value, Double::sum));
            level += ItemSystem.getLevel(itemStack);
            stars +=ItemSystem.getStars(itemStack);
        }

        level /= itemsUsed.size();
        stars /= itemsUsed.size();
        stars = Math.round(stars * 2) / 2.0; // 1 - 5 stars, rounding up to the nearest half number

        ItemStack pieCrust = ItemCreator.createItem(
                Material.MUSHROOM_STEW,
                amount,
                MatrixColorAPI.process("<SOLID:#f0e5c7>Pie Crust"),
                makeDefaultLore(level, stars)
        );

        setIngredientKeys(pieCrust, IngredientType.PIE_CRUST, level, stars);
        ItemSystem.setStats(pieCrust, itemStats);
        ItemSystem.updateMaterialItemLoreWithStats(pieCrust);
        pieCrust.setData(ITEM_MODEL, new NamespacedKey("nml", "pie_crust"));
        return pieCrust;
    }

    // baked pie crusts are made from either baking one or emptying a filled one
    // so it doesn't inherit/multiply any stats
    public static ItemStack bakedPieCrust(ItemStack pieCrust) {
        int level = ItemSystem.getLevel(pieCrust);
        double stars = ItemSystem.getStars(pieCrust);
        ItemStack bakedPieCrust = ItemCreator.createItem(
                Material.BOWL,
                pieCrust.getAmount(),
                MatrixColorAPI.process("<SOLID:#DB9015>Baked Pie Crust"),
                makeDefaultLore(level, stars)
        );

        setIngredientKeys(bakedPieCrust, IngredientType.BAKED_PIE_CRUST, level, stars);
        ItemSystem.setStats(bakedPieCrust, ItemSystem.getAllStats(pieCrust));
        ItemSystem.updateMaterialItemLoreWithStats(bakedPieCrust);
        bakedPieCrust.setData(ITEM_MODEL, new NamespacedKey("nml", "baked_pie_crust"));
        bakedPieCrust.setData(MAX_STACK_SIZE, 1);
        return bakedPieCrust;
    }

    public static ItemStack filledPieCrust(List<ItemStack> filledItems, ItemStack bakedPieCrust) {
        int level = ItemSystem.getLevel(bakedPieCrust);
        double stars = ItemSystem.getStars(bakedPieCrust);
        LinkedHashMap<String, Integer> filledMap = new LinkedHashMap<>();
        HashMap<ItemStat, Double> itemStats = ItemSystem.getAllStats(bakedPieCrust);
        List<String> lore = new ArrayList<>(List.of(
                "§8Lv. " + level + " Ingredient",
                "",
                "§7§nFilled with:"
        ));

        for (ItemStack itemStack : filledItems) { // putting the list of items into a map to count em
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

        for (Map.Entry<String, Integer> entry : filledMap.entrySet()) { // turning every item and its count into a string
            int count = entry.getValue();
            String string = "§7 - " + ChatColor.stripColor(entry.getKey());

            if (entry.getValue() > 1) {
                string += " §r§8§ox" + count;
            }

            lore.add(string);
        }

        lore.addAll(List.of("", ItemSystem.makeStarLine(stars)));

        ItemStack filledPieCrust = ItemCreator.createItem(Material.BOWL, bakedPieCrust.getAmount(), MatrixColorAPI.process("<SOLID:#DB9015>Filled Pie Crust"), lore);

        ItemSystem.setStats(filledPieCrust, itemStats);
        ItemSystem.updateMaterialItemLoreWithStats(filledPieCrust);
        setIngredientKeys(filledPieCrust, IngredientType.FILLED_PIE_CRUST, level, stars);
        setFilledWithKey(filledPieCrust, filledItems);
        filledPieCrust.setData(ITEM_MODEL, new NamespacedKey("nml", "baked_pie_crust"));
        filledPieCrust.setData(MAX_STACK_SIZE, 1);
        return filledPieCrust;
    }

    public static ItemStack sugar(ItemStack sugarCane, int amount) {
        int level = ItemSystem.getLevel(sugarCane);
        double stars = ItemSystem.getStars(sugarCane);
        ItemStack sugar = ItemCreator.createItem(Material.SUGAR, amount, MatrixColorAPI.process("<SOLID:#e6faf7>Sugar"), makeDefaultLore(level, stars));

        setIngredientKeys(sugar, IngredientType.SUGAR, level, stars);
        ItemSystem.setStats(sugar, ItemSystem.getAllStats(sugarCane));
        ItemSystem.updateMaterialItemLoreWithStats(sugar);
        return sugar;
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

    private static void setIngredientKeys(ItemStack itemStack, IngredientType ingredientType, int level, double stars) {
        ItemSystem.setItemType(itemStack, INGREDIENT);
        ItemSystem.setLevel(itemStack, level);
        ItemSystem.setStars(itemStack, stars);
        ItemSystem.setIngredientType(itemStack, ingredientType);
    }

    private static void setFilledWithKey(ItemStack itemStack, List<ItemStack> filledItems) {
        ItemSystem.setFilledWithItems(itemStack, Base64.getEncoder().encodeToString(ItemStack.serializeItemsAsBytes(filledItems)));
    }
}
