package com.xm666.alivecombat.handler;

import com.xm666.alivecombat.compat.SpartanWeaponryHandler;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.common.ItemAbilities;

public class HeldAttackHandler {
    public static boolean heldAttack = false;

    public static boolean isUsingUnavailableItem(Player player) {
        var stack = player.getUseItem();
        return stack.canPerformAction(ItemAbilities.SHIELD_BLOCK)
                || SpartanWeaponryHandler.canMeleeBlock(stack);
    }
}
