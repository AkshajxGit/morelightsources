package dev.akshaj.morelightsources.datagen;

import dev.akshaj.morelightsources.block.ModBlocks;
import dev.akshaj.morelightsources.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {

    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {

        valueLookupBuilder(ModTags.Blocks.ENDER_FIRE_BASE_BLOCKS)
                .add(Blocks.END_STONE)
                .add(Blocks.END_STONE_BRICKS)
                .add(Blocks.END_STONE_BRICK_STAIRS)
                .add(Blocks.END_STONE_BRICK_SLAB)
                .add(Blocks.END_STONE_BRICK_WALL)
                .add(Blocks.PURPUR_BLOCK)
                .add(Blocks.PURPUR_PILLAR)
                .add(Blocks.PURPUR_STAIRS)
                .add(Blocks.PURPUR_SLAB)
                .add(Blocks.CHORUS_PLANT)
                .add(Blocks.CHORUS_FLOWER);

        valueLookupBuilder(ModTags.Blocks.MAGNESIUM_FIRE_BASE_BLOCKS)
                .add(ModBlocks.MAGNESIUM_BLOCK)
                .add(ModBlocks.MAGNESIUM_ORE)
                .add(ModBlocks.DEEPSLATE_MAGNESIUM_ORE)
                .add(ModBlocks.MAGNESITE_BLOCK)
                .add(ModBlocks.BUDDING_MAGNESITE)
                .add(ModBlocks.DOLOMITE)
                .add(ModBlocks.PERIDOTITE);


        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.MAGNESIUM_ORE)
                .add(ModBlocks.DEEPSLATE_MAGNESIUM_ORE)
                .add(ModBlocks.MAGNESIUM_BLOCK)
                .add(ModBlocks.ENDER_LANTERN)
                .add(ModBlocks.MAGNESIUM_LANTERN)
                .add(ModBlocks.CANDLE_LANTERN)
                .add(ModBlocks.SPOOKY_LANTERN)
                .add(ModBlocks.CAT_LANTERN)
                .add(ModBlocks.AUTUMN_LANTERN)
                .add(ModBlocks.RED_CHINESE_LANTERN)
                .add(ModBlocks.BLUE_CHINESE_LANTERN)
                .add(ModBlocks.SAKURA_LANTERN)
                .add(ModBlocks.HURRICANE_LANTERN)
                .add(ModBlocks.LISTENING_LAMP)
                .add(ModBlocks.SCONCE)
                .add(ModBlocks.WALL_SCONCE)
                .add(ModBlocks.SOUL_SCONCE)
                .add(ModBlocks.SOUL_WALL_SCONCE)
                .add(ModBlocks.COPPER_SCONCE)
                .add(ModBlocks.ENDER_SCONCE)
                .add(ModBlocks.ENDER_WALL_SCONCE)
                .add(ModBlocks.MAGNESIUM_SCONCE)
                .add(ModBlocks.MAGNESIUM_WALL_SCONCE)
                .add(ModBlocks.COPPER_WALL_SCONCE)
                .add(ModBlocks.MAGNESIUM_BRAZIER)
                .add(ModBlocks.ENDER_BRAZIER)
                .add(ModBlocks.BRAZIER)
                .add(ModBlocks.SOUL_BRAZIER)
                .add(ModBlocks.COPPER_BRAZIER)
                .add(ModBlocks.PERIDOTITE)
                .add(ModBlocks.DOLOMITE)
                .add(ModBlocks.MAGNESITE_BLOCK)
                .add(ModBlocks.BUDDING_MAGNESITE)
                .add(ModBlocks.MAGNESITE_CLUSTER)
                .add(ModBlocks.LARGE_MAGNESITE_BUD)
                .add(ModBlocks.MEDIUM_MAGNESITE_BUD)
                .add(ModBlocks.SMALL_MAGNESITE_BUD)
                .add(ModBlocks.WOLF_STATUE)
                .add(ModBlocks.VILLAGER_STATUE)
                .add(ModBlocks.HORSE_STATUE)
                .add(ModBlocks.DYEABLE_LAMP);

        valueLookupBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.MAGNESIUM_ORE)
                .add(ModBlocks.DEEPSLATE_MAGNESIUM_ORE)
                .add(ModBlocks.MAGNESIUM_BLOCK)
                .add(ModBlocks.MAGNESITE_BLOCK)
                .add(ModBlocks.BUDDING_MAGNESITE)
                .add(ModBlocks.MAGNESITE_CLUSTER);

        valueLookupBuilder(BlockTags.FEATURES_CANNOT_REPLACE)
                .add(ModBlocks.PERIDOTITE)
                .add(ModBlocks.DOLOMITE)
                .add(ModBlocks.MAGNESITE_BLOCK)
                .add(ModBlocks.BUDDING_MAGNESITE);

        valueLookupBuilder(BlockTags.GEODE_INVALID_BLOCKS)
                .add(ModBlocks.BUDDING_MAGNESITE);

        valueLookupBuilder(BlockTags.CRYSTAL_SOUND_BLOCKS)
                .add(ModBlocks.MAGNESITE_BLOCK)
                .add(ModBlocks.BUDDING_MAGNESITE)
                .add(ModBlocks.MAGNESITE_CLUSTER)
                .add(ModBlocks.LARGE_MAGNESITE_BUD)
                .add(ModBlocks.MEDIUM_MAGNESITE_BUD)
                .add(ModBlocks.SMALL_MAGNESITE_BUD);

        valueLookupBuilder(BlockTags.INSIDE_STEP_SOUND_BLOCKS)
                .add(ModBlocks.MAGNESITE_CLUSTER)
                .add(ModBlocks.LARGE_MAGNESITE_BUD)
                .add(ModBlocks.MEDIUM_MAGNESITE_BUD)
                .add(ModBlocks.SMALL_MAGNESITE_BUD);
    }
}