package io.github.NoOne.nMLItems;

import io.github.NoOne.nMLEffects.CustomEffect;
import io.github.NoOne.nMLItems.enums.*;
import io.github.NoOne.nMLPlayerStats.statSystem.PlayerStat;
import io.github.NoOne.nMLSkills.skillSystem.Skill;
import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

import static io.github.NoOne.nMLItems.enums.ItemType.*;

public class ItemSystem {
    private static NMLItems nmlItems = NMLItems.getInstance();
    private static NamespacedKey itemTypeKey = new NamespacedKey(nmlItems, "item_type"); // item types stored as (type)/(type)/...
    private static NamespacedKey itemStatsKey = new NamespacedKey(nmlItems, "item_stats"); // stats stored as (stat):##/(stat):##/...
    private static NamespacedKey originalNameKey = new NamespacedKey(nmlItems, "original_name");
    private static NamespacedKey usableKey = new NamespacedKey(nmlItems, "usable");
    private static NamespacedKey rarityKey = new NamespacedKey(nmlItems, "rarity");
    private static NamespacedKey levelKey = new NamespacedKey(nmlItems, "level");
    private static NamespacedKey starsKey = new NamespacedKey(nmlItems, "stars");
    private static NamespacedKey seedKey = new NamespacedKey(nmlItems, "seed");
    private static NamespacedKey cropKey = new NamespacedKey(nmlItems, "crop");
    private static NamespacedKey gardenModifierKey = new NamespacedKey(nmlItems, "garden_modifier");
    private static NamespacedKey ingredientKey = new NamespacedKey(nmlItems, "ingredient");
    private static NamespacedKey filledWithKey = new NamespacedKey(nmlItems, "filled_with");
    private static NamespacedKey servingsKey = new NamespacedKey(nmlItems, "servings");
    private static NamespacedKey maxServingsKey = new NamespacedKey(nmlItems, "max_servings");
    private static NamespacedKey foodTypeKey = new NamespacedKey(nmlItems, "food_type");
    private static NamespacedKey effectsKey = new NamespacedKey(nmlItems, "effects"); // effects stored as (stat):##-(seconds)/...
    private static NamespacedKey sweetenedKey = new NamespacedKey(nmlItems, "sweetened");

    public static void setStat(ItemStack itemStack, ItemStat itemStat, double amount) {
        if (!hasStat(itemStack, itemStat)) {
            ItemMeta meta = itemStack.getItemMeta();
            PersistentDataContainer pdc = meta.getPersistentDataContainer();
            String statString = itemStat + ":" + amount;
            String currentStatString;

            if (!pdc.has(itemStatsKey)) { // either set or add to the stat string if the item alr has stats set
                currentStatString = statString;
            } else {
                currentStatString = pdc.get(itemStatsKey, PersistentDataType.STRING) + "/" + statString;
                pdc.remove(itemStatsKey);
            }

            pdc.set(itemStatsKey, PersistentDataType.STRING, currentStatString);
            itemStack.setItemMeta(meta);
        }
    }

    public static void setStats(ItemStack itemStack, HashMap<ItemStat, ? extends Number> stats) {
        for (Map.Entry<ItemStat, ? extends Number> entry : stats.entrySet()) {
            setStat(itemStack, entry.getKey(), entry.getValue().doubleValue());
        }
    }

    public static void setItemType(ItemStack itemStack, ItemType itemType) {
        if (!isItemType(itemStack, itemType)) {
            ItemMeta meta = itemStack.getItemMeta();
            PersistentDataContainer pdc = meta.getPersistentDataContainer();

            if (!pdc.has(itemTypeKey)) { // logic changes if the item alr has its type set or not
                pdc.set(itemTypeKey, PersistentDataType.STRING, itemType.toString());

            } else {
                String typeString = pdc.get(itemTypeKey, PersistentDataType.STRING) + "/" + itemType.toString();
                pdc.remove(itemTypeKey);
                pdc.set(itemTypeKey, PersistentDataType.STRING, typeString);
            }

            itemStack.setItemMeta(meta);
        }
    }

