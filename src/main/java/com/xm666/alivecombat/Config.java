package com.xm666.alivecombat;

import com.xm666.alivecombat.handler.AutoAttackHandler;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.config.ConfigTracker;
import net.minecraftforge.fml.config.IConfigSpec;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.loading.FMLPaths;

import java.lang.reflect.InvocationTargetException;
import java.nio.file.Path;
import java.util.Locale;

@OnlyIn(Dist.CLIENT)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.EnumValue<AutoAttackHandler.Mode> AUTO_ATTACK_MODE =
            ConfigComments.withComment(BUILDER, "autoAttackMode").defineEnum("autoAttackMode", AutoAttackHandler.Mode.CLICK);

    public static final ForgeConfigSpec.DoubleValue AUTO_ATTACK_DURATION =
            ConfigComments.withComment(BUILDER, "autoAttackDuration")
                    .defineInRange("autoAttackDuration", 5.0D, 0.0D, Double.MAX_VALUE);

    public static final ForgeConfigSpec.BooleanValue AUTO_ATTACK_FAST =
            ConfigComments.withComment(BUILDER, "autoAttackFast").define("autoAttackFast", false);

    public static final ForgeConfigSpec.BooleanValue PASS_COLLISIONLESS_HOLDING_TOOL =
            ConfigComments.withComment(BUILDER, "passCollisionlessHoldingTool").define("passCollisionlessHoldingTool", true);

    public static final ForgeConfigSpec.BooleanValue PASS_COLLISIONLESS_INTERACTION_BLOCKED =
            ConfigComments.withComment(BUILDER, "passCollisionlessInteractionBlocked")
                    .define("passCollisionlessInteractionBlocked", true);

    public static final ForgeConfigSpec.BooleanValue PASS_ALLY_HOLDING_TOOL =
            ConfigComments.withComment(BUILDER, "passAllyHoldingTool").define("passAllyHoldingTool", true);

    public static final ForgeConfigSpec.BooleanValue PASS_ALLY_INTERACTION_BLOCKED =
            ConfigComments.withComment(BUILDER, "passAllyInteractionBlocked").define("passAllyInteractionBlocked", true);

    public static final AttackParticleSettings ATTACK_PARTICLE_GENERAL =
            defineAttackParticle("general", 0.0, 0.0, -0.2, -0.5);

    public static final AttackParticleSettings ATTACK_PARTICLE_CRITICAL =
            defineAttackParticle("critical", -90.0, 0.15, -0.6, -0.5);

    public static final AttackParticleSettings ATTACK_PARTICLE_SPRINT =
            defineAttackParticle("sprint", -45.0, 0.1, -0.15, -0.5);

    private static final ForgeConfigSpec SPEC = BUILDER.build();

    public static void init(ModContainer container) {
        registerConfig(ModConfig.Type.CLIENT, SPEC, container);
    }

    public static void registerConfig(ModConfig.Type type, IConfigSpec<?> spec, ModContainer container) {
        registerConfig(type, spec, container, type.extension());
    }

    public static void registerConfig(ModConfig.Type type, IConfigSpec<?> spec, ModContainer container, String extension) {
        var fileName = String.format(Locale.ROOT, "%s-%s.toml", AliveCombat.MODID, extension);
        var config = new ModConfig(type, spec, container, fileName);
        try {
            var method = ConfigTracker.class.getDeclaredMethod("openConfig", ModConfig.class, Path.class);
            method.setAccessible(true);
            method.invoke(ConfigTracker.INSTANCE, config, FMLPaths.CONFIGDIR.get());
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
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
            ForgeConfigSpec.DoubleValue roll,
            ForgeConfigSpec.DoubleValue offsetX,
            ForgeConfigSpec.DoubleValue offsetY,
            ForgeConfigSpec.DoubleValue offsetZ) {
    }
}
