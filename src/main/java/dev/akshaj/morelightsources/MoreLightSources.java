package dev.akshaj.morelightsources;

import dev.akshaj.morelightsources.block.ModBlocks;
import dev.akshaj.morelightsources.fluid.ModFluids;
import dev.akshaj.morelightsources.item.ModItemGroups;
import dev.akshaj.morelightsources.item.ModItems;
import dev.akshaj.morelightsources.particle.ModParticles;
import dev.akshaj.morelightsources.villager.ModVillagers;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MoreLightSources implements ModInitializer {
	public static final String MOD_ID = "morelightsources";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModParticles.registerParticles();
		ModItems.registerItems();
		ModBlocks.registerModBlocks();
		ModItemGroups.registerItemGroups();
		ModFluids.registerFluids();
		ModVillagers.registerVillagers();
		LOGGER.info("Initializing More Light Sources");

		ResourceKey<PlacedFeature> magnesiteGeodeKey = ResourceKey.create(
				Registries.PLACED_FEATURE,
				Identifier.fromNamespaceAndPath(MOD_ID, "magnesite_geode")
		);
		BiomeModifications.addFeature(
				BiomeSelectors.foundInOverworld(),
				GenerationStep.Decoration.UNDERGROUND_DECORATION,
				magnesiteGeodeKey
		);
	}
}