    public static void setItemTypes(ItemStack itemStack, List<ItemType> itemTypes) {
        for (ItemType itemType : itemTypes) {
            setItemType(itemStack, itemType);
        }
    }

    public static void setEffect(ItemStack itemStack, CustomEffect customEffect) {
        ItemMeta itemMeta = itemStack.getItemMeta();
        PersistentDataContainer pdc = itemMeta.getPersistentDataContainer();
        String customEffectString = customEffect.toKeyString();

        if (pdc.has(effectsKey, PersistentDataType.STRING)) { // if the pdc does have the string...
            String effectString = pdc.get(effectsKey, PersistentDataType.STRING);

            if (!effectString.contains(customEffectString)) { // ...but not that effect, then addon to that string
                effectString += "/" + customEffectString;
                pdc.remove(effectsKey);
                pdc.set(effectsKey, PersistentDataType.STRING, effectString);
            }
        } else {
            pdc.set(effectsKey, PersistentDataType.STRING, customEffectString);
        }

        itemStack.setItemMeta(itemMeta);
    }

    public static void setEffects(ItemStack itemStack, List<CustomEffect> customEffects) {
        for (CustomEffect customEffect : customEffects) {
            setEffect(itemStack, customEffect);
        }
    }

    public static void setOriginalName(ItemStack itemStack, String originalName) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(originalNameKey, PersistentDataType.STRING, originalName);
        itemStack.setItemMeta(meta);
    }

    public static void setUsability(ItemStack itemStack, boolean usable) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(usableKey, PersistentDataType.BOOLEAN, usable);
        itemStack.setItemMeta(meta);
    }

    public static void setRarity(ItemStack itemStack, ItemRarity itemRarity) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(rarityKey, PersistentDataType.STRING, itemRarity.toString());
        itemStack.setItemMeta(meta);
    }

    public static void setLevel(ItemStack itemStack, int level) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(levelKey, PersistentDataType.INTEGER, level);
        itemStack.setItemMeta(meta);
    }

    public static void setStars(ItemStack itemStack, double stars) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(starsKey, PersistentDataType.DOUBLE, stars);
        itemStack.setItemMeta(meta);
    }

    public static void setSeedType(ItemStack itemStack, SeedType seedType) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(seedKey, PersistentDataType.STRING, SeedType.toString(seedType));
        itemStack.setItemMeta(meta);
    }

    public static void setCropType(ItemStack itemStack, CropType cropType) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(cropKey, PersistentDataType.STRING, cropType.toString());
        itemStack.setItemMeta(meta);
    }

    public static void setGardenModifier(ItemStack itemStack, GardenModifier gardenModifier) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(gardenModifierKey, PersistentDataType.STRING, gardenModifier.toString());
        itemStack.setItemMeta(meta);
    }

    public static void setIngredientType(ItemStack itemStack, IngredientType ingredientType) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(ingredientKey, PersistentDataType.STRING, ingredientType.toString());
        itemStack.setItemMeta(meta);
    }

    public static void setFilledWithItems(ItemStack itemStack, List<ItemStack> filledItems) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(filledWithKey, PersistentDataType.STRING, Base64.getEncoder().encodeToString(ItemStack.serializeItemsAsBytes(filledItems)));
        itemStack.setItemMeta(meta);
    }

    public static void setServings(ItemStack itemStack, int servings, int maxServings) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(servingsKey, PersistentDataType.INTEGER, servings);
        pdc.set(maxServingsKey, PersistentDataType.INTEGER, maxServings);
        itemStack.setItemMeta(meta);
    }

    public static void setFoodType(ItemStack itemStack, FoodType foodType) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(foodTypeKey, PersistentDataType.STRING, foodType.toString());
        itemStack.setItemMeta(meta);
    }

    public static void setSweetened(ItemStack itemStack) {
        ItemMeta meta = itemStack.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        pdc.set(sweetenedKey, PersistentDataType.BOOLEAN, true);
        itemStack.setItemMeta(meta);
    }

    public static void updateLoreWithStat(ItemStack itemStack, ItemStat itemStat, double value) {
        ItemMeta meta = itemStack.getItemMeta();
        ArrayList<String> lore = new ArrayList<>(meta.hasLore() ? meta.getLore() : new ArrayList<>()){{
            add(makeItemStatString(itemStat, value));
        }};

        meta.setLore(lore);
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        itemStack.setItemMeta(meta);
    }

    public static void updateLoreWithStats(ItemStack itemStack, HashMap<ItemStat, ? extends Number> itemStats) {
        for (Map.Entry<ItemStat, ? extends Number> entry : itemStats.entrySet()) {
            updateLoreWithStat(itemStack, entry.getKey(), entry.getValue().doubleValue());
        }
    }

    // updates the lore with the items effects while respecting its final line (which will be its material stars)
    public static void updateLoreWithEffects(ItemStack itemStack, boolean respectStarLine) {
        ItemMeta meta = itemStack.getItemMeta();
        ArrayList<String> lore = new ArrayList<>(meta.getLore());
        ArrayList<CustomEffect> customEffects = ItemSystem.getAllEffects(itemStack);

        if (customEffects.isEmpty()) return;
        if (respectStarLine) {
            String starString = lore.getLast();

            lore.removeLast();

            for (CustomEffect customEffect : customEffects) {
                lore.add(customEffect.toString());
            }

            lore.addAll(List.of("", starString));
        } else {
            for (CustomEffect customEffect : customEffects) {
                lore.add(customEffect.toString());
            }

            lore.add("");
        }

        meta.setLore(lore);
        itemStack.setItemMeta(meta);
    }

    public static void updateUnusableItemName(ItemStack itemStack, boolean usable) {
        ItemMeta meta = itemStack.getItemMeta();
        String originalName = getOriginalItemName(itemStack);
        String editedName;

        if (!usable) {
            editedName = "§c§m" + ChatColor.stripColor(originalName);
        } else {
            editedName = originalName;
        }

        meta.setDisplayName(editedName);
        itemStack.setItemMeta(meta);
    }

    public static void turnIntoDisplayItem(ItemStack itemStack) {
        ItemMeta itemMeta = itemStack.getItemMeta();
        ArrayList<String> lore = new ArrayList<>(itemMeta.getLore());
        int index = 0;

        for (String line : lore) {
            if (index == lore.size() - 1) {
                lore.set(index, "§6 < §kaaaaa §r§6>");
            } else if (!line.isEmpty()) {
                String originalColor = line.substring(0, 2);
                String replacementLine = ChatColor.stripColor(line);

                replacementLine = replacementLine.replaceAll("\\d+", "§kX§r§8" + originalColor);
                replacementLine = originalColor + replacementLine;
                lore.set(index, replacementLine);
            }

            index++;
        }

        itemMeta.setLore(lore);
        itemStack.setItemMeta(itemMeta);
    }

    public static void addLoreToItem(ItemStack itemStack, List<String> lore) {
        ItemMeta itemMeta = itemStack.getItemMeta();
        ArrayList<String> itemLore = new ArrayList<>(itemMeta.getLore()){{
            addAll(lore);
        }};

        itemMeta.setLore(itemLore);
        itemStack.setItemMeta(itemMeta);
    }

    public static void usableItemCheck(ItemStack itemStack, Player player) {
        boolean usable = isItemUsable(itemStack, player);
        boolean changed = isItemUsable(itemStack) != usable;

        if (changed) { // we don't care if nothing changed about the item's usability
            if (!usable) {
                addLoreToItem(itemStack, List.of(
                        "",
                        "§cYou cannot use",
                        "§cthis item!"
                ));
            } else {
                ItemMeta itemMeta = itemStack.getItemMeta();
                ArrayList<String> itemLore = new ArrayList<>(itemMeta.getLore());

                itemLore.removeAll(List.of(
                        "§cYou cannot use",
                        "§cthis item!"
                ));

                itemLore.removeLast();
                itemMeta.setLore(itemLore);
                itemStack.setItemMeta(itemMeta);
            }

            updateUnusableItemName(itemStack, usable);
            setUsability(itemStack, usable);
        }
    }

    public static String getOriginalItemName(ItemStack itemStack) {
        if (itemStack != null && itemStack.hasItemMeta()) {
            PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

            if (pdc.has(originalNameKey)) {
                return pdc.get(originalNameKey, PersistentDataType.STRING);
            }
        }

        return null;
    }

    public static String makeItemStatString(ItemStat itemStat, double value) {
        String valueString = "" + Math.abs(value);
        String sign = "+ ";

        if (value == (int) value) {
            valueString = "" + Math.abs((int) value);
        }

        if (value == 0) {
            sign = " ";
        } else if (value <= 0) {
            sign = "- ";
        }

        return switch (itemStat) {
            case CRIT_CHANCE, CRIT_DAMAGE -> itemStat.toChatColor() + sign + valueString + "% " + itemStat + " " + itemStat.toEmoji();
            default ->  itemStat.toChatColor() + sign + valueString + " " + itemStat + " " + itemStat.toEmoji();
        };
    }

    public static String makeStarLine(double stars) {
        String emoji = "";

        if (stars == 0.5) {
            emoji = "⯪";
        } else if (stars == 1.0) {
            emoji = "★";
        } else if (stars == 1.5) {
            emoji = "★⯪";
        } else if (stars == 2.0) {
            emoji = "★★";
        } else if (stars == 2.5) {
            emoji = "★★⯪";
        } else if (stars == 3.0) {
            emoji = "★★★";
        } else if (stars == 3.5) {
            emoji = "★★★⯪";
        } else if (stars == 4.0) {
            emoji = "★★★★";
        } else if (stars == 4.5) {
            emoji = "★★★★⯪";
        } else if (stars == 5.0) {
            emoji = "★★★★★";
        }

        return "§6 < " + emoji + " >";
    }

    public static String formatNumber(double value) {
        return new BigDecimal(value).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
    }

    public static int getLevel(ItemStack itemStack) {
        if (itemStack != null && itemStack.hasItemMeta()) {
            PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

            if (pdc.has(levelKey)) {
                return pdc.get(levelKey, PersistentDataType.INTEGER);
            }
        }

        return 0;
    }

    public static int getServings(ItemStack itemStack) {
        if (itemStack != null && itemStack.hasItemMeta()) {
            PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

            if (pdc.has(servingsKey)) {
                return pdc.get(servingsKey, PersistentDataType.INTEGER);
            }
        }

        return 0;
    }

    public static int getMaxServings(ItemStack itemStack) {
        if (itemStack != null && itemStack.hasItemMeta()) {
            PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

            if (pdc.has(maxServingsKey)) {
                return pdc.get(maxServingsKey, PersistentDataType.INTEGER);
            }
        }

        return 0;
    }

    // returns the average level of every item in the list
    public static int getAverageLevel(List<ItemStack> items) {
        int level = 0;

        for (ItemStack itemStack : items) {
            level += ItemSystem.getLevel(itemStack);
        }

        return level / items.size();
    }

    public static double getStatValue(ItemStack itemStack, ItemStat itemStat) {
        if (hasStat(itemStack, itemStat)) {
            PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();
            String statString = pdc.get(itemStatsKey, PersistentDataType.STRING);
            String[] statSplits = statString.split("/"); // stats on the key are stored as (stat):##/(stat):## etc. so each split is its own stat and value

            for (String statSplit : statSplits) {
                if (statSplit.contains(itemStat.toString())) { // if that split is the one for the stat
                    return Double.parseDouble(statSplit.split(":")[1]);
                }
            }
        }

        return 0;
    }

    public static double getTotalDamageOfItem(ItemStack itemStack) {
        HashMap<ItemStat, Double> damageStats = getAllDamageStats(itemStack);
        double totalDamage = 0;

        for (Map.Entry<ItemStat, Double> damageEntry : damageStats.entrySet()) {
            totalDamage += damageEntry.getValue();
        }

        return totalDamage;
    }

    public static double getStars(ItemStack itemStack) {
        if (itemStack != null && itemStack.hasItemMeta()) {
            PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

            if (pdc.has(starsKey, PersistentDataType.DOUBLE)) {
                return pdc.get(starsKey, PersistentDataType.DOUBLE);
            }
        }

        return 0;
    }

    public static double roundNumber(double value) {
        return new BigDecimal(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    // rounds values to the nearest .5, for stars obviously
    public static double roundStars(double value) {
        return Math.round(value * 2) / 2.0;
    }

    // returns the average stars of every item in the list
    public static double getAverageStars(List<ItemStack> items) {
        double stars = 0;

        for (ItemStack itemStack : items) {
            stars += ItemSystem.getStars(itemStack);
        }

        return ItemSystem.roundStars(stars / items.size());
    }

    public static boolean hasStat(ItemStack itemStack, ItemStat itemStat) {
        if (itemStack != null && itemStack.hasItemMeta()) {
            PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

            if (pdc.has(itemStatsKey, PersistentDataType.STRING)) {
                for (String string : pdc.get(itemStatsKey, PersistentDataType.STRING).split("/")) {
                    String statName = string.split(":")[0];

                    if (statName.equals(itemStat.toString())) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public static boolean isItemUsable(ItemStack itemStack, Player player) {
        int itemLevel = getLevel(itemStack);
        Skill skill = Skill.COMBAT;

        if (isItemType(itemStack, HOE)) {
            skill = Skill.FARMING;
        }

        return nmlItems.getSaveSkillsManager().getSkills(player.getUniqueId()).getSkillLevel(skill) >= itemLevel;
    }

    public static boolean isItemUsable(ItemStack itemStack) {
        if (itemStack != null && itemStack.hasItemMeta()) {
            PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

            if (pdc.has(usableKey)) {
                return pdc.get(usableKey, PersistentDataType.BOOLEAN);
            }
        }

        return false;
    }

    public static boolean isItemType(ItemStack itemStack, ItemType itemType) {
        if (itemStack != null && itemStack.hasItemMeta()) {
            PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

            if (pdc.has(itemTypeKey, PersistentDataType.STRING)) {
                return pdc.get(itemTypeKey, PersistentDataType.STRING).contains(itemType.toString());
            }
        }

        return false;
    }

    public static boolean hasDamageStats(ItemStack itemStack) {
        return hasStat(itemStack, ItemStat.PHYSICAL_DAMAGE) ||
                hasStat(itemStack, ItemStat.FIRE_DAMAGE) ||
                hasStat(itemStack, ItemStat.COLD_DAMAGE) ||
                hasStat(itemStack, ItemStat.EARTH_DAMAGE) ||
                hasStat(itemStack, ItemStat.LIGHTNING_DAMAGE) ||
                hasStat(itemStack, ItemStat.AIR_DAMAGE) ||
                hasStat(itemStack, ItemStat.RADIANT_DAMAGE) ||
                hasStat(itemStack, ItemStat.NECROTIC_DAMAGE) ||
                hasStat(itemStack, ItemStat.PURE_DAMAGE);
    }

    public static boolean isEquippable(ItemStack itemStack) {
        return isItemType(itemStack, HELMET) ||
                isItemType(itemStack, CHESTPLATE) ||
                isItemType(itemStack, LEGGINGS) ||
                isItemType(itemStack, BOOTS) ||
                isItemType(itemStack, SHIELD) ||
                isItemType(itemStack, QUIVER);
    }

    public static boolean isWeapon(ItemStack itemStack) {
        return isItemType(itemStack, SWORD) ||
                isItemType(itemStack, DAGGER) ||
                isItemType(itemStack, AXE) ||
                isItemType(itemStack, HAMMER) ||
                isItemType(itemStack, SPEAR) ||
                isItemType(itemStack, GLOVE) ||
                isItemType(itemStack, BOW) ||
                isItemType(itemStack, WAND) ||
                isItemType(itemStack, STAFF) ||
                isItemType(itemStack, CATALYST);
    }

    public static boolean hasLevelKey(ItemStack itemStack) {
        if (itemStack == null || !itemStack.hasItemMeta()) return false;

        return itemStack.getItemMeta().getPersistentDataContainer().has(levelKey);
    }

    public static boolean hasOriginalNameKey(ItemStack itemStack) {
        if (itemStack == null || !itemStack.hasItemMeta()) return false;

        return itemStack.getItemMeta().getPersistentDataContainer().has(originalNameKey);
    }

    public static boolean hasFilledWithKey(ItemStack itemStack) {
        if (itemStack == null || !itemStack.hasItemMeta()) return false;

        return itemStack.getItemMeta().getPersistentDataContainer().has(filledWithKey);
    }

    public static boolean isSweetened(ItemStack itemStack) {
        if (itemStack == null || !itemStack.hasItemMeta()) return false;

        return itemStack.getItemMeta().getPersistentDataContainer().has(sweetenedKey);
    }

    public static ArrayList<CustomEffect> getAllEffects(ItemStack itemStack) {
        ArrayList<CustomEffect> effects = new ArrayList<>();

        if (itemStack != null && itemStack.hasItemMeta()) {
            PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

            if (pdc.has(effectsKey, PersistentDataType.STRING)) {
                String effectsString = pdc.get(effectsKey, PersistentDataType.STRING);

                for (String effect : effectsString.split("/")) {
                    String[] splits = effect.split("[:#]");

                    effects.add(new CustomEffect(PlayerStat.fromString(splits[0]), Double.parseDouble(splits[1]), Integer.parseInt(splits[2])));
                }
            }
        }

        return effects;
    }

    public static ArrayList<ItemType> getAllItemTypes(ItemStack itemStack) {
        ArrayList<ItemType> itemTypes = new ArrayList<>();

        if (itemStack != null && itemStack.hasItemMeta()) {
            PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

            if (pdc.has(itemTypeKey)) {
                for (String string : pdc.get(itemTypeKey, PersistentDataType.STRING).split("/")) {
                    itemTypes.add(ItemType.fromString(string));
                }
            }
        }

        return itemTypes;
    }

    // returns an arraylist of all the given effects, such that all duplicate stat effects have their totals added and their times averaged into one effect
    public static ArrayList<CustomEffect> averageEffects(List<CustomEffect> customEffects) {
        ArrayList<CustomEffect> averagedEffects = new ArrayList<>();
        HashMap<PlayerStat, ArrayList<CustomEffect>> duplicates = new HashMap<>();

        // all of this is for setting the duplicate effects that need to be averaged
        for (CustomEffect effect : customEffects) {
            PlayerStat playerStat = effect.getPlayerStat();
            boolean itShouldGoOnTheDuplicateMap = false;

            if (duplicates.containsKey(playerStat)) { // if the map of duplicates alr has the player stat then it goes on the map
                itShouldGoOnTheDuplicateMap = true;
            } else { // if it doesnt then check every other effect on the map to see if it has the same stat
                int index = customEffects.indexOf(effect);

                // would use a for loop here but the dupe clause is only for not triggering on the effect itself not for .equals() normally
                for (int i = 0; i < customEffects.size(); i++) {
                    if (i != index && customEffects.get(i).getPlayerStat() == effect.getPlayerStat()) {
                        itShouldGoOnTheDuplicateMap = true;
                        break;
                    }
                }
            }

            if (itShouldGoOnTheDuplicateMap) {
                ArrayList<CustomEffect> existingEffects = duplicates.getOrDefault(playerStat, new ArrayList<>());

                existingEffects.add(effect);
                duplicates.put(playerStat, existingEffects);
            } else {
                averagedEffects.add(effect); // it's not a duplicate effect, it can just be added on the arraylist by itself
            }
        }

        // averaging all the duplicate effects
        for (Map.Entry<PlayerStat, ArrayList<CustomEffect>> entry : duplicates.entrySet()) {
            PlayerStat playerStat = entry.getKey();
            ArrayList<CustomEffect> existingEffects = entry.getValue();
            int size = existingEffects.size();
            double statTotal = 0;
            int time = 0;

            for (CustomEffect effect : existingEffects) {
                statTotal += effect.getChange();
                time += effect.getSeconds();
            }

            statTotal = ItemSystem.roundNumber(statTotal);
            time /= size;
            averagedEffects.add(new CustomEffect(playerStat, statTotal, time));
        }

        averagedEffects = new ArrayList<>(sortEffects(averagedEffects));
        return averagedEffects;
    }

    // sort the effects by value, highest first
    public static List<CustomEffect> sortEffects(List<CustomEffect> customEffects) {
        customEffects.sort(Comparator.comparingDouble(CustomEffect::getChange).reversed());

        return customEffects;
    }

    public static HashMap<ItemStat, Double> getAllStats(ItemStack itemStack) {
        return new HashMap<>(){{
            for (ItemStat itemStat : ItemStat.values()) {
                if (hasStat(itemStack, itemStat)) {
                    put(itemStat, getStatValue(itemStack, itemStat));
                }
            }
        }};
    }

    public static HashMap<ItemStat, Double> getAllDamageStats(ItemStack itemStack) {
        HashMap<ItemStat, Double> damageStats = new HashMap<>();

        if (!hasDamageStats(itemStack)) return damageStats;

        for (ItemStat itemStat : ItemStat.values()) {
            if (hasStat(itemStack, itemStat)) {
                damageStats.put(itemStat, getStatValue(itemStack, itemStat));
            }
        }

        return damageStats;
    }

    public static HashMap<PlayerStat, Double> convertItemStatsToPlayerStats(ItemStack itemStack) {
        return new HashMap<>(){{
            for (Entry<ItemStat, Double> statEntry : getAllStats(itemStack).entrySet()) {
                put(statEntry.getKey().toPlayerStat(), statEntry.getValue());
            }
        }};
    }

    public static HashMap<ItemStat, Double> multiplyAllDamageStats(ItemStack itemStack, double multiplier) {
        HashMap<ItemStat, Double> multipliedDamage = getAllDamageStats(itemStack);

        for (Map.Entry<ItemStat, Double> damageEntry : multipliedDamage.entrySet()) {
            damageEntry.setValue(damageEntry.getValue() * multiplier);
        }

        return multipliedDamage;
    }

    // sorts stats from highest to lowest value
    public static <T extends Number & Comparable<T>> LinkedHashMap<ItemStat, T> sortStats(HashMap<ItemStat, T> itemStats) {
        LinkedHashMap<ItemStat, T> sortedStats = new LinkedHashMap<>();
        List<Map.Entry<ItemStat, T>> entryList = new ArrayList<>(itemStats.entrySet());

        entryList.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        for (Map.Entry<ItemStat, T> entry : entryList) {
            sortedStats.put(entry.getKey(), entry.getValue());
        }

        return sortedStats;
    }

    public static ItemRarity getItemRarity(ItemStack itemStack) {
        PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

        if (pdc.has(rarityKey, PersistentDataType.STRING)) {
            return ItemRarity.fromString(pdc.get(itemTypeKey, PersistentDataType.STRING));
        }

        return null;
    }

    public static IngredientType getIngredientType(ItemStack itemStack) {
        PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

        if (pdc.has(ingredientKey)) {
            return IngredientType.fromString(pdc.get(ingredientKey, PersistentDataType.STRING));
        }

        return null;
    }

    public static SeedType getSeedType(ItemStack itemStack) {
        PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

        if (pdc.has(seedKey)) {
            return SeedType.fromString(pdc.get(seedKey, PersistentDataType.STRING));
        }

        return null;
    }

    public static CropType getCropType(ItemStack itemStack) {
        PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

        if (pdc.has(cropKey)) {
            return CropType.fromString(pdc.get(cropKey, PersistentDataType.STRING));
        }

        return null;
    }

    public static GardenModifier getGardenModifierType(ItemStack itemStack) {
        PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

        if (pdc.has(gardenModifierKey)) {
            return GardenModifier.fromString(pdc.get(gardenModifierKey, PersistentDataType.STRING));
        }

        return null;
    }

    public static FoodType getFoodType(ItemStack itemStack) {
        PersistentDataContainer pdc = itemStack.getItemMeta().getPersistentDataContainer();

        if (pdc.has(foodTypeKey)) {
            return FoodType.fromString(pdc.get(foodTypeKey, PersistentDataType.STRING));
        }

        return null;
    }

    public static NamespacedKey getFilledWithKey() {
        return filledWithKey;
    }
}
