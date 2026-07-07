package dev.akshaj.morelightsources.datagen.villager;

import dev.akshaj.morelightsources.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagEntry;
import net.minecraft.world.item.trading.VillagerTrade;

import java.util.concurrent.CompletableFuture;

public class ModVillagerTradeTagProvider extends FabricTagsProvider<VillagerTrade> {
    public ModVillagerTradeTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, Registries.VILLAGER_TRADE, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        getOrCreateRawBuilder(ModTags.Trades.LIGHTSMITH_LEVEL_1)
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_1_TORCH.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_1_SOUL_TORCH.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_1_COPPER_TORCH.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_1_ENDER_TORCH.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_1_MAGNESIUM_TORCH.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_1_CANDLE.identifier()));

        getOrCreateRawBuilder(ModTags.Trades.LIGHTSMITH_LEVEL_2)
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_2_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_2_SOUL_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_2_ENDER_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_2_MAGNESIUM_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_2_CANDLE_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_2_FIREFLY_JAR.identifier()));

        getOrCreateRawBuilder(ModTags.Trades.LIGHTSMITH_LEVEL_3)
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_3_CAMPFIRE.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_3_SOUL_CAMPFIRE.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_3_COPPER_CAMPFIRE.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_3_ENDER_CAMPFIRE.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_3_MAGNESIUM_CAMPFIRE.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_3_BRAZIER.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_3_SOUL_BRAZIER.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_3_COPPER_BRAZIER.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_3_ENDER_BRAZIER.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_3_MAGNESIUM_BRAZIER.identifier()));

        getOrCreateRawBuilder(ModTags.Trades.LIGHTSMITH_LEVEL_4)
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_AUTUMN_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_SAKURA_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_RED_CHINESE_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_BLUE_CHINESE_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_HURRICANE_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_CAT_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_SPOOKY_LANTERN.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_SCONCE.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_SOUL_SCONCE.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_COPPER_SCONCE.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_ENDER_SCONCE.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_4_MAGNESIUM_SCONCE.identifier()));

        getOrCreateRawBuilder(ModTags.Trades.LIGHTSMITH_LEVEL_5)
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_5_LISTENING_LAMP.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_5_DYEABLE_LAMP.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_5_MAGNESITE_LIGHT_GLASS.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_5_WOLF_STATUE.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_5_VILLAGER_STATUE.identifier()))
                .add(TagEntry.element(ModVillagerTradeProvider.LIGHTSMITH_5_HORSE_STATUE.identifier()));
    }
}