package com.xm666.alivecombat;

import net.neoforged.neoforge.common.ModConfigSpec;

public class MixinConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue AUTO_ATTACK_ENABLED =
            ConfigComments.withComment(BUILDER, "autoAttackEnabled").define("autoAttackEnabled", true);

    public static final ModConfigSpec.BooleanValue SPAM_ATTACK_ENABLED =
            ConfigComments.withComment(BUILDER, "spamAttackEnabled").define("spamAttackEnabled", true);

    public static final ModConfigSpec.BooleanValue HELD_ATTACK_ENABLED =
            ConfigComments.withComment(BUILDER, "heldAttackEnabled").define("heldAttackEnabled", true);

    public static final ModConfigSpec.BooleanValue PASS_COLLISIONLESS_ENABLED =
            ConfigComments.withComment(BUILDER, "passCollisionlessEnabled").define("passCollisionlessEnabled", true);

    public static final ModConfigSpec.BooleanValue PASS_COLLISIONLESS_EXTRA_ENABLED =
            ConfigComments.withComment(BUILDER, "passCollisionlessExtraEnabled").define("passCollisionlessExtraEnabled", false);

    public static final ModConfigSpec.BooleanValue PASS_DEAD_ENABLED =
            ConfigComments.withComment(BUILDER, "passDeadEnabled").define("passDeadEnabled", true);

    public static final ModConfigSpec.BooleanValue PASS_ALLY_ENABLED =
            ConfigComments.withComment(BUILDER, "passAllyEnabled").define("passAllyEnabled", true);

    public static final ModConfigSpec.BooleanValue ASYNC_INPUT_ENABLED =
            ConfigComments.withComment(BUILDER, "asyncInputEnabled").define("asyncInputEnabled", true);

    public static final ModConfigSpec.BooleanValue ATTACK_PARTICLE_ENABLED =
            ConfigComments.withComment(BUILDER, "attackParticleEnabled").define("attackParticleEnabled", true);

    public static final ModConfigSpec.BooleanValue SMOOTH_INDICATOR_ENABLED =
            ConfigComments.withComment(BUILDER, "smoothIndicatorEnabled").define("smoothIndicatorEnabled", true);

    public static final ModConfigSpec.BooleanValue CHARGE_INDICATOR_ENABLED =
            ConfigComments.withComment(BUILDER, "chargeIndicatorEnabled").define("chargeIndicatorEnabled", true);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
