package com.xm666.alivecombat.compat;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.ItemAbility;

public class SpartanWeaponryHandler {
    public static final ItemAbility MELEE_BLOCK = ItemAbility.get("spartan_weaponry_unofficial:melee_block");

    public static boolean canMeleeBlock(ItemStack stack) {
        return stack.canPerformAction(MELEE_BLOCK);
    }
}
