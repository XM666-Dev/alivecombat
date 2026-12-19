package com.xm666.alivecombat.compat;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.ToolActions;

public class SpartanWeaponryHandler {
    public static final ToolAction MELEE_BLOCK = ToolAction.get("spartanweaponry:melee_block");

    public static boolean canMeleeBlock(ItemStack stack) {
        return stack.canPerformAction(MELEE_BLOCK);
    }
}
