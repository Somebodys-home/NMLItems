package io.github.NoOne.nMLItems.itemDictionary;

import io.github.NoOne.nMLItems.ItemCreator;
import io.github.NoOne.nMLItems.ItemSystem;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;

import static io.github.NoOne.nMLItems.enums.ItemType.MISC;

public class Miscellaneous {
    public static ItemStack burntFood(ItemStack previousFood) {
        String name = ChatColor.stripColor(previousFood.getItemMeta().getDisplayName());
        ItemStack burntFood = ItemCreator.createItem(
                Material.GUNPOWDER,
                previousFood.getAmount(),
                "§7Burnt " + name,
                List.of(
                        "§8Lv. §kX §r§8Mistake",
                        "",
                        "§7§oBe ashamed.",
                        "",
                        "§6 < §kxxxxx §r§6>"
                )
        );

        ItemSystem.setItemType(burntFood, MISC);
        return burntFood;
    }
}
