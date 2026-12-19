package com.xm666.alivecombat.handler;

import com.xm666.alivecombat.compat.SpartanWeaponryHandler;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.ToolActions;

public class HeldAttackHandler {
    public static boolean heldAttack = false;

    public static boolean isUsingUnavailableItem(Player player) {
        var stack = player.getUseItem();
        return stack.canPerformAction(ToolActions.SHIELD_BLOCK)
                || SpartanWeaponryHandler.canMeleeBlock(stack);
    }
}
