package io.github.NoOne.nMLItems.itemDictionary;

import io.github.NoOne.nMLItems.enums.ItemRarity;
import io.github.NoOne.nMLItems.enums.ItemType;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class NameGenerator {
    public static String generateItemName(ItemType type, ItemType type2, ItemRarity rarity) {
        ArrayList<String> possibleAdjectives = new ArrayList<>(){{ // all the possible adjectives a name can have
            addAll(List.of("Violent", "Gay"));
        }};
        ArrayList<String> possibleNames = new ArrayList<>(){{ // all the possible names
            if (Arrays.stream(ItemType.getAllArmorTypes()).toList().contains(type)) {
                add("Drip");
            }
            
            if (Arrays.stream(ItemType.getAllWeaponTypes()).toList().contains(type)) { // weapon types
                addAll(List.of("Codebreaker", "Enforcer", "Meanie", "Lover", "Blood Drinker", "Violence", "Executioner"));
            }
        }};
        HashMap<String, String> incompatibleAdjectives = new HashMap<>(){{ // for adjectives that are incompatible with one another
            // UNCOMMON
            put("Reen", "Green");

            // RARE
            put("Aqua", "Aquamarine");
            put("Blueb", "Blue");
        }};
        List<String> secondaryAdjectives = List.of( // for adjectives that shouldn't be the first one (RARE/MYTHICAL ONLY)
                "Aqua", "Aquamarine", "Blueb", "Blue", "Cool", "Beloved"
        );
        
        String[] nameSegments = null;

        // possible adjectives
        switch (rarity) {
            case COMMON -> {
                nameSegments = new String[2];
                possibleAdjectives.addAll(List.of("Garbage", "Awful", "Pitiful", "You Deserve This", "Disgusting", "Be Better,",
                        "Babies' First", "Oh God That", "Rotten", "Poor", "Degrading", "Forgotten", "Racist", "Not Your Average", "Beguiled", "Exiled", "Rusty",
                        "Nobodies'", "Cheap", "Cringe", "Blackened", "Disappointing", "Tarnished", "The Worst", "Pitiful", "Gross", "F*cked", "Damned", "Wooden", "Old",
                        "Ancient", "Dusty", "Musty", "Rank", "F*ck That", "Unstable", "Moldy", "Broken", "Narcissistic", "Annoying", "Shoddy", "Upside-down",
                        "Inside-out", "Stone", "Crusty", "Banished", "Pawn's", "Enslaved", "Terrible", "Ill", "Sickening", "Abhorrent", "Grayscale", "Grey", "Gray",
                        "Shredded", "Torn Apart", "A Fool's", "Tricked", "Hoodwinked", "Bloodied", "Bruised", "Banged Up", "F*cked Up", "Toy", "Chopped", "Abused"));
            }
            case UNCOMMON -> {
                nameSegments = new String[2];
                possibleAdjectives.addAll(List.of("Alright", "Lifelong", "Based", "Neato", "Goofy Ass", "Nobodies'", "Knave's", "Swood", "Reen",
                        "Green", "Copper", "Usable", "Decent", "Okay", "Balanced", "Rook's", "Bashful", "Iron-Clad", "Stalwart", "Good Enough", "Just Okay",
                        "Bouncy", "Jiggly"));
            }
            case RARE -> {
                nameSegments = new String[3];
                possibleAdjectives.addAll(List.of("Pretty Good", "Solid", "Well-Made", "Lifelong", "Based", "Almost Mythical", "Neato",
                        "Goofy Ass", "Nobodies'", "Blueb", "Cool", "Aqua", "Aquamarine", "Blue", "Close Enough", "Beloved", "Knight's", "Bishop's", "Blessed",
                        "Exalted", "Iron-Clad", "Stalwart", "Beautiful"));
            }
            case MYTHICAL -> {
                nameSegments = new String[3];
                possibleAdjectives.addAll(List.of("Amazing", "Godly", "King's", "Queen's", "Fabled", "Based", "Legendary", "Goofy Ass",
                        "Nobodies'", "Perfect", "Faceguy's", "Facelady's", "Purple", "Epic", "Awesome", "Adorned", "Golden", "Beloved", "Blessed", "Exalted",
                        "Empyrean", "Loved", "Stalwart", "Beautiful"));
            }
        }

        // possible names
        switch (type) {
            case SWORD -> {
                possibleNames.addAll(List.of("Sword", "Seax", "Scimitar", "Bigger Knife", "Falchion", "Long Sword", "Katana", "Sord", "Rapier"));

                switch (rarity) {
                    case COMMON -> possibleNames.add("Bastard Sword");
                    case MYTHICAL -> possibleNames.add("Dragon Slayer");
                }
            }
            case DAGGER -> {
                possibleNames.addAll(List.of("Dagger", "Knife", "Cutlery", "Razor", "Beard Splitter", "Box Cutter", "Black Shard", "Shank", "Shiv",
                        "Black Knife", "Hokey-Pokey"));

                switch (rarity) {
                    case COMMON -> possibleNames.add("Butter Knife");
                }
            }
            case AXE -> possibleNames.addAll(List.of("Axe", "Cleaver", "Battle Axe", "Tomahawk", "Chopper", "Box Cutter", "Adze", "Rude Buster"));
            case HAMMER -> possibleNames.addAll(List.of("Squeaky Toy", "Blunt", "Mallet", "Bonker", "Hammer", "Piko Piko", "Spike Ball", "Ham-mer",
                    "War Hammer", "Judge", "Jury"));
            case SPEAR -> {
                possibleNames.addAll(List.of("Giant Arrow", "Javelin", "Spear", "Spork", "Pointer", "Lance", "Pike", "Harpoon", "Skewer"));

                switch (rarity) {
                    case COMMON -> possibleNames.addAll(List.of("Overcompensator", "2 Inches"));
                    case MYTHICAL -> possibleNames.add("6 Inches");
                }
            }
            case GLOVE -> possibleNames.addAll(List.of("Jawbreaker", "TKO", "Rock 'Em", "Sock 'Em", "Failure", "Gloves"));
            case BOW -> possibleNames.addAll(List.of("Bow", "Peashooter", "Fling Sling", "...Gun?", "Yeet Cannon", "Pew Pew Pew", "Sharpshooter", "Marksman"));
            case WAND -> possibleNames.addAll(List.of("Wand", "Rabbit Maker", "Boom Stick"));
            case STAFF -> possibleNames.addAll(List.of("Staff", "Walking Stick", "Cane"));
            case CATALYST -> possibleNames.addAll(List.of("Catalyst", "Grimoire", "Reading Material", "Textbook", "Smut", "Novel", "Comic"));
            case SHIELD -> possibleNames.addAll(List.of("Shield", "Buckler", "Kite", "Wall", "Aegis", "Plank"));
            case QUIVER -> possibleNames.addAll(List.of("Quiver", "Stick Bag", "Holster"));
            case HOE -> possibleNames.addAll(List.of("Hoe", "Krystal", "Reaper"));
            case LIGHT -> {
                switch (type2) {
                    case HELMET -> possibleNames.addAll(List.of("Cap", "Hat"));
                    case CHESTPLATE -> possibleNames.addAll(List.of("Shirt", "Tunic", "Robe"));
                    case LEGGINGS -> possibleNames.addAll(List.of("Pants", "GYATT", "Leggings"));
                    case BOOTS -> possibleNames.addAll(List.of("Shoes", "Loafers"));
                }
            }
            case MEDIUM -> {
                switch (type2) {
                    case HELMET -> possibleNames.addAll(List.of("Coif", "Aventail"));
                    case CHESTPLATE -> possibleNames.addAll(List.of("Hauberk"));
                    case LEGGINGS -> possibleNames.addAll(List.of("Chausses", "GYATT", "Leggings"));
                    case BOOTS -> possibleNames.addAll(List.of("Paleos"));
                }
            }
            case HEAVY -> {
                switch (type2) {
                    case HELMET -> possibleNames.addAll(List.of("Helmet"));
                    case CHESTPLATE -> possibleNames.addAll(List.of("Chestplate"));
                    case LEGGINGS -> possibleNames.addAll(List.of("Chausses", "GYATT", "Leggings"));
                    case BOOTS -> possibleNames.addAll(List.of("Boots"));
                }
            }
        }      
        
        // vv choosing adjectives vv
        // saving which of the adjectives from the secondary adjectives list above to add back into the selection pool later
        ArrayList<String> finalPossibleAdjectives = possibleAdjectives;
        ArrayList<String> possibleSecondaryAdjectives = new ArrayList<>(){{
            for (String string : secondaryAdjectives) {
                if (finalPossibleAdjectives.contains(string)) {
                    add(string);
                }
            }
        }};

        for (int i = 0; i < nameSegments.length - 1; i++) {
            if (i > 0) { // make sure that belonging adjectives can only be the first adjective of the item
                possibleAdjectives.removeIf(s -> s.contains("'s"));
                possibleAdjectives.removeIf(s -> s.contains("s'"));
                possibleAdjectives.addAll(possibleSecondaryAdjectives); // also add back the secondary adjectives
            } else { // remove the secondary adjectives if it isnt the first adjective on the name
                if (nameSegments.length > 2) {
                    possibleAdjectives.removeAll(secondaryAdjectives);
                }
            }

            // remove any incompatible adjectives by checking if their pair are in the name
            for (Map.Entry<String, String> entry : incompatibleAdjectives.entrySet()) {
                if (Arrays.stream(nameSegments).toList().contains(entry.getKey())) {
                    possibleAdjectives.remove(entry.getValue());
                } else if (Arrays.stream(nameSegments).toList().contains(entry.getValue())) {
                    possibleAdjectives.remove(entry.getKey());
                }
            }

            for (String s : nameSegments) { // dupe clause
                if (s != null) {
                    possibleAdjectives.remove(s);
                }
            }

            // saving that adjective
            nameSegments[i] = possibleAdjectives.get(ThreadLocalRandom.current().nextInt(possibleAdjectives.size()));
        }

        // choosing name
        nameSegments[nameSegments.length - 1] = possibleNames.get(ThreadLocalRandom.current().nextInt(possibleNames.size()));

        // finalizing name
        String name = rarity.toChatColor();

        for (int i = 0; i < nameSegments.length; i++) {
            if (i == nameSegments.length - 1) {
                name += nameSegments[i];
            } else {
                name += nameSegments[i] + " ";
            }
        }

        return name;
    }
}
