package com.xm666.alivecombat.compat;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class TaCZHandler {
    public static ResourceLocation GUN = ResourceLocation.fromNamespaceAndPath("tacz", "modern_kinetic_gun");

    public static boolean isGun(ItemStack stack) {
        return stack.getItemHolder().is(GUN);
    }
}
