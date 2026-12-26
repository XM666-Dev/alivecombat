package com.xm666.alivecombat.handler;

import com.xm666.alivecombat.Config;
import net.minecraft.world.phys.Vec3;

public enum AttackParticleTransform {
    GENERAL(Config.ATTACK_PARTICLE_GENERAL),
    CRITICAL(Config.ATTACK_PARTICLE_CRITICAL),
    SPRINT(Config.ATTACK_PARTICLE_SPRINT);

    private final Config.AttackParticleSettings settings;

    AttackParticleTransform(Config.AttackParticleSettings settings) {
        this.settings = settings;
    }

    public float getRoll() {
        return (float) Math.toRadians(settings.roll().getAsDouble());
    }

    public Vec3 getOffset() {
        return new Vec3(settings.offsetX().getAsDouble(), settings.offsetY().getAsDouble(),
                settings.offsetZ().getAsDouble());
    }

    public Vec3 getPosition(Vec3 hitPoint, Vec3 viewVector, Vec3 viewUp) {
        var forward = viewVector.normalize();
        var right = forward.cross(viewUp).normalize();
        var up = right.cross(forward);
        var offset = getOffset();
        var worldOffset = right.scale(offset.x)
                .add(up.scale(offset.y))
                .add(forward.scale(offset.z));
        return hitPoint.add(worldOffset);
    }
}
