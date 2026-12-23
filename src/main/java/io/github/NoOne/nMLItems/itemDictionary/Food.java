package io.github.NoOne.nMLItems.itemDictionary;

import io.github.NoOne.nMLEffects.CustomEffect;
import io.github.NoOne.nMLItems.ItemCreator;
import io.github.NoOne.nMLItems.ItemSystem;
import io.github.NoOne.nMLItems.enums.FoodType;
import io.github.NoOne.nMLItems.enums.ItemStat;
import io.github.NoOne.nMLItems.enums.ItemType;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.FoodProperties;
import io.papermc.paper.datacomponent.item.PotionContents;
import io.papermc.paper.datacomponent.item.TooltipDisplay;
import net.matrixcreations.libraries.MatrixColorAPI;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionType;

import java.util.*;

import static io.github.NoOne.nMLItems.enums.FoodType.JADE_FLOWER_TEA;
import static io.github.NoOne.nMLItems.enums.FoodType.RHUBARB_PIE;
import static io.papermc.paper.datacomponent.DataComponentTypes.*;

// note: keep in mind Consumable.builder(), might be handy later for snacks
public class Food {
    private static FoodProperties foodProperties = FoodProperties.food().canAlwaysEat(true).nutrition(0).saturation(0).build();

    public static ItemStack rhubarbPie(ItemStack filledPieCrust, int amount) {
        HashMap<ItemStat, Double> itemStats = ItemSystem.getAllStats(filledPieCrust);
        List<ItemStack> items = List.of(Ingredients.getAllItemsInPieCrust(filledPieCrust));
        ArrayList<CustomEffect> customEffects = new ArrayList<>();
        int level = getAverageLevel(items);
        double stars = getAverageStars(items);

        // merges all the stats of all the items that are in the filled pie crust into the general map
        for (ItemStack itemStack : items) {
            ItemSystem.getAllStats(itemStack).forEach((key, value) -> itemStats.merge(key, value, Double::sum));
        }

        for (Map.Entry<ItemStat, Double> entry : itemStats.entrySet()) {

        }

        ItemStack rhubarbPie = ItemCreator.createItem(
                Material.APPLE,
                amount,
                MatrixColorAPI.process(RHUBARB_PIE.toColor() + "Rhubarb Pie"),
                List.of(
                        dishLine(level),
                        "",
                        "§7§oThe gap moe of baked food;",
                        "§7§oonce prickly, now made sweet.",
                        "",
                        ItemSystem.makeStarLine(stars)
                )
        );

        //setFoodStuff(rhubarbPie, RHUBARB_PIE, level, stars, itemStats);
        rhubarbPie.setData(ITEM_MODEL, new NamespacedKey("nml", "rhubarb_pie"));
        return rhubarbPie;
    }

    public static ItemStack jadeFlowerTea(List<ItemStack> ingredients, int amount) {
        int level = getAverageLevel(ingredients);
        double stars = getAverageStars(ingredients);
        ItemStack jadeFlowerTea = ItemCreator.createItem(
                Material.POTION,
                amount,
                MatrixColorAPI.process(JADE_FLOWER_TEA.toColor() + "Jade Flower Tea"),
                List.of(
                        dishLine(level),
                        "",
                        "§7§o(Description tbd)",
                        "",
                        ItemSystem.makeStarLine(stars)
                )
        );
        HashMap<ItemStat, Double> itemStats = new HashMap<>(){{
            for (ItemStack ingredient : ingredients) {
                ItemSystem.getAllStats(ingredient).forEach((key, value) -> merge(key, value, Double::sum));
            }
        }};

        //setFoodStuff(jadeFlowerTea, JADE_FLOWER_TEA, level, stars, itemStats);
        jadeFlowerTea.setData(DataComponentTypes.POTION_CONTENTS, PotionContents.potionContents().potion(PotionType.LUCK));
        jadeFlowerTea.setData(DataComponentTypes.TOOLTIP_DISPLAY, TooltipDisplay.tooltipDisplay().addHiddenComponents(DataComponentTypes.POTION_CONTENTS));
        return jadeFlowerTea;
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

    private static void setFoodStuff(ItemStack food, FoodType foodType, int level, double stars, List<CustomEffect> customEffects) {
        ItemSystem.setItemType(food, ItemType.FOOD);
        ItemSystem.setLevel(food, level);
        ItemSystem.setStars(food, stars);
        ItemSystem.setServings(food, foodType.getServings());
        ItemSystem.setFoodType(food, foodType);
        ItemSystem.setEffects(food, customEffects);
        updateFoodLoreWithStats(food);
        addServingsToLore(food, foodType);
        food.setData(MAX_STACK_SIZE, 1);
        food.setData(FOOD, foodProperties);
    }

    private static void updateFoodLoreWithStats(ItemStack itemStack) {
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

    private static String dishLine(int level) {
        return "§8Lv. " + level + " Dish";
    }

    // returns the average level of every item in the list
    private static int getAverageLevel(List<ItemStack> items) {
        int level = 0;

        for (ItemStack itemStack : items) {
            level += ItemSystem.getLevel(itemStack);
        }

        return level / items.size();
    }

    // returns the average stars of every item in the list
    private static double getAverageStars(List<ItemStack> items) {
        double stars = 0;

        for (ItemStack itemStack : items) {
            stars += ItemSystem.getStars(itemStack);
        }

        return ItemSystem.roundStars(stars / items.size());
    }
}
