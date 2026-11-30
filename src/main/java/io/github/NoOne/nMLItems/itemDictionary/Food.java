package io.github.NoOne.nMLItems.itemDictionary;

import io.github.NoOne.nMLItems.ItemCreator;
import io.github.NoOne.nMLItems.ItemSystem;
import io.github.NoOne.nMLItems.enums.FoodType;
import io.github.NoOne.nMLItems.enums.ItemStat;
import io.github.NoOne.nMLItems.enums.ItemType;
import io.papermc.paper.datacomponent.item.FoodProperties;
import net.matrixcreations.libraries.MatrixColorAPI;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.*;

import static io.github.NoOne.nMLItems.enums.FoodType.RHUBARB_PIE;
import static io.papermc.paper.datacomponent.DataComponentTypes.*;

// note: keep in mind Consumable.builder(), might be handy later for snacks
public class Food {
    private static FoodProperties foodProperties = FoodProperties.food().canAlwaysEat(true).nutrition(0).saturation(0).build();

    public static ItemStack rhubarbPie(ItemStack filledPieCrust, int level, double stars, int amount) {
        HashMap<ItemStat, Double> itemStats = new HashMap<>();
        HashMap<ItemStat, Double> filledPieCrustStats = ItemSystem.getAllStats(filledPieCrust);

        // gets all the stats from every item that are in the filled pie crust
        for (ItemStack itemStack : Ingredients.getAllItemsInPieCrust(filledPieCrust)) {
            HashMap<ItemStat, Double> itemStat = ItemSystem.getAllStats(itemStack);

            for (Map.Entry<ItemStat, Double> entry : itemStat.entrySet()) {
                if (itemStats.containsKey(entry.getKey())) {
                    itemStats.put(entry.getKey(), itemStats.get(entry.getKey()) + entry.getValue());
                } else {
                    itemStats.put(entry.getKey(), entry.getValue());
                }
            }
        }

        // combines all of the stats of the filled pie crust and the combined stats of all the items in the crust
        for (Map.Entry<ItemStat, Double> entry : filledPieCrustStats.entrySet()) {
            if (itemStats.containsKey(entry.getKey())) {
                itemStats.put(entry.getKey(), itemStats.get(entry.getKey()) + entry.getValue());
            } else {
                itemStats.put(entry.getKey(), entry.getValue());
            }
        }

        ItemStack rhubarbPie = ItemCreator.createItem(
                Material.APPLE,
                amount,
                MatrixColorAPI.process(RHUBARB_PIE.toColor() + "Rhubarb Pie"),
                List.of(
                        "§8Lv. " + level + " Dish",
                        "",
                        "§7§oThe gap moe of baked food;",
                        "§7§oonce prickly, now made sweet.",
                        "",
                        ItemSystem.makeStarLine(stars)
                )
        );

        setFoodKeys(rhubarbPie, RHUBARB_PIE, level, stars);
        ItemSystem.setStats(rhubarbPie, itemStats);
        updateFoodLoreWithEffects(rhubarbPie);
        addServingsToLore(rhubarbPie, RHUBARB_PIE);
        rhubarbPie.setData(ITEM_MODEL, new NamespacedKey("nml", "rhubarb_pie"));
        rhubarbPie.setData(MAX_STACK_SIZE, 1);
        rhubarbPie.setData(FOOD, foodProperties);
        return rhubarbPie;
    }

    public static String formatTime(int totalSeconds) {
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        if (totalSeconds == 0) {
            return "";
        } else if (hours > 0) {
            return String.format("%02d:%02d:%02d", hours, minutes, seconds);
        } else {
            return String.format("%02d:%02d", minutes, seconds);
        }
    }

    private static void setFoodKeys(ItemStack itemStack, FoodType foodType, int level, double stars) {
        ItemSystem.setItemType(itemStack, ItemType.FOOD);
        ItemSystem.setLevel(itemStack, level);
        ItemSystem.setStars(itemStack, stars);
        ItemSystem.setServings(itemStack, foodType.getServings());
        ItemSystem.setFoodType(itemStack, foodType);
    }

    private static void updateFoodLoreWithEffects(ItemStack itemStack) {
        ItemMeta meta = itemStack.getItemMeta();
        ArrayList<String> lore = new ArrayList<>(meta.getLore());
        String starString = lore.getLast();
        LinkedHashMap<ItemStat, Double> sortedStats = ItemSystem.sortStats(ItemSystem.getAllStats(itemStack));

        lore.removeLast();

        // basically doing the same thing as updating lore normally but adding it's time onto it
        for (Map.Entry<ItemStat, Double> entry : sortedStats.entrySet()) {
            ItemStat itemStat = entry.getKey();
            int seconds = itemStat.getSeconds();
            double value = entry.getValue();
            String time = "";

            if (seconds > 0) {
                time = " §r§8(" + formatTime(itemStat.getSeconds()) + ")";
            }

            if (value == (int) value) {
                lore.add(ItemSystem.makeItemStatString(entry.getKey(), (int) value) + time);
            } else {
                lore.add(ItemSystem.makeItemStatString(entry.getKey(), entry.getValue()) + time);
            }
        }

        lore.addAll(List.of("", starString));
        meta.setLore(lore);
        itemStack.setItemMeta(meta);
    }

    private static void addServingsToLore(ItemStack itemStack, FoodType foodType) {
        ItemMeta meta = itemStack.getItemMeta();
        ArrayList<String> lore = new ArrayList<>(meta.getLore());
        String starString = lore.getLast();
        String servingsString = "§e§oServings: " + foodType.getServings() + "/" + foodType.getServings();

        lore.removeLast();
        lore.addAll(List.of(servingsString, "", starString));
        meta.setLore(lore);
        itemStack.setItemMeta(meta);
    }
}
