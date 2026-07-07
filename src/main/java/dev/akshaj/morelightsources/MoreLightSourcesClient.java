package dev.akshaj.morelightsources;

import dev.akshaj.morelightsources.block.ModBlocks;
import dev.akshaj.morelightsources.fluid.ModFluids;
import dev.akshaj.morelightsources.particle.ModParticles;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.rendertype.RenderType;

public class MoreLightSourcesClient implements ClientModInitializer{

    @Override
    public void onInitializeClient() {
        ParticleProviderRegistry.getInstance().register(ModParticles.ENDER_FIRE_FLAME, FlameParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(ModParticles.MAGNESIUM_FIRE_FLAME, FlameParticle.Provider::new);
        FluidRenderingRegistry.register(ModFluids.RESONANCE, ModFluids.RESONANCE_FLOWING, ModFluids.RESONANCE_MODEL);
    }
}