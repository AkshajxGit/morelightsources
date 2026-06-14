package dev.akshaj.morelightsources.particle;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import dev.akshaj.morelightsources.MoreLightSources;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class ModParticles {
    public static final SimpleParticleType ENDER_FIRE_FLAME =
            registerParticle("ender_fire_flame", FabricParticleTypes.simple());

    public static final SimpleParticleType MAGNESIUM_FIRE_FLAME =
            registerParticle("magnesium_fire_flame", FabricParticleTypes.simple());


    private static SimpleParticleType registerParticle(String name, SimpleParticleType particleType) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name), particleType);
    }

    public static void registerParticles() {
        MoreLightSources.LOGGER.info("Registering Particles for More Light Sources");
    }
}