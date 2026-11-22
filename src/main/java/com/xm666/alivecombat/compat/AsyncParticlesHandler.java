package com.xm666.alivecombat.compat;

import neoforge.fun.qu_an.minecraft.asyncparticles.client.config.ConfigHelper;

public class AsyncParticlesHandler {
    public static boolean isGpuParticles() {
        return ConfigHelper.isGpuParticles();
    }
}
