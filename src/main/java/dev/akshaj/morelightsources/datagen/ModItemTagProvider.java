package dev.akshaj.morelightsources.datagen;

import dev.akshaj.morelightsources.item.ModItems;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {

    public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {

        valueLookupBuilder(ConventionalItemTags.INGOTS)
                .add(ModItems.MAGNESIUM_INGOT);

        valueLookupBuilder(ConventionalItemTags.NUGGETS)
                .add(ModItems.MAGNESIUM_NUGGET);

        valueLookupBuilder(ConventionalItemTags.GEMS)
                .add(ModItems.MAGNESITE_SHARD);
    }
}