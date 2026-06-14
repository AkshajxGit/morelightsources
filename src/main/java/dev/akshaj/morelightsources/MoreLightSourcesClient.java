package dev.akshaj.morelightsources;

import dev.akshaj.morelightsources.particle.ModParticles;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.particle.FlameParticle;

public class MoreLightSourcesClient implements ClientModInitializer{

    @Override
    public void onInitializeClient() {
        ParticleProviderRegistry.getInstance().register(ModParticles.ENDER_FIRE_FLAME, FlameParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.MAGNESIUM_FIRE_FLAME, FlameParticle.Provider::new);
    }
}