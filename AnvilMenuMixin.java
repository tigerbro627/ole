package com.example.onelevelenchanting.mixin;

import com.example.onelevelenchanting.CostHelper;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {
    // Only members declared directly in AnvilMenu can be @Shadow'ed.
    @Shadow @Final private DataSlot cost;

    /** Remove the "Too Expensive!" cap (vanilla refuses at 40 levels). */
    @ModifyConstant(method = "createResult", constant = @Constant(intValue = 40))
    private int onelevel$noTooExpensive(int original) {
        return Integer.MAX_VALUE;
    }

    /** After vanilla builds the result, replace its cost with the flat one. */
    @Inject(method = "createResult", at = @At("TAIL"))
    private void onelevel$flatCost(CallbackInfo ci) {
        // getSlot/broadcastChanges are inherited, so call them through a cast instead of @Shadow.
        AbstractContainerMenu menu = (AbstractContainerMenu) (Object) this;
        ItemStack left = menu.getSlot(0).getItem();
        ItemStack result = menu.getSlot(2).getItem();
        if (left.isEmpty() || result.isEmpty()) return;
        this.cost.set(CostHelper.anvilCost(left, result));
        menu.broadcastChanges();
    }
}
