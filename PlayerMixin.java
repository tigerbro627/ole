package com.example.onelevelenchanting.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.EnchantmentMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Player.class)
public abstract class PlayerMixin {
    @Shadow public AbstractContainerMenu containerMenu;

    /** Enchanting table buttons normally charge 1/2/3 levels; always charge 1. */
    @ModifyVariable(method = "onEnchantmentPerformed", at = @At("HEAD"), argsOnly = true)
    private int onelevel$flatTableCost(int levelCost) {
        return this.containerMenu instanceof EnchantmentMenu ? 1 : levelCost;
    }
}
