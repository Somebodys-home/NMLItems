package io.github.NoOne.nMLItems.enums;

import org.bukkit.Material;

public enum ItemType {
    // weapon types
    SWORD,
    DAGGER,
    AXE,
    HAMMER,
    SPEAR,
    GLOVE,
    BOW,
    WAND,
    STAFF,
    CATALYST,

    // armor types
    HELMET,
    CHESTPLATE,
    LEGGINGS,
    BOOTS,
    LIGHT,
    MEDIUM,
    HEAVY,

    // offhand items
    SHIELD,
    QUIVER,

    // tools
    HOE,

    // farming
    SEED,
    CROP,
    GARDEN_MODIFIER,

    // cooking
    INGREDIENT,
    FOOD,

    MISC;

    @Override
    public String toString() {
        return switch (this) {
            case SWORD -> "Sword";
            case DAGGER -> "Dagger";
            case AXE -> "Axe";
            case HAMMER -> "Hammer";
            case SPEAR -> "Spear";
            case GLOVE -> "Glove";
            case BOW -> "Bow";
            case WAND -> "Wand";
            case STAFF -> "Staff";
            case CATALYST -> "Catalyst";
            case HELMET -> "Helmet";
            case CHESTPLATE -> "Chestplate";
            case LEGGINGS -> "Leggings";
            case BOOTS -> "Boots";
            case LIGHT -> "Light";
            case MEDIUM -> "Medium";
            case HEAVY -> "Heavy";
            case SHIELD -> "Shield";
            case QUIVER -> "Quiver";
            case HOE -> "Hoe";
            case SEED -> "Seed";
            case CROP -> "Crop";
            case GARDEN_MODIFIER -> "Garden Modifier";
            case INGREDIENT -> "Ingredient";
            case FOOD -> "Food";
            case MISC -> "Misc";
        };
    }

    public Material toMaterial() {
        return switch (this) {
            case SWORD -> Material.IRON_SWORD;
            case DAGGER -> Material.WOODEN_SWORD;
            case AXE -> Material.IRON_AXE;
            case HAMMER -> Material.MACE;
            case SPEAR -> Material.IRON_SPEAR;
            case GLOVE -> Material.RED_WOOL;
            case BOW -> Material.BOW;
            case WAND -> Material.STICK;
            case STAFF -> Material.WOODEN_HOE;
            case CATALYST -> Material.ENCHANTED_BOOK;
            case SHIELD -> Material.SHIELD;
            case QUIVER -> Material.ARROW;
            case HOE -> Material.IRON_HOE;
            default -> null;
        };
    }

    public static Material toMaterial(ItemType weight, ItemType type) {
        return switch (weight) {
            case LIGHT -> switch (type) {
                case HELMET -> Material.LEATHER_HELMET;
                case CHESTPLATE -> Material.LEATHER_CHESTPLATE;
                case LEGGINGS -> Material.LEATHER_LEGGINGS;
                case BOOTS -> Material.LEATHER_BOOTS;
                default -> null;
            };
            case MEDIUM -> switch (type) {
                case HELMET -> Material.CHAINMAIL_HELMET;
                case CHESTPLATE -> Material.CHAINMAIL_CHESTPLATE;
                case LEGGINGS -> Material.CHAINMAIL_LEGGINGS;
                case BOOTS -> Material.CHAINMAIL_BOOTS;
                default -> null;
            };
            case HEAVY -> switch (type) {
                case HELMET -> Material.IRON_HELMET;
                case CHESTPLATE -> Material.IRON_CHESTPLATE;
                case LEGGINGS -> Material.IRON_LEGGINGS;
                case BOOTS -> Material.IRON_BOOTS;
                default -> null;
            };
            default -> null;
        };
    }

    public static ItemType fromString(String string) {
        return switch (string.toLowerCase()) { // have to do this for the generate weapon command
            case "sword" -> SWORD;
            case "dagger" -> DAGGER;
            case "axe" -> AXE;
            case "hammer" -> HAMMER;
            case "spear" -> SPEAR;
            case "glove" -> GLOVE;
            case "bow" -> BOW;
            case "wand" -> WAND;
            case "staff" -> STAFF;
            case "catalyst" -> CATALYST;
            case "helmet" -> HELMET;
            case "chestplate" -> CHESTPLATE;
            case "leggings" -> LEGGINGS;
            case "boots" -> BOOTS;
            case "light" -> LIGHT;
            case "medium" -> MEDIUM;
            case "heavy" -> HEAVY;
            case "shield" -> SHIELD;
            case "quiver" -> QUIVER;
            case "hoe" -> HOE;
            case "seed" -> SEED;
            case "crop" -> CROP;
            case "garden modifier" -> GARDEN_MODIFIER;
            case "ingredient" -> INGREDIENT;
            case "food" -> FOOD;
            case "misc" -> MISC;
            default -> null;
        };
    }

    public static ItemType[] getAllWeaponTypes() {
        return new ItemType[]{SWORD, DAGGER, AXE, HAMMER, SPEAR, GLOVE, BOW, WAND, STAFF, CATALYST};
    }

    public static ItemType[] getAllArmorTypes() {
        return new ItemType[]{HELMET, CHESTPLATE, LEGGINGS, BOOTS};
    }
}
