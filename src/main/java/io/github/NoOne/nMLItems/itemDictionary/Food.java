package io.github.NoOne.nMLItems.itemDictionary;

import io.github.NoOne.nMLEffects.CustomEffect;
import io.github.NoOne.nMLItems.ItemCreator;
import io.github.NoOne.nMLItems.ItemSystem;
import io.github.NoOne.nMLItems.enums.FoodType;
import io.github.NoOne.nMLItems.enums.ItemType;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.FoodProperties;
import io.papermc.paper.datacomponent.item.TooltipDisplay;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

import static io.github.NoOne.nMLItems.enums.FoodType.JADE_FLOWER_TEA;
import static io.github.NoOne.nMLItems.enums.FoodType.RHUBARB_PIE;
import static io.papermc.paper.datacomponent.DataComponentTypes.*;

// note: keep in mind Consumable.builder(), might be handy later for snacks
public class Food {
    private static FoodProperties foodProperties = FoodProperties.food().canAlwaysEat(true).nutrition(0).saturation(0).build();

    public static ItemStack rhubarbPie(ItemStack filledPieCrust, int amount) {
        FoodType foodType = RHUBARB_PIE;
        List<ItemStack> filledItems = List.of(Ingredients.getAllItemsInPieCrust(filledPieCrust));
        int level = ItemSystem.getAverageLevel(filledItems);
        double stars = ItemSystem.getAverageStars(filledItems);
        ItemStack rhubarbPie = ItemCreator.createItem(
                Material.APPLE,
                amount,
                foodType.toItemName(),
                List.of(
                        dishLine(level),
                        "",
                        "§7§oThe gap moe of baked food;",
                        "§7§oonce prickly, now made sweet.",
                        "",
                        ItemSystem.makeStarLine(stars)
                )
        );
        ArrayList<CustomEffect> customEffects = ItemSystem.averageEffects(new ArrayList<>(){{
            for (ItemStack itemStack : filledItems) {
                addAll(ItemSystem.getAllEffects(itemStack));
            }

            addAll(ItemSystem.getAllEffects(filledPieCrust));
        }});

        setFoodStuff(rhubarbPie, foodType, level, stars, customEffects);
        rhubarbPie.setData(ITEM_MODEL, new NamespacedKey("nml", "rhubarb_pie"));
        return rhubarbPie;
    }

    public static ItemStack jadeFlowerTea(List<ItemStack> ingredients, int amount) {
        FoodType foodType = JADE_FLOWER_TEA;
        int level = ItemSystem.getAverageLevel(ingredients);
        double stars = ItemSystem.getAverageStars(ingredients);
        ItemStack jadeFlowerTea = ItemCreator.createItem(
                Material.POTION,
                amount,
                foodType.toItemName(),
                List.of(
                        drinkLine(level),
                        "",
                        "§7§o(I still havent come up with a",
                        "§7§odescription yet LMAOOOOO)",
                        "",
                        ItemSystem.makeStarLine(stars)
                )
        );
        ArrayList<CustomEffect> customEffects = ItemSystem.averageEffects(new ArrayList<>(){{
            for (ItemStack itemStack : ingredients) {
                addAll(ItemSystem.getAllEffects(itemStack));
            }
        }});

        setFoodStuff(jadeFlowerTea, foodType, level, stars, customEffects);
        jadeFlowerTea.setData(DataComponentTypes.POTION_CONTENTS, foodType.getPotionContents());
        jadeFlowerTea.setData(DataComponentTypes.TOOLTIP_DISPLAY, TooltipDisplay.tooltipDisplay().addHiddenComponents(DataComponentTypes.POTION_CONTENTS));
        return jadeFlowerTea;
    }

    public static ItemStack sweetJadeFlowerTea(List<CustomEffect> customEffects, int level, double stars, int amount) {
        FoodType foodType = JADE_FLOWER_TEA;
        ItemStack jadeFlowerTea = ItemCreator.createItem(
                Material.POTION,
                amount,
                foodType.toItemName(),
                List.of(
                        drinkLine(level),
                        "",
                        "§7§o(I still havent come up with a",
                        "§7§odescription yet LMAOOOOO)",
                        "",
                        ItemSystem.makeStarLine(stars)
                )
        );

        setFoodStuff(jadeFlowerTea, foodType, level, stars, customEffects);
        ItemSystem.setSweetened(jadeFlowerTea);
        jadeFlowerTea.setData(DataComponentTypes.POTION_CONTENTS, foodType.getPotionContents());
        jadeFlowerTea.setData(DataComponentTypes.TOOLTIP_DISPLAY, TooltipDisplay.tooltipDisplay().addHiddenComponents(DataComponentTypes.POTION_CONTENTS));
        return jadeFlowerTea;
    }

    public static ItemStack makeDefaultItem(FoodType foodType) {
        ItemStack pieCrust = Ingredients.pieCrust(List.of(Ingredients.bottleOfWater(1, 1, 1)), 1);

        return switch (foodType) {
            case RHUBARB_PIE -> Food.rhubarbPie(
                    Ingredients.filledPieCrust(List.of(
                            Crops.rhubarb(1, 1, 1, false),
                            Crops.rhubarb(1, 1, 1, false),
                            Ingredients.sugar(Crops.sugarCane(1, 1, 1, false), 1)
                    ), Ingredients.bakedPieCrust(pieCrust)), 1);
            case JADE_FLOWER_TEA -> Food.jadeFlowerTea(List.of(
                    Crops.jadeFlower(1, 1, 1),
                    Crops.jadeFlower(1, 1, 1),
                    Crops.jadeFlower(1, 1, 1),
                    Ingredients.bottleOfWater(1, 1, 1)
            ), 1);
        };
    }

    private static void setFoodStuff(ItemStack food, FoodType foodType, int level, double stars, List<CustomEffect> customEffects) {
        int servings = foodType.getDefaultServings();

        ItemSystem.setItemType(food, ItemType.FOOD);
        ItemSystem.setLevel(food, level);
        ItemSystem.setStars(food, stars);
        ItemSystem.setServings(food, servings, servings);
        ItemSystem.setFoodType(food, foodType);
        ItemSystem.setEffects(food, ItemSystem.sortEffects(customEffects));
        ItemSystem.updateLoreWithEffects(food, true);
        addServingsToLore(food, servings);
        food.setData(MAX_STACK_SIZE, 1);
        food.setData(FOOD, foodProperties);
    }

    private static void addServingsToLore(ItemStack itemStack, int servings) {
        ItemMeta meta = itemStack.getItemMeta();
        ArrayList<String> lore = new ArrayList<>(meta.getLore());
        String starString = lore.getLast();
        String servingsString = "§e§oServings: " + servings + "/" + servings;

        lore.removeLast();
        lore.addAll(List.of(servingsString, "", starString));
        meta.setLore(lore);
        itemStack.setItemMeta(meta);
    }

    private static String dishLine(int level) {
        return "§8Lv. " + level + " Dish";
    }

    private static String drinkLine(int level) {
        return "§8Lv. " + level + " Drink";
    }
}
