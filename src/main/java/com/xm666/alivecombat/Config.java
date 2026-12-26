package com.xm666.alivecombat;

import com.xm666.alivecombat.handler.AutoAttackHandler;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.ModConfigSpec;

@Mod(value = AliveCombat.MODID, dist = Dist.CLIENT)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.EnumValue<AutoAttackHandler.Mode> AUTO_ATTACK_MODE =
            ConfigComments.withComment(BUILDER, "autoAttackMode").defineEnum("autoAttackMode", AutoAttackHandler.Mode.CLICK);

    public static final ModConfigSpec.DoubleValue AUTO_ATTACK_DURATION =
            ConfigComments.withComment(BUILDER, "autoAttackDuration")
                    .defineInRange("autoAttackDuration", 5.0D, 0.0D, Double.MAX_VALUE);

    public static final ModConfigSpec.BooleanValue AUTO_ATTACK_FAST =
            ConfigComments.withComment(BUILDER, "autoAttackFast").define("autoAttackFast", false);

    public static final ModConfigSpec.BooleanValue PASS_COLLISIONLESS_HOLDING_TOOL =
            ConfigComments.withComment(BUILDER, "passCollisionlessHoldingTool").define("passCollisionlessHoldingTool", true);

    public static final ModConfigSpec.BooleanValue PASS_COLLISIONLESS_INTERACTION_BLOCKED =
            ConfigComments.withComment(BUILDER, "passCollisionlessInteractionBlocked")
                    .define("passCollisionlessInteractionBlocked", true);

    public static final ModConfigSpec.BooleanValue PASS_ALLY_HOLDING_TOOL =
            ConfigComments.withComment(BUILDER, "passAllyHoldingTool").define("passAllyHoldingTool", true);

    public static final ModConfigSpec.BooleanValue PASS_ALLY_INTERACTION_BLOCKED =
            ConfigComments.withComment(BUILDER, "passAllyInteractionBlocked").define("passAllyInteractionBlocked", true);

    public static final AttackParticleSettings ATTACK_PARTICLE_GENERAL =
            defineAttackParticle("general", 0.0, 0.0, -0.2, -0.5);

    public static final AttackParticleSettings ATTACK_PARTICLE_CRITICAL =
            defineAttackParticle("critical", -90.0, 0.15, -0.6, -0.5);

    public static final AttackParticleSettings ATTACK_PARTICLE_SPRINT =
            defineAttackParticle("sprint", -45.0, 0.1, -0.15, -0.5);

    private static final ModConfigSpec SPEC = BUILDER.build();

    public Config(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, SPEC);
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    private static AttackParticleSettings defineAttackParticle(String type, double roll, double x, double y, double z) {
        BUILDER.translation("alivecombat.configuration.attackParticle." + type).push("attackParticle." + type);
        var settings = new AttackParticleSettings(
                ConfigComments.withComment(BUILDER, "roll").defineInRange("roll", roll, -360.0, 360.0),
                ConfigComments.withComment(BUILDER, "offsetX")
                        .defineInRange("offsetX", x, -Double.MAX_VALUE, Double.MAX_VALUE),
                ConfigComments.withComment(BUILDER, "offsetY")
                        .defineInRange("offsetY", y, -Double.MAX_VALUE, Double.MAX_VALUE),
                ConfigComments.withComment(BUILDER, "offsetZ")
                        .defineInRange("offsetZ", z, -Double.MAX_VALUE, Double.MAX_VALUE));
        BUILDER.pop(2);
        return settings;
    }

    public record AttackParticleSettings(
            ModConfigSpec.DoubleValue roll,
            ModConfigSpec.DoubleValue offsetX,
            ModConfigSpec.DoubleValue offsetY,
            ModConfigSpec.DoubleValue offsetZ) {
    }
}
