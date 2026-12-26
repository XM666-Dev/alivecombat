package com.xm666.alivecombat;

import net.minecraftforge.common.ForgeConfigSpec;

public class MixinConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue AUTO_ATTACK_ENABLED =
            ConfigComments.withComment(BUILDER, "autoAttackEnabled").define("autoAttackEnabled", true);

    public static final ForgeConfigSpec.BooleanValue SPAM_ATTACK_ENABLED =
            ConfigComments.withComment(BUILDER, "spamAttackEnabled").define("spamAttackEnabled", true);

    public static final ForgeConfigSpec.BooleanValue HELD_ATTACK_ENABLED =
            ConfigComments.withComment(BUILDER, "heldAttackEnabled").define("heldAttackEnabled", true);

    public static final ForgeConfigSpec.BooleanValue PASS_COLLISIONLESS_ENABLED =
            ConfigComments.withComment(BUILDER, "passCollisionlessEnabled").define("passCollisionlessEnabled", true);

    public static final ForgeConfigSpec.BooleanValue PASS_COLLISIONLESS_EXTRA_ENABLED =
            ConfigComments.withComment(BUILDER, "passCollisionlessExtraEnabled").define("passCollisionlessExtraEnabled", false);

    public static final ForgeConfigSpec.BooleanValue PASS_DEAD_ENABLED =
            ConfigComments.withComment(BUILDER, "passDeadEnabled").define("passDeadEnabled", true);

    public static final ForgeConfigSpec.BooleanValue PASS_ALLY_ENABLED =
            ConfigComments.withComment(BUILDER, "passAllyEnabled").define("passAllyEnabled", true);

    public static final ForgeConfigSpec.BooleanValue ASYNC_INPUT_ENABLED =
            ConfigComments.withComment(BUILDER, "asyncInputEnabled").define("asyncInputEnabled", true);

    public static final ForgeConfigSpec.BooleanValue ATTACK_PARTICLE_ENABLED =
            ConfigComments.withComment(BUILDER, "attackParticleEnabled").define("attackParticleEnabled", true);

    public static final ForgeConfigSpec.BooleanValue SMOOTH_INDICATOR_ENABLED =
            ConfigComments.withComment(BUILDER, "smoothIndicatorEnabled").define("smoothIndicatorEnabled", true);

    public static final ForgeConfigSpec.BooleanValue CHARGE_INDICATOR_ENABLED =
            ConfigComments.withComment(BUILDER, "chargeIndicatorEnabled").define("chargeIndicatorEnabled", true);

    public static final ForgeConfigSpec SPEC = BUILDER.build();
}
