package dev.akshaj.morelightsources;

import dev.akshaj.morelightsources.datagen.*;
import dev.akshaj.morelightsources.datagen.villager.ModPOITagProvider;
import dev.akshaj.morelightsources.datagen.villager.ModTradeSetProvider;
import dev.akshaj.morelightsources.datagen.villager.ModVillagerTradeProvider;
import dev.akshaj.morelightsources.datagen.villager.ModVillagerTradeTagProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class MoreLightSourcesDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModLootTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModBlockTagProvider::new);
		pack.addProvider(ModItemTagProvider::new);
		pack.addProvider(ModRegistryDataProvider::new);
		pack.addProvider(ModVillagerTradeTagProvider::new);
		pack.addProvider(ModPOITagProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.VILLAGER_TRADE, ModVillagerTradeProvider::bootstrap);
		registryBuilder.add(Registries.TRADE_SET, ModTradeSetProvider::bootstrap);
	}
}
