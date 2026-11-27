package com.example.onelevelenchanting;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import java.util.Objects;

public final class CostHelper {
    private CostHelper() {}

    /** Flat anvil cost: 1 level per enchantment added/upgraded, +1 if the name changed, minimum 1. */
    public static int anvilCost(ItemStack left, ItemStack result) {
        int cost = 0;
        cost += added(left, result, DataComponents.ENCHANTMENTS);
        cost += added(left, result, DataComponents.STORED_ENCHANTMENTS); // enchanted books
        if (!Objects.equals(left.get(DataComponents.CUSTOM_NAME), result.get(DataComponents.CUSTOM_NAME))) {
            cost += 1; // rename (or clearing a name) is always 1
        }
        return Math.max(1, cost);
    }

    private static int added(ItemStack left, ItemStack result, DataComponentType<ItemEnchantments> type) {
        ItemEnchantments before = left.getOrDefault(type, ItemEnchantments.EMPTY);
        ItemEnchantments after = result.getOrDefault(type, ItemEnchantments.EMPTY);
        int n = 0;
        for (Holder<Enchantment> e : after.keySet()) {
            if (after.getLevel(e) > before.getLevel(e)) n++;
        }
        return n;
    }
}
