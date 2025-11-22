package com.github.stellarwind22.modtemplate.content;

import com.github.stellarwind22.modtemplate.init.ModTemplate;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.Registries;

import java.util.function.Supplier;

public class ModTemplateParticleTypes {

    private static DeferredRegister<ParticleType<?>> PARTICLE_TYPES;

    public static void initParticleTypes() {
        PARTICLE_TYPES = DeferredRegister.create(ModTemplate.MOD_ID, Registries.PARTICLE_TYPE);
        //BEGIN REGISTRATION



        //END REGISTRATION
        PARTICLE_TYPES.register();
    }

    public static <P extends ParticleType<?>> RegistrySupplier<P> registerParticleType(String name, Supplier<P> supplier) {
        return PARTICLE_TYPES.register(name, supplier);
    }
}
