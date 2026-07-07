package dev.akshaj.morelightsources.fluid;

import dev.akshaj.morelightsources.MoreLightSources;
import dev.akshaj.morelightsources.fluid.custom.ResonanceFluid;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.FlowingFluid;

public class ModFluids {
    public static final FlowingFluid RESONANCE = Registry.register(BuiltInRegistries.FLUID,
            Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "resonance_source"), new ResonanceFluid.Source());

    public static final FlowingFluid RESONANCE_FLOWING = Registry.register(BuiltInRegistries.FLUID,
            Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "resonance_flowing"), new ResonanceFluid.Flowing());

    public static final FluidModel.Unbaked RESONANCE_MODEL = new FluidModel.Unbaked(
            new Material(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "block/resonance_still")),
            new Material(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "block/resonance_flow")),
            new Material(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "block/resonance_overlay")),
            _ -> 0xFFFFFFFF
    );

    public static void registerFluids() {
        MoreLightSources.LOGGER.info("Registering Fluids for More Light Sources");
    }
}