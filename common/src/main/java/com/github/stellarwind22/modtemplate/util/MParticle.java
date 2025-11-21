package com.github.stellarwind22.modtemplate.util;

import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.particles.ParticleType;

import java.util.function.Supplier;

public record MParticle<P extends ParticleType<?>>(String name, Supplier<P> type, ParticleProvider<?> provider) {
}
