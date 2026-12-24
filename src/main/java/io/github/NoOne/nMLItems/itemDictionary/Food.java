package io.github.NoOne.nMLItems.itemDictionary;

import io.github.NoOne.nMLEffects.CustomEffect;
import io.github.NoOne.nMLItems.ItemCreator;
import io.github.NoOne.nMLItems.ItemSystem;
import io.github.NoOne.nMLItems.enums.FoodType;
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

import java.util.ArrayList;
import java.util.List;

import static io.github.NoOne.nMLItems.enums.FoodType.JADE_FLOWER_TEA;
import static io.github.NoOne.nMLItems.enums.FoodType.RHUBARB_PIE;
import static io.papermc.paper.datacomponent.DataComponentTypes.*;

// note: keep in mind Consumable.builder(), might be handy later for snacks
public class Food {
    private static FoodProperties foodProperties = FoodProperties.food().canAlwaysEat(true).nutrition(0).saturation(0).build();

    public static ItemStack rhubarbPie(ItemStack filledPieCrust, int amount) {
        List<ItemStack> filledItems = List.of(Ingredients.getAllItemsInPieCrust(filledPieCrust));
        ArrayList<CustomEffect> customEffects = ItemSystem.averageEffects(new ArrayList<>(){{
            for (ItemStack itemStack : filledItems) {
                addAll(ItemSystem.getAllEffects(itemStack));
            }

            addAll(ItemSystem.getAllEffects(filledPieCrust));
        }});
        int level = ItemSystem.getAverageLevel(filledItems);
        double stars = ItemSystem.getAverageStars(filledItems);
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

        setFoodStuff(rhubarbPie, RHUBARB_PIE, level, stars, customEffects);
        rhubarbPie.setData(ITEM_MODEL, new NamespacedKey("nml", "rhubarb_pie"));
        return rhubarbPie;
    }

    public static ItemStack jadeFlowerTea(List<ItemStack> ingredients, int amount) {
        int level = ItemSystem.getAverageLevel(ingredients);
        double stars = ItemSystem.getAverageStars(ingredients);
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
        ArrayList<CustomEffect> customEffects = ItemSystem.averageEffects(new ArrayList<>(){{
            for (ItemStack itemStack : ingredients) {
                addAll(ItemSystem.getAllEffects(itemStack));
            }
        }});

        setFoodStuff(jadeFlowerTea, JADE_FLOWER_TEA, level, stars, customEffects);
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
        ItemSystem.updateLoreWithEffects(food, true);
        addServingsToLore(food, foodType);
        food.setData(MAX_STACK_SIZE, 1);
        food.setData(FOOD, foodProperties);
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
}
